package com.buschmais.jqassistant.plugin.json.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Represents an object found in a JSON document.
 */
@Description("A JSON object, i.e. a set of key-value pairs.")
@Label("Object")
public interface JSONObjectDescriptor extends JSONValueDescriptor {

    @Description("The keys of the object.")
    @Relation("HAS_KEY")
    List<JSONKeyDescriptor> getKeys();
}
