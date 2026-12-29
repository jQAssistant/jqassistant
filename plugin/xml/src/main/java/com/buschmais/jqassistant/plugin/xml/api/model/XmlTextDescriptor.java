package com.buschmais.jqassistant.plugin.xml.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("A non-empty text contained in an XML element.")
@Label("Text")
public interface XmlTextDescriptor extends XmlDescriptor, SiblingDescriptor, LineNumberDescriptor {

    @Description("The text without leading and trailing whitespace.")
    String getValue();

    void setValue(String value);


}
