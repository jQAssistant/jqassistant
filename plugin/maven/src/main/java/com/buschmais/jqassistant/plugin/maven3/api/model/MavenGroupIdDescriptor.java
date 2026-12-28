package com.buschmais.jqassistant.plugin.maven3.api.model;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.NamedDescriptor;
import com.buschmais.jqassistant.plugin.maven3.api.model.MavenRepositoryDescriptor.ContainsGroupId;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Description("A group id located in a Maven repository.")
@Label(value = "GroupId", usingIndexedPropertyOf = NamedDescriptor.class)
public interface MavenGroupIdDescriptor extends MavenDescriptor, NamedDescriptor {

    @Relation("CONTAINS_ARTIFACT_ID")
    @Retention(RUNTIME)
    @Target(METHOD)
    @interface ContainsArtifactId {
    }

    @Description("The repository containing the group id.")
    @Incoming
    @ContainsGroupId
    MavenRepositoryDescriptor getRepository();

    void setRepository(MavenRepositoryDescriptor repository);

    @Description("The artifact ids contained in the group id.")
    @ContainsArtifactId
    List<MavenArtifactIdDescriptor> getArtifactIds();

}
