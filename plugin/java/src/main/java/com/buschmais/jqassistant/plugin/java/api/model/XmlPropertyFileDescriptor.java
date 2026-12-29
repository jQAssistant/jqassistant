package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.xml.api.model.XmlDocumentDescriptor;

/**
 * A descriptor representing a XML based property file.
 */
@Description("A Java property file in XML format.")
public interface XmlPropertyFileDescriptor
    extends PropertyFileDescriptor, XmlDocumentDescriptor {
}
