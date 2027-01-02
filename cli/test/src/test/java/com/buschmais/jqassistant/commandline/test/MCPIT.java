package com.buschmais.jqassistant.commandline.test;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.concurrent.TimeUnit.SECONDS;
import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

/**
 * Verifies the task "mcp" by communicating with the process using stdin and stdout.
 */
class MCPIT extends AbstractCLIIT {

    private static final int TIMEOUT_SECONDS = 60;

    private static final String COUNT_QUERY = "MATCH (n:MCPIT) RETURN count(n) AS count";

    private final JsonMapper jsonMapper = new JsonMapper();

    @DistributionTest
    void readOnlyByDefault() throws Exception {
        assertThat(execute("scan", "-f", RULES_DIRECTORY).getExitCode()).isZero();

        withMCPServer(client -> {
            JsonNode tools = client.request("tools/list", Map.of())
                .get("tools");
            assertThat(tools).extracting(tool -> tool.get("name")
                    .asString())
                .containsExactlyInAnyOrder("get-schema", "get-concepts", "execute-cypher");

            // rules are loaded from the configured directory
            JsonNode concepts = client.callTool("get-concepts", Map.of("filter", Map.of("ids", List.of("default:*"))))
                .get("concepts");
            assertThat(concepts).extracting(concept -> concept.get("id")
                    .asString())
                .containsExactlyInAnyOrder(TEST_CONCEPT, TEST_CONCEPT_WITH_PARAMETER);

            // the store contains the scanned files
            JsonNode files = client.executeCypher("MATCH (f:File) WHERE f.fileName = '/default.xml' RETURN count(f) AS count");
            assertThat(getCount(files)).isEqualTo(1);

            JsonNode rejected = client.executeCypher("CREATE (:MCPIT)");
            assertThat(rejected.get("status")
                .asString()).isEqualTo("ERROR");
            assertThat(rejected.get("errorMessage")
                .asString()).contains("read-only mode");
            assertThat(getCount(client.executeCypher(COUNT_QUERY))).isZero();
        }, "-D", "jqassistant.analyze.rule.directory=" + RULES_DIRECTORY);
    }

    @DistributionTest
    void writingEnabled() throws Exception {
        withMCPServer(client -> {
            assertThat(client.executeCypher("CREATE (:MCPIT)")
                .get("status")
                .asString()).isEqualTo("SUCCESS");
            assertThat(getCount(client.executeCypher(COUNT_QUERY))).isEqualTo(1);
        }, "-D", "jqassistant.mcp.read-only=false");
    }

    private static int getCount(JsonNode result) {
        assertThat(result.get("status")
            .asString()).isEqualTo("SUCCESS");
        return result.get("rows")
            .get(0)
            .get("count")
            .asInt();
    }

    /**
     * Starts the MCP server, executes the given operation and verifies that the server terminates if the client closes the connection.
     */
    private void withMCPServer(MCPOperation operation, String... options) throws Exception {
        String[] args = Stream.concat(Stream.of("mcp"), Stream.of(options))
            .toArray(String[]::new);
        ExecutionResult executionResult = execute(args);
        Process process = executionResult.getProcess();
        try {
            MCPClient client = new MCPClient(executionResult);
            client.initialize();
            operation.run(client);
            process.getOutputStream()
                .close();
            assertThat(process.waitFor(TIMEOUT_SECONDS, SECONDS)).describedAs("MCP server must terminate if the client closes the connection")
                .isTrue();
            assertThat(executionResult.getExitCode()).isZero();
            assertThat(executionResult.getStandardConsole()).describedAs("stdout must only contain protocol messages")
                .allMatch(line -> line.startsWith("{"));
        } finally {
            // the server is a child process of the shell script
            process.descendants()
                .forEach(ProcessHandle::destroyForcibly);
            process.destroyForcibly();
        }
    }

    private interface MCPOperation {

        void run(MCPClient client) throws IOException;

    }

    /**
     * A minimal MCP client using JSON-RPC messages, each represented by a single line.
     */
    private class MCPClient {

        private final Process process;

        private final OutputStream outputStream;

        private final List<String> responses;

        private int id = 0;

        private MCPClient(ExecutionResult executionResult) {
            this.process = executionResult.getProcess();
            this.outputStream = process.getOutputStream();
            this.responses = executionResult.getStandardConsole();
        }

        private void initialize() throws IOException {
            request("initialize", Map.of("protocolVersion", "2025-06-18", "capabilities", Map.of(), "clientInfo", Map.of("name", "it", "version", "1.0")));
            send(Map.of("jsonrpc", "2.0", "method", "notifications/initialized"));
        }

        private JsonNode executeCypher(String query) throws IOException {
            return callTool("execute-cypher", Map.of("query", query));
        }

        private JsonNode callTool(String name, Map<String, Object> arguments) throws IOException {
            return request("tools/call", Map.of("name", name, "arguments", arguments)).get("structuredContent");
        }

        private JsonNode request(String method, Map<String, Object> params) throws IOException {
            int requestId = ++id;
            send(Map.of("jsonrpc", "2.0", "id", requestId, "method", method, "params", params));
            JsonNode response = await("Response for '" + method + "'").atMost(TIMEOUT_SECONDS, SECONDS)
                .failFast("MCP server has terminated unexpectedly", () -> !process.isAlive())
                .until(() -> findResponse(requestId), Objects::nonNull);
            assertThat(response.get("error")).describedAs("Error for '%s'", method)
                .isNull();
            return response.get("result");
        }

        private JsonNode findResponse(int requestId) {
            return responses.stream()
                .filter(line -> line.startsWith("{"))
                .map(jsonMapper::readTree)
                .filter(message -> message.has("id") && message.get("id")
                    .asInt() == requestId)
                .findFirst()
                .orElse(null);
        }

        private void send(Map<String, Object> message) throws IOException {
            outputStream.write((jsonMapper.writeValueAsString(message) + "\n").getBytes(UTF_8));
            outputStream.flush();
        }
    }
}
