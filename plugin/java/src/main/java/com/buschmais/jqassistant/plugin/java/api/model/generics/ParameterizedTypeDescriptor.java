package com.buschmais.jqassistant.plugin.java.api.model.generics;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

@Description("A parameterized type, e.g. 'java.util.List<String>'.")
@Label("ParameterizedType")
public interface ParameterizedTypeDescriptor extends BoundDescriptor {

    @Description("The actual type arguments, e.g. 'String' for 'java.util.List<String>'.")
    @Outgoing
    @Relation
    List<HasActualTypeArgumentDescriptor> getActualTypeArguments();

}
