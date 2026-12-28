package com.buschmais.jqassistant.plugin.maven3.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("An element that can declare Maven dependencies, i.e. a POM, profile or plugin.")
public interface MavenDependentDescriptor extends Descriptor {

    @Description("The declared dependencies.")
    @Relation("DECLARES_DEPENDENCY")
    List<MavenDependencyDescriptor> getDeclaresDependencies();

    @Description("The managed dependencies, i.e. defaults (e.g. version, scope) for dependencies declared by this or derived projects.")
    @Relation("MANAGES_DEPENDENCY")
    List<MavenDependencyDescriptor> getManagesDependencies();
}
