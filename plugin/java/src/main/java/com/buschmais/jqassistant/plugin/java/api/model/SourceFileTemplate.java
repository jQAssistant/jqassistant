package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.FileDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * A template for files or directories referencing a source {@link FileDescriptor}.
 */
@Description("Template for elements which are compiled from or represented by a source file or directory.")
public interface SourceFileTemplate {

    /**
     * Return the {@link FileDescriptor} representing the source file.
     *
     * @return The {@link FileDescriptor} representing the source file.
     */
    @Description("The source file or directory of the element, only present if it has been resolved.")
    @Relation
    FileDescriptor getHasSourceFile();

    /**
     * Set the {@link FileDescriptor} representing the source file.
     *
     * @param sourceFileDescriptor
     *     The {@link FileDescriptor} representing the source file..
     */
    void setHasSourceFile(FileDescriptor sourceFileDescriptor);

}
