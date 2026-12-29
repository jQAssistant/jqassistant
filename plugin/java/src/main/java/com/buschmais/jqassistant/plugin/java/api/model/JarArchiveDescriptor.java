package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.ZipArchiveDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("A Java archive (JAR file).")
@Label("Jar")
public interface JarArchiveDescriptor extends JavaArtifactFileDescriptor, ZipArchiveDescriptor {
}
