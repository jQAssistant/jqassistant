package com.buschmais.jqassistant.plugin.xml.api.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

@Description("Template for child nodes of an XML element which are ordered as siblings, i.e. elements and texts.")
public interface SiblingDescriptor {

    @Description("The next sibling in document order.")
    @Outgoing
    @HasSibling
    XmlDescriptor getNextSibling();
    void setNextSibling(XmlDescriptor nextSibling);

    @Description("The previous sibling in document order.")
    @Incoming
    @HasSibling
    XmlDescriptor getPreviousSibling();
    void setPreviousSibling(XmlDescriptor nextSibling);

    @Relation("HAS_SIBLING")
    @Retention(RetentionPolicy.RUNTIME)
    public @interface HasSibling {
    }

}
