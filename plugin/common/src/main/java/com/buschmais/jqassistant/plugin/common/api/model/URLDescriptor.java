package com.buschmais.jqassistant.plugin.common.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Qualifies a URL {@link Descriptor}, e.g. for {@link FileDescriptor}.
 */
@Description("Qualifies an element (e.g. a file) as resource that has been retrieved from a URL.")
@Label("URL")
public interface URLDescriptor extends Descriptor {
}
