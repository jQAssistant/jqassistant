package com.buschmais.jqassistant.plugin.common.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

@Description("A dependency between two artifacts.")
@Relation("DEPENDS_ON")
public interface DependsOnDescriptor extends AbstractDependencyDescriptor {

    @Description("The artifact that declares the dependency.")
    @Outgoing
    ArtifactDescriptor getDependent();

    @Description("The artifact that is depended on.")
    @Incoming
    ArtifactDescriptor getDependency();

}
