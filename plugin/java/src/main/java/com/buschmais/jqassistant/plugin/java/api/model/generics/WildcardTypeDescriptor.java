package com.buschmais.jqassistant.plugin.java.api.model.generics;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("A wildcard type, e.g. '?', '? extends Number' or '? super Integer'. An unbound wildcard has neither upper nor lower bounds.")
@Label("WildcardType")
public interface WildcardTypeDescriptor extends BoundDescriptor {

    @Description("The upper bounds of the wildcard, e.g. 'Number' for '? extends Number'.")
    @Relation("HAS_UPPER_BOUND")
    List<BoundDescriptor> getUpperBounds();

    @Description("The lower bounds of the wildcard, e.g. 'Integer' for '? super Integer'.")
    @Relation("HAS_LOWER_BOUND")
    List<BoundDescriptor> getLowerBounds();
}
