package com.buschmais.jqassistant.plugin.yaml2.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("Qualifies a YAML structure that is used as complex key of a map.")
@Label("ComplexKeyValue")
public interface YMLComplexKeyValue extends YMLDescriptor {
}
