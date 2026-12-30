package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.ValueDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Represents a class value (e.g. a referenced class).
 */
@Description("A value referencing a Java type, e.g. the annotation attribute value 'String.class'.")
public interface ClassValueDescriptor extends ValueDescriptor<TypeDescriptor>, ClassDescriptor {

    @Description("The referenced Java type.")
    @Relation("IS")
    @Override
    TypeDescriptor getValue();

    @Override
    void setValue(TypeDescriptor typeDescriptor);

}
