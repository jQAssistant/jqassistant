package com.buschmais.jqassistant.plugin.json.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Represents a value found in a JSON document.
 */
@Description("A JSON value, i.e. an object, array or scalar value.")
@Label("Value")
public interface JSONValueDescriptor extends JSONDescriptor {
}

