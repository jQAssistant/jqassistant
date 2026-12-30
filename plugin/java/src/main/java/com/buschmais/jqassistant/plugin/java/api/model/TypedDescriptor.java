package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.java.api.model.generics.BoundDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Interface for value descriptors which provide a type information.
 */
@Description("Template for elements having a Java type, e.g. fields, parameters, variables or annotations.")
public interface TypedDescriptor {

    @Description("The (raw) Java type of the element.")
    @Relation("OF_TYPE")
    TypeDescriptor getType();

    void setType(TypeDescriptor type);

    @Description("The generic type of the element, only present if generic type information is available.")
    @Relation("OF_GENERIC_TYPE")
    BoundDescriptor getGenericType();

    void setGenericType(BoundDescriptor genericType);
}
