package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Denotes a record type.
 */
@Description("A scanned Java record.")
@Label("Record")
public interface RecordTypeDescriptor extends TypeClassFileDescriptor {
}
