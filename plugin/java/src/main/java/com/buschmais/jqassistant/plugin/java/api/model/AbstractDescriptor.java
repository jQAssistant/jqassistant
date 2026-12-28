package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Property;

@Description("Template for Java elements that can be declared abstract.")
public interface AbstractDescriptor {

    @Description("Indicates that the element is declared abstract, only present if true.")
    @Property("abstract")
    Boolean isAbstract();

    void setAbstract(Boolean isAbstract);

}
