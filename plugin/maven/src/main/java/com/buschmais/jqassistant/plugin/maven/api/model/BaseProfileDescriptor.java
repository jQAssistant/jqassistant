package com.buschmais.jqassistant.plugin.maven.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.jqassistant.plugin.common.api.model.PropertyDescriptor;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Base descriptor for pom an profile.
 *
 * @author ronald.kunzmann@buschmais.com
 */
@Description("Base type for elements which are common to Maven POMs and profiles.")
@Abstract
public interface BaseProfileDescriptor extends Descriptor {

    /**
     * Get sub modules.
     *
     * @return The sub modules.
     */
    @Description("The declared modules.")
    @Relation("HAS_MODULE")
    List<MavenModuleDescriptor> getModules();

    /**
     * Get defined properties.
     *
     * @return The properties.
     */
    @Description("The declared properties.")
    @Relation("HAS_PROPERTY")
    List<PropertyDescriptor> getProperties();

    /**
     * Get plugin information.
     *
     * @return The plugins.
     */
    @Description("The plugins used by the build.")
    @Relation("USES_PLUGIN")
    List<MavenPluginDescriptor> getPlugins();

    /**
     * Get default plugin information to be made available for reference by
     * projects derived from this one. This plugin configuration will not be
     * resolved or bound to the lifecycle unless referenced. Any local
     * configuration for a given plugin will override the plugin's entire
     * definition here.
     *
     * @return The managed plugins.
     */
    @Description("The managed plugins, i.e. their configuration is only applied if they are referenced by this or a derived project.")
    @Relation("MANAGES_PLUGIN")
    List<MavenPluginDescriptor> getManagedPlugins();

    /**
     * Get source definitions (Maven 4.1.0).
     *
     * @return The sources.
     */
    @Description("The source definitions of the build (POM model version 4.1.0), only available if scanned using Maven 4.")
    @Relation("HAS_SOURCE")
    List<MavenSourceDescriptor> getSources();
}
