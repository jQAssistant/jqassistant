package com.buschmais.jqassistant.plugin.java.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("Base type for package declarations of a Java module that can be restricted to specific modules, i.e. exports and opens.")
public interface PackageToModuleDescriptor extends Descriptor, AccessModifierDescriptor {

    @Description("The declared Java package.")
    @Relation("OF_PACKAGE")
    PackageDescriptor getPackage();

    void setPackage(PackageDescriptor target);

    @Description("The modules the declaration is restricted to. If empty it applies to all modules.")
    @Relation("TO_MODULE")
    List<ModuleDescriptor> getToModules();

}
