package com.buschmais.jqassistant.plugin.common.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("An application.")
@Label("Application")
public interface ApplicationDescriptor extends Descriptor {
}
