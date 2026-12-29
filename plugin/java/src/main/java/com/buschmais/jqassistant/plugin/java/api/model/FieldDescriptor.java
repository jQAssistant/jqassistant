package com.buschmais.jqassistant.plugin.java.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.java.api.report.Java;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Describes a field (i.e. static or instance variable) of a Java class.
 */
@Description("A field of a Java type, i.e. a static or instance variable.")
@Java(Java.JavaLanguageElement.Field)
@Label(value = "Field")
public interface FieldDescriptor extends MemberDescriptor, TypedDescriptor, AccessModifierDescriptor {

    /**
     * @return the transientField
     */
    @Description("Indicates that the field is declared transient.")
    @Property("transient")
    Boolean isTransient();

    /**
     * @param transientField
     *            the transientField to set
     */
    void setTransient(Boolean transientField);

    /**
     * @return the volatileField
     */
    @Description("Indicates that the field is declared volatile.")
    @Property("volatile")
    Boolean isVolatile();

    /**
     * @param volatileField
     *            the volatileField to set
     */
    void setVolatile(Boolean volatileField);

    @Description("The write accesses to the field by methods.")
    List<WritesDescriptor> getWrittenBy();

    @Description("The read accesses to the field by methods.")
    List<ReadsDescriptor> getReadBy();

    @Description("The constant value which is used for initializing the field (optional).")
    @Relation("HAS")
    PrimitiveValueDescriptor getValue();

    void setValue(PrimitiveValueDescriptor valueDescriptor);
}
