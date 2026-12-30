package com.buschmais.jqassistant.plugin.java.api.model.generics;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.NamedDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;

@Description("A type variable, e.g. 'T' declared by 'class Box<T>'. If used by an inner class but declared by an outer class it is referenced from the inner class by REQUIRES_TYPE_PARAMETER.")
@Label("TypeVariable")
public interface TypeVariableDescriptor extends BoundDescriptor, NamedDescriptor {

    @Description("The declaration of the type variable by a Java type or method.")
    @Incoming
    GenericDeclarationDeclaresTypeParameter getDeclaredBy();

    @Description("The upper bounds of the type variable, e.g. 'Number' for 'T extends Number'.")
    @Relation("HAS_UPPER_BOUND")
    List<BoundDescriptor> getUpperBounds();

}
