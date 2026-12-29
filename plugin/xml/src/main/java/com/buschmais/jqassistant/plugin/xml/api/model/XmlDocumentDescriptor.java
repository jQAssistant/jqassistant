package com.buschmais.jqassistant.plugin.xml.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

@Description("An XML document.")
@Label("Document")
public interface XmlDocumentDescriptor extends XmlDescriptor, LineNumberDescriptor {

    @Description("The root element of the document.")
    @Relation("HAS_ROOT_ELEMENT")
    @Outgoing
    XmlElementDescriptor getRootElement();

    void setRootElement(XmlElementDescriptor rootElement);

    @Description("The XML version specified by the XML declaration, e.g. '1.0'.")
    String getXmlVersion();

    void setXmlVersion(String version);

    @Description("The character encoding specified by the XML declaration, e.g. 'UTF-8'.")
    String getCharacterEncodingScheme();

    void setCharacterEncodingScheme(String characterEncodingScheme);

    @Description("The value of the 'standalone' attribute of the XML declaration.")
    boolean isStandalone();

    void setStandalone(boolean standalone);

    @Description("Indicates if the document is well-formed, i.e. it could be parsed completely.")
    boolean isXmlWellFormed();

    void setXmlWellFormed(boolean wellFormed);
}
