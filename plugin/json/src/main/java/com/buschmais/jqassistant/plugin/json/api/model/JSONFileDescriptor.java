package com.buschmais.jqassistant.plugin.json.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.FileDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.ValidDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Represents a file containing an JSON document.
 */
@Description("A file containing a JSON document.")
public interface JSONFileDescriptor extends JSONDescriptor, FileDescriptor, ValidDescriptor {

    @Description("The root value of the JSON document, i.e. an object, array or scalar value.")
    @Relation("CONTAINS")
    JSONValueDescriptor getValue();

    void setValue(JSONValueDescriptor value);

}
