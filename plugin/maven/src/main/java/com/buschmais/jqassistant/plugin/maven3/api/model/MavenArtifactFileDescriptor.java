package com.buschmais.jqassistant.plugin.maven3.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.ArtifactFileDescriptor;

/**
 * Describes a maven artifact.
 *
 * @author ronald.kunzmann@buschmais.com
 */
@Description("A Maven artifact represented by a file or directory.")
public interface MavenArtifactFileDescriptor extends MavenArtifactDescriptor, ArtifactFileDescriptor {

}
