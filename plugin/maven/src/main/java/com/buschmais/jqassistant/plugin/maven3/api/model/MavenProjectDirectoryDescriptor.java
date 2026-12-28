package com.buschmais.jqassistant.plugin.maven3.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.ArtifactDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.DirectoryDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.FileDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Describes a maven project as it has been executed during a maven build.
 */
@Description("A Maven project that is part of the build, represented by its base directory.")
public interface MavenProjectDirectoryDescriptor extends MavenProjectDescriptor, DirectoryDescriptor {

    /**
     * Return the artifacts created by this project.
     *
     * @return The artifacts.
     */
    @Description("The main and test artifacts created by the project.")
    @Relation("CREATES")
    List<ArtifactDescriptor> getCreatesArtifacts();

    /**
     * Return the parent of this project.
     *
     * @return The parent.
     */
    @Description("The parent project (optional).")
    @Relation("HAS_PARENT")
    MavenProjectDescriptor getParent();

    void setParent(MavenProjectDescriptor parentDescriptor);

    /**
     * Return the modules of this project.
     *
     * @return The modules.
     */
    @Description("The projects representing the modules of this project.")
    @Relation("HAS_MODULE")
    List<MavenProjectDescriptor> getModules();

    /**
     * Return the pom.xml file that defines this project.
     *
     * @return The pom.xml file.
     */
    @Description("The POM file that defines the project.")
    @Relation("HAS_MODEL")
    FileDescriptor getModel();

    void setModel(FileDescriptor model);

    /**
     * Return the effective (i.e. interpolated) model.
     *
     * @return The effective model.
     */
    @Description("The effective POM of the project, i.e. including inherited values and resolved properties.")
    @Relation("HAS_EFFECTIVE_MODEL")
    MavenPomDescriptor getEffectiveModel();

    void setEffectiveModel(MavenPomDescriptor effectiveModel);

    /**
     * Return the source directories.
     *
     * @return The source directories.
     */
    @Description("The directories containing the main sources of the project.")
    @Relation("HAS_SOURCE_DIRECTORY")
    List<DirectoryDescriptor> getSourceDirectories();

    /**
     * Return the test source directories.
     *
     * @return The test source directories.
     */
    @Description("The directories containing the test sources of the project.")
    @Relation("HAS_TEST_SOURCE_DIRECTORY")
    List<DirectoryDescriptor> getTestSourceDirectories();
}
