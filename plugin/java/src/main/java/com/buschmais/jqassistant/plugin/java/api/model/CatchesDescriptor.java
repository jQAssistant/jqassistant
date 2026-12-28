package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

@Description("An exception type is caught by a method.")
@Relation("CATCHES")
public interface CatchesDescriptor extends Descriptor {

    @Description("The method that catches the exception.")
    @Outgoing
    MethodDescriptor getMethod();

    @Description("The type of the caught exception.")
    @Incoming
    TypeDescriptor getExceptionType();

    @Description("The first line number (inclusive) of the code block for which the exception is caught.")
    Integer getFirstLineNumber();

    void setFirstLineNumber(Integer firstLineNumber);

    @Description("The last line number (exclusive) of the code block for which the exception is caught.")
    Integer getLastLineNumber();

    void setLastLineNumber(Integer lastLineNumber);
}
