package com.buschmais.jqassistant.plugin.java.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.FullQualifiedNameDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;

@Description("A Java module (JPMS), identified by its fully qualified name.")
@Label("Module")
public interface ModuleDescriptor extends JavaByteCodeDescriptor, FullQualifiedNameDescriptor {

    @Description("The dependencies from modules requiring this module.")
    @Incoming
    List<RequiresDescriptor> getRequiringModules();

}
