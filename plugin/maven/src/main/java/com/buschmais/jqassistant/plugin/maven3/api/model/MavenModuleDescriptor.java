package com.buschmais.jqassistant.plugin.maven3.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;

/**
 * Descriptor for Maven modules defined in POMs.
 * 
 * @author ronald.kunzmann@buschmais.com
 *
 */
@Description("A module declared by a Maven POM or profile.")
@Label("Module")
public interface MavenModuleDescriptor extends MavenDescriptor {

    /**
     * Get the name of the module.
     * 
     * @return The name.
     */
    @Description("The name of the module as declared, i.e. the relative path to its directory or POM file.")
    @Property("name")
    String getName();

    /**
     * Set the name of the module.
     * 
     * @param name
     *            The name.
     */
    void setName(String name);
}
