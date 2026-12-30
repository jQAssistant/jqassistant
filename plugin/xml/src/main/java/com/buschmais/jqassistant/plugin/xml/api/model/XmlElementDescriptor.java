package com.buschmais.jqassistant.plugin.xml.api.model;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Description("An XML element, the name represents the local name without namespace prefix.")
@Label("Element")
public interface XmlElementDescriptor extends XmlDescriptor, OfNamespaceDescriptor, SiblingDescriptor, LineNumberDescriptor {

    @Description("The child elements.")
    @Outgoing
    @HasElement
    List<XmlElementDescriptor> getElements();

    @Description("The parent element, not present for the root element.")
    @Incoming
    @HasElement
    XmlElementDescriptor getParent();

    void setParent(XmlElementDescriptor parent);

    @Description("The attributes of the element.")
    @Relation("HAS_ATTRIBUTE")
    List<XmlAttributeDescriptor> getAttributes();

    @Description("The texts contained in the element, including CDATA sections.")
    @Relation("HAS_TEXT")
    List<XmlTextDescriptor> getCharacters();

    @Description("The namespaces declared by the element.")
    @Relation("DECLARES_NAMESPACE")
    List<XmlNamespaceDescriptor> getDeclaredNamespaces();

    @Description("The first child node (element or text) in document order.")
    @Relation("HAS_FIRST_CHILD")
    XmlDescriptor getFirstChild();

    void setFirstChild(XmlDescriptor firstChild);

    @Description("The last child node (element or text) in document order.")
    @Relation("HAS_LAST_CHILD")
    XmlDescriptor getLastChild();

    void setLastChild(XmlDescriptor lastChild);

    @Relation("HAS_ELEMENT")
    @Retention(RUNTIME)
    @Target(METHOD)
    @interface HasElement {
    }
}
