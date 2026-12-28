package com.buschmais.jqassistant.plugin.maven3.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Property;

@Description("Template for elements having Maven coordinates, i.e. projects and POMs.")
public interface MavenCoordinatesDescriptor {

    @Description("The group id, for POMs only present if specified by the POM itself.")
    @Property("groupId")
    String getGroupId();

    void setGroupId(String groupId);

    @Description("The artifact id.")
    @Property("artifactId")
    String getArtifactId();

    void setArtifactId(String artifactId);

    @Description("The version, for POMs only present if specified by the POM itself.")
    @Property("version")
    String getVersion();

    void setVersion(String version);

    @Description("The packaging type, e.g. 'jar', 'war' or 'pom'.")
    @Property("packaging")
    String getPackaging();

    void setPackaging(String packaging);

    @Description("The classifier (optional).")
    @Property("classifier")
    String getClassifier();

    void setClassifier(String classifier);
}
