package com.buschmais.jqassistant.plugin.xml.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("A namespace declaration of an XML element.")
@Label("Namespace")
public interface XmlNamespaceDescriptor extends XmlDescriptor {

    @Description("The prefix of the namespace, not present for default namespaces.")
    String getPrefix();
    void setPrefix(String prefix);

    @Description("The URI of the namespace.")
    String getUri();
    void setUri(String namespaceURI);
}
