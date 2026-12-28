package com.buschmais.jqassistant.plugin.maven3.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.AbstractDependencyDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("A dependency declaration of a Maven POM, profile or plugin.")
@Label("Dependency")
public interface MavenDependencyDescriptor extends MavenDescriptor, AbstractDependencyDescriptor {

    @Description("The artifact that is referenced by the dependency.")
    @Relation("TO_ARTIFACT")
    MavenArtifactDescriptor getToArtifact();

    void setToArtifact(MavenArtifactDescriptor toArtifact);

    @Description("The exclusions of transitive dependencies.")
    @Relation("EXCLUDES")
    List<MavenExcludesDescriptor> getExclusions();

}
