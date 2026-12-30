package com.buschmais.jqassistant.core.runtime.api.configuration;

import com.buschmais.jqassistant.core.shared.annotation.Description;

import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithDefault;

/**
 * Represents the configuration of the MCP server.
 */
@ConfigMapping(prefix = "jqassistant.mcp")
public interface MCP {

    String READ_ONLY = "read-only";

    @Description("Reject Cypher statements modifying the store and discard their changes.")
    @WithDefault("true")
    boolean readOnly();

}
