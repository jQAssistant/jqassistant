package com.buschmais.jqassistant.plugin.java.api.model.generics;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.jqassistant.plugin.java.api.model.IndexTemplate;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

@Description("An actual type argument of a parameterized type, the index represents the position of the argument.")
@Relation("HAS_ACTUAL_TYPE_ARGUMENT")
public interface HasActualTypeArgumentDescriptor extends IndexTemplate, Descriptor {

    @Description("The parameterized type that has the type argument.")
    @Outgoing
    ParameterizedTypeDescriptor getParameterizedType();

    @Description("The bound used as type argument, e.g. 'String' for 'java.util.List<String>'.")
    @Incoming
    BoundDescriptor getTypeArgument();
}
