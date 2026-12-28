package com.buschmais.jqassistant.plugin.common.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Represents an artifact file providing/requiring files
 */
@Description("An artifact represented by a file or directory, e.g. a JAR file or a directory containing compiled classes.")
public interface ArtifactFileDescriptor extends ArtifactDescriptor, DirectoryDescriptor {

    /**
     * Return the provided descriptors.
     *
     * @return The provided descriptors.
     */
    @Description("The files provided by the artifact, i.e. which are contained in it.")
    @Relation("PROVIDES")
    List<FileDescriptor> getProvides();

    /**
     * Return the required descriptors.
     *
     * @return The required descriptors.
     */
    @Description("The files required by the artifact, i.e. which are referenced but not contained in it.")
    @Relation("REQUIRES")
    List<FileDescriptor> getRequires();

}
