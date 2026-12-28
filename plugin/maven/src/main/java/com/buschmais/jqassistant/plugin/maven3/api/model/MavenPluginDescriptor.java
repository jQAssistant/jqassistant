package com.buschmais.jqassistant.plugin.maven3.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;
import com.buschmais.xo.neo4j.api.annotation.Relation;

import org.apache.maven.model.Plugin;

/**
 * Descriptor for references build plugins.
 *
 * @see Plugin
 * @author ronald.kunzmann@buschmais.com
 *
 */
@Description("A plugin declaration of a Maven POM or profile.")
@Label("Plugin")
public interface MavenPluginDescriptor extends MavenDependentDescriptor, MavenDescriptor,
                                               ConfigurableDescriptor {

    @Description("The artifact representing the plugin.")
    @Relation("IS_ARTIFACT")
    MavenArtifactDescriptor getArtifact();

    void setArtifact(MavenArtifactDescriptor artifact);

    /**
     * Get whether any configuration should be propagated to child POMs.
     *
     * @return true, if configuration should be propagated to child POMs.
     */
    @Description("Indicates if the plugin configuration is propagated to child POMs.")
    @Property("inherited")
    boolean isInherited();

    /**
     *
     * Set whether any configuration should be propagated to child POMs.
     *
     * @param inherited
     *            true, if configuration should be propagated to child POMs.
     */
    void setInherited(boolean inherited);

    /**
     * Get plugin executions.
     *
     * @return The plugin executions.
     */
    @Description("The declared executions of the plugin.")
    @Relation("HAS_EXECUTION")
    List<MavenPluginExecutionDescriptor> getExecutions();

}
