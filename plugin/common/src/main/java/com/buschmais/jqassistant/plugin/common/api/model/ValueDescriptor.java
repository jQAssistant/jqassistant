package com.buschmais.jqassistant.plugin.common.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Interface for value descriptors.
 * 
 * @param <V>
 *            The value type.
 */
@Description("A named value, may be further qualified by its type, e.g. as property, primitive or array.")
@Label("Value")
public interface ValueDescriptor<V> extends NamedDescriptor {

    /**
     * Set the value.
     * 
     * @param value
     *            The value.
     */
    void setValue(V value);

    /**
     * Return the value.
     * 
     * @return The value.
     */
    @Description("The value, either represented by a property or by a relation to other nodes, depending on the type.")
    V getValue();
}
