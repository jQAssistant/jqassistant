package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.jqassistant.plugin.java.api.report.Java;
import com.buschmais.xo.neo4j.api.annotation.Relation;

import static com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import static com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

/**
 * Defines an INVOKES relation between two methods.
 */
@Description("An invocation of a method by another method, including references from lambda expressions and method references.")
@Relation("INVOKES")
@Java(Java.JavaLanguageElement.MethodInvocation)
public interface InvokesDescriptor extends Descriptor, LineNumberDescriptor {

    @Description("The method that performs the invocation.")
    @Outgoing
    MethodDescriptor getInvokingMethod();

    @Description("The method that is invoked.")
    @Incoming
    MethodDescriptor getInvokedMethod();

}
