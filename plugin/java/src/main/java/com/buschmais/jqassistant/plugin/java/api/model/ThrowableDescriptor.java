package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Represents a {@link Throwable}.
 */
@Description("Qualifies a Java type as throwable, i.e. it is declared, thrown or caught as exception by a method.")
@Label("Throwable")
public interface ThrowableDescriptor extends TypeDescriptor {
}
