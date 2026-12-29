package com.buschmais.jqassistant.plugin.java.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.java.api.model.generics.BoundDescriptor;
import com.buschmais.jqassistant.plugin.java.api.report.Java;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("A Java type that has been scanned from a class file, i.e. a class, interface, enumeration, record or annotation type.")
@Java(Java.JavaLanguageElement.Type)
public interface TypeClassFileDescriptor extends ClassFileDescriptor, TypeDescriptor, AccessModifierDescriptor, AbstractDescriptor {

    /**
     * Return the super class.
     *
     * @return The super class.
     */
    @Description("The (raw) super class of the type.")
    @Relation("EXTENDS")
    TypeDescriptor getSuperClass();

    /**
     * Set the super class.
     *
     * @param superClass
     *     The super class.
     */
    void setSuperClass(TypeDescriptor superClass);

    /**
     * Return the generic super class.
     *
     * @return The generic super class.
     */
    @Description("The generic super class of the type, only present if the type declares generic type information.")
    @Relation("EXTENDS_GENERIC")
    BoundDescriptor getGenericSuperClass();

    /**
     * Set the generic super class.
     *
     * @param genericSuperClass
     *     The generic super class.
     */
    void setGenericSuperClass(BoundDescriptor genericSuperClass);

    /**
     * Return the implemented interfaces.
     *
     * @return The implemented interfaces.
     */
    @Description("The (raw) interfaces implemented by the type. Interfaces extending other interfaces also use this relation.")
    @Relation("IMPLEMENTS")
    List<TypeDescriptor> getInterfaces();

    /**
     * Return the implemented generic interfaces.
     *
     * @return The implemented generic interfaces.
     */
    @Description("The generic interfaces implemented by the type, only present if the type declares generic type information.")
    @Relation("IMPLEMENTS_GENERIC")
    List<BoundDescriptor> getGenericInterfaces();
}
