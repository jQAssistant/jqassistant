package com.buschmais.jqassistant.core.store.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Indexed;
import com.buschmais.xo.neo4j.api.annotation.Property;

/**
 * Base interface for all indexed descriptors having a property full qualified
 * name.
 */
@Description("An element that is identified by a fully qualified name.")
public interface FullQualifiedNameDescriptor extends Descriptor {

    /**
     * Return the full qualified name.
     *
     * @return The full qualified name.
     */
    @Description("The fully qualified name of the element, e.g. 'java.lang.Object' for a Java type.")
    @Property("fqn")
    @Indexed
    public String getFullQualifiedName();

    /**
     * Set the full qualified name.
     *
     * @param fullQualifiedName
     *            The full qualified name.
     */
    public void setFullQualifiedName(String fullQualifiedName);

}
