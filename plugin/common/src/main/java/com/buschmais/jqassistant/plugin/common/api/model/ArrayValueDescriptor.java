package com.buschmais.jqassistant.plugin.common.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Represents an array value.
 */
@Description("An array value, i.e. an ordered collection of other values.")
@Label("Array")
public interface ArrayValueDescriptor extends ValueDescriptor<List<ValueDescriptor<?>>> {

    @Description("The values contained in the array, their names represent the index, e.g. '[0]'.")
    @Relation("CONTAINS")
    @Override
    List<ValueDescriptor<?>> getValue();

    @Override
    void setValue(List<ValueDescriptor<?>> value);

}
