package com.buschmais.jqassistant.plugin.common.api.model;

import java.util.Set;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;

/**
 * Represents a file.
 */
@Description("A file, may be further qualified by its type, e.g. as directory, archive or XML document.")
@Label(value = "File", usingIndexedPropertyOf = FileNameDescriptor.class)
public interface FileDescriptor extends PathDescriptor, FileNameDescriptor {

    /**
     * Return the parents (directories, artifacts) containing this
     * {@link FileDescriptor}.
     *
     * @return The parents.
     */
    @Description("The containers of the file, e.g. directories, archives or artifacts.")
    @Incoming
    @Relation("CONTAINS")
    Set<FileDescriptor> getParents();

}
