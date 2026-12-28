package com.buschmais.jqassistant.plugin.json.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;

/**
 * Represents a scalar value found in a JSON document.
 */
@Description("A scalar JSON value, i.e. a string, number, boolean or null.")
@Label("Scalar")
public interface JSONScalarValueDescriptor extends JSONValueDescriptor {

    @Description("The scalar value.")
    @Property("value")
    Object getValue();

    void setValue(Object value);

}
