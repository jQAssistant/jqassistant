package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;

/**
 * Denotes a class type.
 */
@Description("A scanned Java class.")
public interface ClassTypeDescriptor extends TypeClassFileDescriptor, ClassDescriptor {
}
