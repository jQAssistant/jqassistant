package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Property;

@Description("Template for elements having a position, e.g. method parameters.")
public interface IndexTemplate {

    @Description("The position of the element, starting with 0.")
    @Property("index")
    int getIndex();

    void setIndex(int index);

}
