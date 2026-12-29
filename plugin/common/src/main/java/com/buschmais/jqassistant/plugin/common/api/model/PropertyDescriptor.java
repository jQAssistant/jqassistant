package com.buschmais.jqassistant.plugin.common.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;

/**
 * Represents a property value.
 */
@Description("A property, i.e. a key-value pair with the name representing the key.")
@Label("Property")
public interface PropertyDescriptor extends ValueDescriptor<String> {

    @Description("The value of the property.")
    @Property("value")
    @Override
    String getValue();

    @Override
    void setValue(String value);

}
