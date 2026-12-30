package com.buschmais.jqassistant.plugin.common.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("A directory or any other container of files, e.g. an archive.")
@Label("Directory")
public interface DirectoryDescriptor extends FileDescriptor {

    /**
     * Return the contained descriptors.
     *
     * @return The contained descriptors.
     */
    @Description("The files and directories contained in the directory.")
    @Relation("CONTAINS")
    List<FileDescriptor> getContains();

}
