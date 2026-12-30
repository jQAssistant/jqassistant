package com.buschmais.jqassistant.plugin.xml.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("A CDATA section of an XML element.")
@Label("CData")
public interface XmlCDataDescriptor extends XmlTextDescriptor {

}
