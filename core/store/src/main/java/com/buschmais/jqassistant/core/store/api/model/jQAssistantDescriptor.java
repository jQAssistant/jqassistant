package com.buschmais.jqassistant.core.store.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("An element representing internal information of jQAssistant, e.g. executed tasks, rules or suppressions.")
@Label("jQAssistant")
@Abstract
public interface jQAssistantDescriptor extends Descriptor {
}
