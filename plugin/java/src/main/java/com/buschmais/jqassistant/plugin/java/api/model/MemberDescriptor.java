package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.NamedDescriptor;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Label;

import static com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;

/**
 * Defines a member of Java type.
 */
@Description("A member of a Java type, i.e. a field or method.")
@Label("Member")
@Abstract
public interface MemberDescriptor extends JavaByteCodeDescriptor, NamedDescriptor, SignatureDescriptor, AnnotatedDescriptor, AccessModifierDescriptor {

    /**
     * Return the declaring type.
     *
     * @return The declaring type.
     */
    @Description("The Java type that declares the member.")
    @Incoming
    @Declares
    TypeDescriptor getDeclaringType();

}
