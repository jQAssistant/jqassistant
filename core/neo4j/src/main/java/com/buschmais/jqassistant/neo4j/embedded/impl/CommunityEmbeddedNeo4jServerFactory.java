package com.buschmais.jqassistant.neo4j.embedded.impl;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import com.buschmais.jqassistant.neo4j.embedded.EmbeddedNeo4jServer;
import com.buschmais.jqassistant.neo4j.embedded.EmbeddedNeo4jServerFactory;
import com.buschmais.xo.neo4j.embedded.api.EmbeddedNeo4jXOProvider;

import lombok.extern.slf4j.Slf4j;
import org.neo4j.configuration.GraphDatabaseInternalSettings;
import org.neo4j.configuration.GraphDatabaseSettings;
import org.neo4j.configuration.connectors.BoltConnector;
import org.neo4j.configuration.helpers.SocketAddress;
import org.neo4j.io.ByteUnit;

import static java.lang.Boolean.FALSE;
import static java.util.stream.Collectors.joining;

@Slf4j
public class CommunityEmbeddedNeo4jServerFactory implements EmbeddedNeo4jServerFactory {

    @Override
    public EmbeddedNeo4jServer getServer() {
        return new CommunityEmbeddedNeo4jServer();
    }

    @Override
    public Properties getProperties(boolean connectorEnabled, String listenAddress, Integer boltPort, Map<String, String> neo4jProperties, List<File> plugins) {
        EmbeddedNeo4jXOProvider.PropertiesBuilder propertiesBuilder = EmbeddedNeo4jXOProvider.propertiesBuilder()
            .property(GraphDatabaseSettings.procedure_unrestricted, List.of("*"))
            // keep disk footprint small (TX logs)
            .property(GraphDatabaseSettings.keep_logical_logs, FALSE.toString())
            .property(GraphDatabaseSettings.logical_log_rotation_threshold, ByteUnit.mebiBytes(25L))
            // deactivate unnecessary logging
            .property(GraphDatabaseSettings.log_queries, GraphDatabaseSettings.LogQueryLevel.OFF)
            .property(GraphDatabaseInternalSettings.dump_diagnostics, false)
            // don't wait on server shutdown
            .property(GraphDatabaseInternalSettings.netty_server_shutdown_quiet_period, 0)
            // deactivate internal debug logs
            .property(GraphDatabaseSettings.debug_log_enabled, false)
            // deactivate user data collector
            .property(GraphDatabaseSettings.index_background_sampling_enabled, false);
        if (connectorEnabled) {
            SocketAddress boltAddress = new SocketAddress(listenAddress, boltPort);
            propertiesBuilder.property(BoltConnector.enabled, true)
                .property(BoltConnector.listen_address, boltAddress)
                // used by clients connecting via neo4j://, a wildcard is not a valid target so let Neo4j determine the host
                .property(BoltConnector.advertised_address, boltAddress.isWildcard() ? new SocketAddress(boltPort) : boltAddress);
        }
        // custom properties take precedence over the defaults set above
        neo4jProperties.forEach(propertiesBuilder::property);
        Properties properties = propertiesBuilder.build();
        if (!plugins.isEmpty()) {
            properties.setProperty(EmbeddedNeo4jXOProvider.PROPERTY_XO_NEO4J_EMBEDDED_PLUGINS, plugins.stream()
                .map(File::getAbsolutePath)
                .collect(joining(",")));
        }
        return properties;
    }

}
