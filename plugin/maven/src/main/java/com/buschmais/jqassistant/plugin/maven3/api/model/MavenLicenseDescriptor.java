package com.buschmais.jqassistant.plugin.maven3.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;

import org.apache.maven.model.License;

/**
 * Descriptor for a license entry defined in a pom.xml.
 * 
 * @see License
 * @author ronald.kunzmann@buschmais.com
 *
 */
@Description("A license of a Maven project.")
@Label("License")
public interface MavenLicenseDescriptor extends MavenDescriptor {

    /**
     * Get the full legal name of the license.
     * 
     * @return The name.
     */
    @Description("The full legal name of the license.")
    @Property("name")
    String getName();

    /**
     * Set the name of the license.
     * 
     * @param name
     *            The name.
     */
    void setName(String name);

    /**
     * Get the official url for the license text.
     * 
     * @return The url.
     */
    @Description("The URL of the license text.")
    @Property("url")
    String getUrl();

    /**
     * Set the url of the license.
     * 
     * @param url
     *            The url.
     */
    void setUrl(String url);

    /**
     * Get addendum information pertaining to this license.
     * 
     * @return The comments.
     */
    @Description("Additional information about the license.")
    @Property("comments")
    String getComments();

    /**
     * Set license comments.
     * 
     * @param comments
     *            The comments.
     */
    void setComments(String comments);

    /**
     * Get the primary method by which this project may be distributed.
     * <dl>
     * <dt>repo</dt>
     * <dd>may be downloaded from the Maven repository</dd>
     * <dt>manual</dt>
     * <dd>user must manually download and install the dependency.</dd>
     * </dl>
     * 
     * @return The distribution information.
     */
    @Description("The primary method for distributing the project, i.e. 'repo' (download from a repository) or 'manual' (manual installation).")
    @Property("distribution")
    String getDistribution();

    /**
     * Set distribution information.
     * 
     * @param distribution
     *            The distribution information.
     */
    void setDistribution(String distribution);
}
