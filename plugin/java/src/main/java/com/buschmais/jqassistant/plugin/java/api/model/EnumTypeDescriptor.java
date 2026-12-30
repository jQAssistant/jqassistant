package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;

/**
 * Denotes an enumeration type.
 */
@Description("A scanned Java enumeration type.")
public interface EnumTypeDescriptor extends TypeClassFileDescriptor, EnumDescriptor {
}
