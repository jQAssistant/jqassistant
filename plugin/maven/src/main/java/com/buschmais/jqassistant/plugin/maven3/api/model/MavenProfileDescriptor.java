package com.buschmais.jqassistant.plugin.maven3.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Descriptor for a POM profile.
 *
 * @author ronald.kunzmann@buschmais.com
 */
@Description("A profile declared by a Maven POM.")
@Label("Profile")
public interface MavenProfileDescriptor extends MavenDescriptor, MavenDependentDescriptor, BaseProfileDescriptor {

    @Description("The id of the profile.")
    @Property("id")
    String getId();

    void setId(String id);

    /**
     * Returns all declared repositories for this profile.
     *
     * @return A list of all declared repositories
     */
    @Description("The repositories declared by the profile.")
    @Relation("HAS_REPOSITORY")
    List<MavenRepositoryDescriptor> getRepositories();

    /**
     * Get information about conditions to activate the profile.
     *
     * @return The activation information.
     */
    @Description("The conditions for activating the profile (optional).")
    @Relation("HAS_ACTIVATION")
    MavenProfileActivationDescriptor getActivation();

    void setActivation(MavenProfileActivationDescriptor activation);
}
