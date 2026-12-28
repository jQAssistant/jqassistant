package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.jqassistant.plugin.java.api.report.Java;
import com.buschmais.xo.neo4j.api.annotation.Relation;

import static com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import static com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

/**
 * Defines a THROWS relation between a {@link MethodDescriptor} and a {@link TypeDescriptor}.
 */
@Description("An exception type is declared or actually thrown by a method.")
@Relation("THROWS")
@Java(Java.JavaLanguageElement.Throws)
public interface ThrowsDescriptor extends Descriptor, LineNumberDescriptor {

    @Description("If true the exception is declared by the method signature, otherwise it is thrown within the method body.")
    boolean isDeclaration();

    void setDeclaration(boolean declaration);

    @Description("The method that declares or throws the exception.")
    @Outgoing
    MethodDescriptor getThrowingMethod();

    @Description("The type of the declared or thrown exception.")
    @Incoming
    TypeDescriptor getThrownType();

}
