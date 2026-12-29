package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.FullQualifiedNameDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.NamedDescriptor;

/**
 * Defines a common base descriptor for all members of {@link PackageDescriptor}s.
 */
@Description("An element that is contained in a Java package, i.e. a type or another package.")
public interface PackageMemberDescriptor extends FullQualifiedNameDescriptor, NamedDescriptor {
}
