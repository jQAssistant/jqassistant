package com.buschmais.jqassistant.core.store.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.api.CompositeObject;

/**
 * Base interface for all descriptors (e.g. classes, fields, methods, etc.)
 */
@Description("Base type of all nodes and relations managed by jQAssistant.")
public interface Descriptor extends CompositeObject {
}
