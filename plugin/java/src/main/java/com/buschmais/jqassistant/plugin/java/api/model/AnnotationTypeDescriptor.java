package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;

/**
 * Denotes an annotation type.
 */
@Description("A scanned Java annotation type, e.g. 'public @interface MyAnnotation'.")
public interface AnnotationTypeDescriptor extends TypeClassFileDescriptor, AnnotationDescriptor {
}
