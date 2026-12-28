package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.jqassistant.plugin.java.api.report.Java;
import com.buschmais.xo.neo4j.api.annotation.Relation;

import static com.buschmais.jqassistant.plugin.java.api.report.Java.JavaLanguageElement.WriteField;
import static com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import static com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

/**
 * Defines a WRITES relation between a method and a field.
 */
@Description("A write access to a field by a method.")
@Relation("WRITES")
@Java(WriteField)
public interface WritesDescriptor extends Descriptor, LineNumberDescriptor {

    @Description("The method that writes the field.")
    @Outgoing
    MethodDescriptor getMethod();

    @Description("The field that is written.")
    @Incoming
    FieldDescriptor getField();

}
