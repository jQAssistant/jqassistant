package com.buschmais.jqassistant.plugin.maven3.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("An exclusion of transitive dependencies from a Maven dependency.")
@Label("Exclusion")
public interface MavenExcludesDescriptor extends MavenDescriptor {

    @Description("The group id (pattern) of the excluded dependencies.")
    String getGroupId();

    void setGroupId(String groupId);

    @Description("The artifact id (pattern) of the excluded dependencies.")
    String getArtifactId();

    void setArtifactId(String artifactId);
}
