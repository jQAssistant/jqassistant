package com.buschmais.jqassistant.plugin.common.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("A ZIP archive.")
@Label("Zip")
public interface ZipArchiveDescriptor extends ArchiveDescriptor, ValidDescriptor {
}
