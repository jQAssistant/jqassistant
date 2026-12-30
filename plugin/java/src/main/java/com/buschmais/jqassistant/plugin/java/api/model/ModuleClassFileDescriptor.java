package com.buschmais.jqassistant.plugin.java.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

@Description("A scanned Java module declaration (JPMS), i.e. 'module-info.class'.")
@Label("Module")
public interface ModuleClassFileDescriptor extends ClassFileDescriptor, ModuleDescriptor, AccessModifierDescriptor {

    @Description("The version of the module (optional).")
    String getVersion();

    void setVersion(String version);

    @Description("Indicates that the module is open, i.e. all of its packages are accessible by reflection.")
    Boolean isOpen();

    void setOpen(Boolean open);

    @Description("The declared main class of the module (optional).")
    @Relation("DECLARES_MAIN_CLASS")
    TypeDescriptor getMainClass();

    void setMainClass(TypeDescriptor mainClassType);

    @Description("The dependencies to modules required by the module.")
    @Outgoing
    List<RequiresDescriptor> getRequiredModules();

    @Description("The package exports declared by the module.")
    @Relation("EXPORTS")
    List<ExportedPackageDescriptor> getExportedPackages();

    @Description("The types of the services used by the module.")
    @Relation("USES")
    List<TypeDescriptor> getUsesServices();

    @Description("The services provided by the module.")
    @Relation("PROVIDES")
    List<ProvidedServiceDescriptor> getProvidesServices();

    @Description("The packages opened by the module, i.e. for access by reflection.")
    @Relation("OPENS")
    List<OpenPackageDescriptor> getOpenPackages();
}
