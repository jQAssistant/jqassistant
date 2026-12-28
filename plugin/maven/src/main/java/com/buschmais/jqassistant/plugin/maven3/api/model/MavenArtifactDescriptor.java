package com.buschmais.jqassistant.plugin.maven3.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.ArtifactDescriptor;

/**
 * Describes a maven artifact.
 *
 * @author ronald.kunzmann@buschmais.com
 */
@Description("A Maven artifact, identified by its coordinates.")
public interface MavenArtifactDescriptor extends MavenDescriptor, ArtifactDescriptor {

}
