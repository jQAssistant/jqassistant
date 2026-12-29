package com.buschmais.jqassistant.neo4j.embedded.impl;

import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.junit.jupiter.api.Test;

import static java.util.Collections.emptyList;
import static java.util.Collections.emptyMap;
import static org.assertj.core.api.Assertions.assertThat;

class CommunityEmbeddedNeo4jServerFactoryTest {

    private final CommunityEmbeddedNeo4jServerFactory serverFactory = new CommunityEmbeddedNeo4jServerFactory();

    @Test
    void properties() {
        Properties properties = serverFactory.getProperties(true, "localhost", 7687,
            Map.of("dbms.memory.transaction.total.max", "8G", "db.tx_log.rotation.size", "1M"), emptyList());
        switch (Runtime.version()
            .feature()) {
        case 11:
            // Neo4j 4x
            assertThat(properties).containsEntry("neo4j.dbms.connector.bolt.enabled", "true");
            assertThat(properties).containsEntry("neo4j.dbms.connector.bolt.listen_address", "localhost:7687");
            break;
        default:
            // Neo4j 5x
            assertThat(properties).containsEntry("neo4j.server.bolt.enabled", "true");
            assertThat(properties).containsEntry("neo4j.server.bolt.listen_address", "localhost:7687");
            break;
        }
        assertThat(properties).containsEntry("neo4j.dbms.memory.transaction.total.max", "8G");
        // overrides default value
        assertThat(properties).containsEntry("neo4j.db.tx_log.rotation.size", "1M");
    }

    @Test
    void advertisedAddressUsesConfiguredHostAndPort() {
        Properties properties = serverFactory.getProperties(true, "192.168.0.1", 17687, emptyMap(), emptyList());

        assertThat(properties).containsEntry(getBoltProperty("listen_address"), "192.168.0.1:17687");
        assertThat(properties).containsEntry(getBoltProperty("advertised_address"), "192.168.0.1:17687");
    }

    @Test
    void advertisedAddressOmitsWildcardHost() {
        for (String listenAddress : List.of("0.0.0.0", "::")) {
            Properties properties = serverFactory.getProperties(true, listenAddress, 17687, emptyMap(), emptyList());

            // the host is determined by Neo4j
            assertThat(properties).containsEntry(getBoltProperty("advertised_address"), ":17687");
        }
    }

    @Test
    void advertisedAddressCanBeOverridden() {
        String property = getBoltProperty("advertised_address");

        Properties properties = serverFactory.getProperties(true, "0.0.0.0", 17687, Map.of(property.substring("neo4j.".length()), "example.com:7687"),
            emptyList());

        assertThat(properties).containsEntry(property, "example.com:7687");
    }

    @Test
    void addressesAreNotSetIfConnectorIsDisabled() {
        Properties properties = serverFactory.getProperties(false, "localhost", 17687, emptyMap(), emptyList());

        assertThat(properties).doesNotContainKeys(getBoltProperty("enabled"), getBoltProperty("listen_address"), getBoltProperty("advertised_address"));
    }

    private static String getBoltProperty(String name) {
        // Neo4j 4x uses a different prefix
        String prefix = Runtime.version()
            .feature() == 11 ? "neo4j.dbms.connector.bolt." : "neo4j.server.bolt.";
        return prefix + name;
    }

}
