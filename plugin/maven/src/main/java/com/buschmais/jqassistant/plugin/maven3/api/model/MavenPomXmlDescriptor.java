package com.buschmais.jqassistant.plugin.maven3.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.ValidDescriptor;
import com.buschmais.jqassistant.plugin.maven3.api.report.Maven;
import com.buschmais.jqassistant.plugin.xml.api.model.XmlFileDescriptor;

import static com.buschmais.jqassistant.plugin.maven3.api.report.Maven.MavenLanguageElement.Pom;

@Description("A Maven POM represented by an XML file, e.g. 'pom.xml'.")
@Maven(Pom)
public interface MavenPomXmlDescriptor extends MavenPomDescriptor, XmlFileDescriptor, ValidDescriptor {
}
