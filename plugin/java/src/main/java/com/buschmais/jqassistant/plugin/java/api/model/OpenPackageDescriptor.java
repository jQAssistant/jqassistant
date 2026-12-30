package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("An open package declaration of a Java module, i.e. types of the package are accessible by reflection at runtime.")
@Label("OpenPackage")
public interface OpenPackageDescriptor extends JavaDescriptor, PackageToModuleDescriptor {
}
