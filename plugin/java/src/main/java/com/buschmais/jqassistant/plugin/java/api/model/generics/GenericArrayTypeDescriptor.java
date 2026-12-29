package com.buschmais.jqassistant.plugin.java.api.model.generics;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("A generic array type, e.g. 'T[]' or 'List<String>[]'.")
@Label("GenericArrayType")
public interface GenericArrayTypeDescriptor extends BoundDescriptor {

    @Description("The component type of the array, e.g. 'T' for 'T[]'.")
    @Relation("HAS_COMPONENT_TYPE")
    BoundDescriptor getComponentType();

    void setComponentType(BoundDescriptor componentType);

}
