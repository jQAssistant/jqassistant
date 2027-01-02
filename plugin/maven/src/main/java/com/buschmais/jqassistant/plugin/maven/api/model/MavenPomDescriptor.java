package com.buschmais.jqassistant.plugin.maven.api.model;

import java.util.List;
import java.util.Set;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.ArtifactDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.NamedDescriptor;
import com.buschmais.jqassistant.plugin.maven.api.report.Maven;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;
import com.buschmais.xo.neo4j.api.annotation.Relation;

import org.apache.maven.model.Model;

import static com.buschmais.jqassistant.plugin.maven.api.report.Maven.MavenLanguageElement.Pom;

/**
 * Descriptor for a POM.
 *
 * @see Model
 * @author ronald.kunzmann@buschmais.com
 */
@Description("A Maven POM (project object model).")
@Maven(Pom)
@Label(value = "Pom")
public interface MavenPomDescriptor extends MavenDescriptor, BaseProfileDescriptor, MavenCoordinatesDescriptor, MavenDependentDescriptor, NamedDescriptor {

    /**
     * Get the artifacts which are described by this POM.
     *
     * @return The described artifacts.
     */
    @Description("The artifacts described by the POM.")
    @Relation("DESCRIBES")
    Set<ArtifactDescriptor> getDescribes();

    /**
     * Get the parent POM.
     *
     * @return The parent POM.
     */
    @Description("The artifact representing the parent POM (optional).")
    @Relation("HAS_PARENT")
    ArtifactDescriptor getParent();

    /**
     * Set the parent POM.
     *
     * @param parent
     *            The parent POM.
     */
    void setParent(ArtifactDescriptor parent);

    /**
     * Get referenced licenses.
     *
     * @return The licenses.
     */
    @Description("The licenses of the project.")
    @Relation("USES_LICENSE")
    List<MavenLicenseDescriptor> getLicenses();

    /**
     * Get referenced developers.
     *
     * @return The developers.
     */
    @Description("The developers of the project.")
    @Relation("HAS_DEVELOPER")
    List<MavenDeveloperDescriptor> getDevelopers();

    /**
     * Returns all mentioned contributors.
     *
     * @return A list of all mentioned contributors.
     */
    @Description("The contributors of the project.")
    @Relation("HAS_CONTRIBUTOR")
    List<MavenContributorDescriptor> getContributors();

    /**
     * Returns all declared repositories for this POM.
     *
     * @return A list of all declared repositories
     */
    @Description("The repositories declared by the POM.")
    @Relation("HAS_REPOSITORY")
    List<MavenRepositoryDescriptor> getRepositories();

    /**
     * Get profile information.
     *
     * @return The profiles.
     */
    @Description("The profiles declared by the POM.")
    @Relation("HAS_PROFILE")
    List<MavenProfileDescriptor> getProfiles();

    /**
     * Gets the organization behind the project.
     *
     * @return The organization behind the project.
     */
    @Description("The organization behind the project (optional).")
    @Relation("HAS_ORGANIZATION")
    MavenOrganizationDescriptor getOrganization();

    /**
     * Sets the organization behind the project.
     *
     * @param organization
     *            The organisation behind the project.
     */
    void setOrganization(MavenOrganizationDescriptor organization);

    @Description("The information about the source control system of the project (optional).")
    @Relation("HAS_SCM")
    MavenScmDescriptor getScm();

    /**
     *
     * @param scmDescriptor
     */
    void setScm(MavenScmDescriptor scmDescriptor);

    /**
     * Returns the URL of the project home.
     *
     * @return the URL of the project home or `null` if this information is present.
     */
    @Description("The URL of the home page of the project.")
    @Property("url")
    String getUrl();

    /**
     * Sets the URL of the project home.
     *
     * @param url
     *            the URL of the project home.
     */
    void setUrl(String url);

    /**
     * Returns the description of the POM.
     *
     * @return the URL of the project home or `null` if this information is present.
     */
    @Description("The description of the project.")
    @Property("description")
    String getDescription();

    /**
     * Sets the description of the POM.
     *
     * @param description
     *            the description of the POM.
     */
    void setDescription(String description);

    /**
     * Returns whether this POM is a root project (Maven 4.1.0).
     *
     * @return true if this is a root project, null if not set.
     */
    @Description("Indicates if the project is the root project of the source tree, only available if scanned using Maven 4.")
    @Property("root")
    Boolean isRoot();

    /**
     * Sets whether this POM is a root project (Maven 4.1.0).
     *
     * @param root
     *            true if this is a root project.
     */
    void setRoot(Boolean root);
}
