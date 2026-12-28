package com.buschmais.jqassistant.plugin.common.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("An archive file containing other files, e.g. a ZIP or TAR archive.")
@Label("Archive")
public interface ArchiveDescriptor extends DirectoryDescriptor {
}
