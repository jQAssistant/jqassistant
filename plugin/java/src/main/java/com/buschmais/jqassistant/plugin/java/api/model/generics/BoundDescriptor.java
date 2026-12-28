package com.buschmais.jqassistant.plugin.java.api.model.generics;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.java.api.model.JavaByteCodeDescriptor;
import com.buschmais.jqassistant.plugin.java.api.model.TypeDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;

@Description("A bound of a generic type, may be qualified as type variable, parameterized type, wildcard type or generic array type.")
@Label("Bound")
public interface BoundDescriptor extends JavaByteCodeDescriptor {

    @Description("The raw type of the bound, e.g. 'java.util.List' for the parameterized type 'java.util.List<String>'.")
    @Relation("OF_RAW_TYPE")
    TypeDescriptor getRawType();

    void setRawType(TypeDescriptor rawType);

    @Description("The usages of the bound as actual type argument of parameterized types.")
    @Incoming
    List<HasActualTypeArgumentDescriptor> getParameterizedType();

}
