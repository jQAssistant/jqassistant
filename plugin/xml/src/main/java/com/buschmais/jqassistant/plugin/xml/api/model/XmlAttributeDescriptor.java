package com.buschmais.jqassistant.plugin.xml.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("An attribute of an XML element.")
@Label("Attribute")
public interface XmlAttributeDescriptor extends XmlDescriptor, OfNamespaceDescriptor {

    @Description("The value of the attribute.")
    String getValue();
    void setValue(String value);

}
