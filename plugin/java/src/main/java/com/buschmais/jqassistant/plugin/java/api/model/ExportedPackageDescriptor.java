package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("An exported package declaration of a Java module, i.e. public types of the package are accessible by other modules.")
@Label("ExportedPackage")
public interface ExportedPackageDescriptor extends JavaDescriptor, PackageToModuleDescriptor {
}
