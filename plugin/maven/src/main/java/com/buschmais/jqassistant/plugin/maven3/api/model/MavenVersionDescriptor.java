package com.buschmais.jqassistant.plugin.maven3.api.model;

import java.util.Set;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.FullQualifiedNameDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.NamedDescriptor;
import com.buschmais.jqassistant.plugin.maven3.api.model.MavenArtifactIdDescriptor.ContainsVersion;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;

@Description("A version of an artifact id located in a Maven repository.")
@Label(value = "Version", usingIndexedPropertyOf = FullQualifiedNameDescriptor.class)
public interface MavenVersionDescriptor extends MavenDescriptor, FullQualifiedNameDescriptor, NamedDescriptor {

    @Description("The artifact id the version belongs to.")
    @Incoming
    @ContainsVersion
    MavenArtifactIdDescriptor getArtifactId();

    void setArtifactId(MavenArtifactIdDescriptor artifactId);

    @Description("The artifacts available for the version.")
    @Relation("CONTAINS_ARTIFACT")
    Set<MavenArtifactDescriptor> getArtifacts();

}
