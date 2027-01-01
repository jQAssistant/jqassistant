import groovy.json.JsonOutput
import groovy.json.JsonSlurper

import java.nio.charset.StandardCharsets
import java.util.concurrent.TimeUnit

/**
 * Starts the goal "mcp" as a process and communicates with it using stdin and stdout.
 */
class McpClient {

    private static final long TIMEOUT_SECONDS = 180

    private final Process process
    private final File errorLog
    private final Timer watchdog = new Timer(true)
    private final BufferedReader reader
    private final Writer writer
    private int id = 0

    McpClient(File directory, List<String> command, File errorLog) {
        this.errorLog = errorLog
        this.process = new ProcessBuilder(command).directory(directory).redirectError(errorLog).start()
        // prevents the build from hanging if the server does not respond or terminate
        this.watchdog.schedule({ process.destroyForcibly() } as TimerTask, TimeUnit.SECONDS.toMillis(TIMEOUT_SECONDS))
        this.reader = process.inputStream.newReader(StandardCharsets.UTF_8.name())
        this.writer = process.outputStream.newWriter(StandardCharsets.UTF_8.name())
    }

    Map initialize() {
        Map result = request('initialize', [protocolVersion: '2025-06-18', capabilities: [:], clientInfo: [name: 'it', version: '1.0']])
        send([jsonrpc: '2.0', method: 'notifications/initialized'])
        return result
    }

    Map executeCypher(String query) {
        return request('tools/call', [name: 'execute-cypher', arguments: [query: query]]).structuredContent
    }

    Map request(String method, Map params) {
        int requestId = ++id
        send([jsonrpc: '2.0', id: requestId, method: method, params: params])
        while (true) {
            Map message = readMessage()
            assert message != null: "No response for '$method', see $errorLog"
            if (message.id == requestId) {
                assert message.error == null
                return message.result
            }
        }
    }

    /**
     * Closes stdin, the server must terminate without writing anything else than protocol messages to stdout.
     */
    void close() {
        writer.close()
        while (readMessage() != null) {
        }
        assert process.waitFor() == 0: "Unexpected exit code, see $errorLog"
        watchdog.cancel()
    }

    void destroy() {
        watchdog.cancel()
        process.descendants().forEach { it.destroyForcibly() }
        process.destroyForcibly()
    }

    private void send(Map message) {
        writer.write(JsonOutput.toJson(message) + '\n')
        writer.flush()
    }

    private Map readMessage() {
        String line = reader.readLine()
        if (line == null) {
            return null
        }
        assert line.startsWith('{'): "stdout must only contain protocol messages but found '$line'"
        return new JsonSlurper().parseText(line) as Map
    }
}

boolean windows = System.getProperty('os.name').toLowerCase().contains('windows')
// created by the Maven Invoker Plugin in the directory containing all projects
File settings = new File(basedir, '../../interpolated-settings.xml').canonicalFile
assert settings.exists()
List<String> mvn = [new File(mavenHome as String, windows ? 'bin/mvn.cmd' : 'bin/mvn').path, '-q', '-B', '-s', settings.path,
                    "-Dmaven.repo.local=$localRepositoryPath".toString()]

def withServer = { String name, List<String> options, Closure action ->
    McpClient client = new McpClient(basedir, mvn + options + 'jqassistant:mcp', new File(basedir, "${name}.err"))
    try {
        client.initialize()
        action(client)
        client.close()
    } finally {
        client.destroy()
    }
}

String countQuery = 'MATCH (n:McpIT) RETURN count(n) AS count'

// by default the store can be read but not modified
withServer('read-only', []) { McpClient client ->
    Map tools = client.request('tools/list', [:]).tools.collectEntries { [it.name, it] }
    assert tools.keySet() == ['get-schema', 'get-concepts', 'execute-cypher'] as Set
    assert tools['execute-cypher'].annotations.readOnlyHint == true

    Map projects = client.executeCypher('MATCH (p:Maven:Project) RETURN p.artifactId AS artifactId')
    assert projects.status == 'SUCCESS'
    assert projects.rows*.artifactId == ['jqassistant-maven-plugin.integration.cli.mcp']

    Map rejected = client.executeCypher('CREATE (:McpIT)')
    assert rejected.status == 'ERROR'
    assert rejected.errorMessage.contains('read-only mode')
    assert client.executeCypher(countQuery).rows*.count == [0]
}

// writing must be enabled explicitly
withServer('read-write', ['-Djqassistant.mcp.read-only=false']) { McpClient client ->
    assert client.executeCypher('CREATE (:McpIT)').status == 'SUCCESS'
    assert client.executeCypher(countQuery).rows*.count == [1]
}

return true
