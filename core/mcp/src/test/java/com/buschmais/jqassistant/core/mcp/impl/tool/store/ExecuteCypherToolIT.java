package com.buschmais.jqassistant.core.mcp.impl.tool.store;

import java.util.List;
import java.util.Map;

import com.buschmais.jqassistant.core.mcp.impl.tool.store.output.ExecuteCypherResult;
import com.buschmais.jqassistant.core.test.plugin.AbstractPluginIT;

import io.modelcontextprotocol.json.jackson3.JacksonMcpJsonMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.databind.json.JsonMapper;

import static com.buschmais.jqassistant.core.mcp.impl.tool.store.output.ExecuteCypherResult.Status.ERROR;
import static com.buschmais.jqassistant.core.mcp.impl.tool.store.output.ExecuteCypherResult.Status.SUCCESS;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Verifies the {@link ExecuteCypherTool} using an embedded store.
 */
class ExecuteCypherToolIT extends AbstractPluginIT {

    private static final String STATE_QUERY = "MATCH (n) WHERE n:Seed OR n:Created RETURN labels(n) AS labels, n.value AS value";

    private static final Map<String, Object> INITIAL_STATE = Map.of("labels", List.of("Seed"), "value", 1L);

    @BeforeEach
    void createSeed() {
        assertThat(execute(false, "CREATE (:Seed{value: 1})").getStatus()).isEqualTo(SUCCESS);
    }

    @ParameterizedTest
    @ValueSource(strings = { "CREATE (n:Created) RETURN n", "MERGE (n:Created)", "MATCH (n:Seed) SET n.value = 2", "MATCH (n:Seed) DELETE n",
        "/* comment */ CREATE (n:Created)", "CREATE INDEX seed_value FOR (n:Seed) ON (n.value)", "CALL db.createLabel('Created')",
        "UNWIND [1, 2] AS i CALL { WITH i CREATE (:Created{value: i}) } IN TRANSACTIONS" })
    void readOnlyRejectsWritingStatements(String query) {
        ExecuteCypherResult result = execute(true, query);

        assertThat(result.getStatus()).isEqualTo(ERROR);
        assertThat(result.getErrorMessage()).contains("read-only mode");
        assertThat(execute(true, STATE_QUERY).getRows()).containsExactly(INITIAL_STATE);
    }

    @ParameterizedTest
    @ValueSource(strings = { "MATCH (n:Seed) RETURN n.value AS value", "CYPHER runtime=slotted MATCH (n:Seed) RETURN n.value AS value",
        "MATCH (n:Seed) WHERE 'CREATE' <> 'DELETE' RETURN n.value AS value" })
    void readOnlyAllowsReadingStatements(String query) {
        ExecuteCypherResult result = execute(true, query);

        assertThat(result.getErrorMessage()).isNull();
        assertThat(result.getRows()).containsExactly(Map.of("value", 1L));
    }

    @Test
    void readOnlyReportsSyntaxError() {
        ExecuteCypherResult result = execute(true, "FOO");

        assertThat(result.getStatus()).isEqualTo(ERROR);
        assertThat(result.getErrorMessage()).contains("Invalid input 'FOO'");
    }

    @Test
    void readWriteAllowsWritingStatements() {
        assertThat(execute(false, "MATCH (n:Seed) SET n.value = 2").getStatus()).isEqualTo(SUCCESS);

        assertThat(execute(true, STATE_QUERY).getRows()).containsExactly(Map.of("labels", List.of("Seed"), "value", 2L));
    }

    private ExecuteCypherResult execute(boolean readOnly, String query) {
        return (ExecuteCypherResult) new ExecuteCypherTool(store, new JacksonMcpJsonMapper(JsonMapper.shared()), readOnly).execute(Map.of("query", query));
    }
}
