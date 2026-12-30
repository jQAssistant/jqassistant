package com.buschmais.jqassistant.plugin.json.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Represents a key found in a JSON document.
 */
@Description("A key of a JSON object.")
@Label("Key")
public interface JSONKeyDescriptor extends JSONDescriptor {

    @Description("The value which is assigned to the key.")
    @Relation("HAS_VALUE")
    JSONValueDescriptor getValue();

    void setValue(JSONValueDescriptor value);

    @Description("The name of the key.")
    @Property("name")
    String getName();

    void setName(String name);
}
