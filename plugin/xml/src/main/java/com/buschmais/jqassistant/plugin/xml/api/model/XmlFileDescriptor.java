package com.buschmais.jqassistant.plugin.xml.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.FileDescriptor;

@Description("A file containing an XML document.")
public interface XmlFileDescriptor extends XmlDocumentDescriptor, FileDescriptor {
}
