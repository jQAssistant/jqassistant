package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Describes a parameter of a method.
 */
@Description("A parameter of a Java method.")
@Label(value = "Parameter")
public interface ParameterDescriptor extends JavaByteCodeDescriptor, TypedDescriptor, AnnotatedDescriptor, IndexTemplate {

}
