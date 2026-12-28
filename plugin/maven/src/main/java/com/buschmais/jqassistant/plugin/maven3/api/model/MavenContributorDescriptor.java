package com.buschmais.jqassistant.plugin.maven3.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Descriptor for a contributor entry defined in a pom.xml.
 * 
 * @see org.apache.maven.model.Contributor
 */
@Description("A contributor of a Maven project.")
@Label("Contributor")
public interface MavenContributorDescriptor extends MavenProjectParticipantDescriptor {
}
