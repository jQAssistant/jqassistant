package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

@Description("A dependency between two Java modules.")
@Relation("REQUIRES")
public interface RequiresDescriptor extends AccessModifierDescriptor, Descriptor {

    @Description("The module that declares the dependency.")
    @Outgoing
    ModuleClassFileDescriptor getRequiringModule();

    @Description("The module that is required.")
    @Incoming
    ModuleDescriptor getRequiredModule();
}
