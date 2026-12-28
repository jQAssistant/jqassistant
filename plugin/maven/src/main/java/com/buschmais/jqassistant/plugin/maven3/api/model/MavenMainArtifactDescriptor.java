package com.buschmais.jqassistant.plugin.maven3.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Denotes a "main" artifact produced created by a Maven module (e.g. from
 * sources located in src/main/java".
 */
@Description("The main artifact created by a Maven project, e.g. from sources located in 'src/main/java'.")
@Label("Main")
public interface MavenMainArtifactDescriptor extends MavenArtifactFileDescriptor {
}
