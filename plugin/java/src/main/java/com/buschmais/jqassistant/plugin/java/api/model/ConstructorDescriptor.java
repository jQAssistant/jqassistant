package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.java.api.report.Java;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("A constructor of a Java type.")
@Java(Java.JavaLanguageElement.Constructor)
@Label(value = "Constructor")
public interface ConstructorDescriptor extends MethodDescriptor {
}
