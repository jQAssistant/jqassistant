package com.buschmais.jqassistant.plugin.xml.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.NamedDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("A named XML element or attribute that may belong to a namespace.")
public interface OfNamespaceDescriptor extends NamedDescriptor {

    @Description("The namespace declaration for the prefix of the element or attribute, only present if a prefix is used.")
    @Relation("OF_NAMESPACE")
    XmlNamespaceDescriptor getNamespaceDeclaration();

    void setNamespaceDeclaration(XmlNamespaceDescriptor namespaceDescriptor);
}
