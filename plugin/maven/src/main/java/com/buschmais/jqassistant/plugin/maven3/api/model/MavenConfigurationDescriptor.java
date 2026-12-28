package com.buschmais.jqassistant.plugin.maven3.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.ValueDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Descriptor for configuration information.
 * 
 * @author ronald.kunzmann@buschmais.com
 */
@Description("The configuration of a Maven plugin or plugin execution.")
@Label("Configuration")
public interface MavenConfigurationDescriptor extends MavenDescriptor {

    /**
     * Get hierarchical configuration entries.
     * 
     * @return entries
     */
    @Description("The hierarchical configuration values.")
    @Relation("CONTAINS")
    List<ValueDescriptor<?>> getValues();
}
