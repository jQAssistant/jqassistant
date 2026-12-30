package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Denotes an interface type.
 */
@Description("A scanned Java interface.")
@Label("Interface")
public interface InterfaceTypeDescriptor extends TypeClassFileDescriptor {
}
