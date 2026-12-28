package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.NamedDescriptor;
import com.buschmais.jqassistant.plugin.java.api.report.Java;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;

/**
 * Describes a field (i.e. static or instance variable) of a Java class.
 */
@Description("A local variable of a Java method, only available if enabled by the scanner configuration.")
@Java(Java.JavaLanguageElement.Field)
@Label(value = "Variable")
public interface VariableDescriptor extends JavaByteCodeDescriptor, SignatureDescriptor, NamedDescriptor, TypedDescriptor {

    @Description("The method that declares the variable.")
    @Declares
    @Incoming
    MethodDescriptor getMethod();
}
