package com.buschmais.jqassistant.plugin.json.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Represents an JSON array found within a JSON document.
 */
@Description("A JSON array.")
@Label("Array")
public interface JSONArrayDescriptor extends JSONValueDescriptor {

    @Description("The values contained in the array.")
    @Relation("CONTAINS_VALUE")
    List<JSONDescriptor> getValues();

}
