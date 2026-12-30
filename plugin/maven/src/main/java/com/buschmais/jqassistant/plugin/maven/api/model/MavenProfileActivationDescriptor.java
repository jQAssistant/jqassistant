package com.buschmais.jqassistant.plugin.maven.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.PropertyDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;
import com.buschmais.xo.neo4j.api.annotation.Relation;

import org.apache.maven.model.Activation;

/**
 * Descriptor containing conditions within the build runtime environment which
 * will trigger the automatic inclusion of the build profile.
 *
 * @author ronald.kunzmann@buschmais.com
 * @see Activation
 */
@Description("The conditions for activating a Maven profile.")
@Label("ProfileActivation")
public interface MavenProfileActivationDescriptor extends MavenDescriptor {

    /**
     * Get if set to true, this profile will be active unless another profile in
     * this pom is activated using the command line -P option or by one of that
     * profile's activators.
     *
     * @return boolean
     */
    @Description("Indicates that the profile is active if no other profile of the same POM is activated.")
    @Property("activeByDefault")
    boolean isActiveByDefault();

    void setActiveByDefault(boolean activeByDefault);

    /**
     * Get specifies that this profile will be activated when a matching JDK is
     * detected. For example, <code>1.4</code> only activates on JDKs versioned
     * 1.4, while <code>!1.4</code> matches any JDK that is not version 1.4.
     *
     * @return String
     */
    @Description("The JDK version (or range) that activates the profile, e.g. '17' or '!1.8'.")
    @Property("jdk")
    String getJdk();

    void setJdk(String jdk);

    /**
     * Get specifies that this profile will be activated based on existence of a
     * file.
     *
     * @return MavenActivationFileDescriptor
     */
    @Description("The file condition that activates the profile (optional).")
    @Relation("ACTIVATED_BY_FILE")
    MavenActivationFileDescriptor getActivationFile();

    void setActivationFile(MavenActivationFileDescriptor activationFile);

    /**
     * Get specifies that this profile will be activated when matching operating
     * system attributes are detected.
     *
     * @return MavenActivationOSDescriptor
     */
    @Description("The operating system condition that activates the profile (optional).")
    @Relation("ACTIVATED_BY_OS")
    MavenActivationOSDescriptor getActivationOS();

    void setActivationOS(MavenActivationOSDescriptor activationOS);

    /**
     * Get specifies that this profile will be activated when this system
     * property is specified.
     *
     * @return PropertyDescriptor
     */
    @Description("The system property that activates the profile (optional).")
    @Relation("HAS_PROPERTY")
    PropertyDescriptor getProperty();

    void setProperty(PropertyDescriptor propertyDescriptor);

    /**
     * Get the condition expression for profile activation (Maven 4.1.0).
     *
     * @return the condition expression, or null if not set.
     */
    @Description("The condition expression that activates the profile (POM model version 4.1.0, optional).")
    @Property("condition")
    String getCondition();

    /**
     * Set the condition expression for profile activation (Maven 4.1.0).
     *
     * @param condition
     *            the condition expression.
     */
    void setCondition(String condition);
}
