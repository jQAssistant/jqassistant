package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Represents a primitive value.
 */
@Description("Qualifies an element as primitive value, e.g. a number, boolean or string.")
@Label("Primitive")
@Abstract
public interface PrimitiveDescriptor extends JavaByteCodeDescriptor {
}
