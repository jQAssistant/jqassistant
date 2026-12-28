package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.ValueDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Property;

/**
 * Represents a primitive value.
 */
@Description("A primitive value, e.g. a number, boolean or string used as annotation attribute or for initializing a field.")
public interface PrimitiveValueDescriptor extends PrimitiveDescriptor, TypedDescriptor, ValueDescriptor<Object> {

    @Description("The primitive value.")
    @Property("value")
    @Override
    Object getValue();

    @Override
    void setValue(Object value);
}
