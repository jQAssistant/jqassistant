package com.buschmais.jqassistant.plugin.maven3.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.FullQualifiedNameDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.NamedDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("A Maven project, identified by '<groupId>:<artifactId>:<version>'.")
@Label(value = "Project", usingIndexedPropertyOf = FullQualifiedNameDescriptor.class)
public interface MavenProjectDescriptor extends MavenDescriptor, MavenCoordinatesDescriptor,
                                                FullQualifiedNameDescriptor, NamedDescriptor {

}
