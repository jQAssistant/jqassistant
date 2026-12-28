package com.buschmais.jqassistant.plugin.maven3.api.model;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.FullQualifiedNameDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.NamedDescriptor;
import com.buschmais.jqassistant.plugin.maven3.api.model.MavenGroupIdDescriptor.ContainsArtifactId;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Description("An artifact id located in a group id of a Maven repository.")
@Label(value = "ArtifactId", usingIndexedPropertyOf = FullQualifiedNameDescriptor.class)
public interface MavenArtifactIdDescriptor extends MavenDescriptor, FullQualifiedNameDescriptor, NamedDescriptor {

    @Relation("CONTAINS_VERSION")
    @Retention(RUNTIME)
    @Target(METHOD)
    @interface ContainsVersion {
    }

    @Description("The group id containing the artifact id.")
    @Incoming
    @ContainsArtifactId
    MavenGroupIdDescriptor getGroupId();

    void setGroupId(MavenGroupIdDescriptor groupId);

    @Description("The versions available for the artifact id.")
    @ContainsVersion
    List<MavenVersionDescriptor> getVersions();

}
