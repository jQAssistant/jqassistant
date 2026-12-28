package com.buschmais.jqassistant.plugin.common.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.FullQualifiedNameDescriptor;
import com.buschmais.jqassistant.plugin.common.api.report.Generic;
import com.buschmais.xo.api.annotation.ResultOf;
import com.buschmais.xo.api.annotation.ResultOf.Parameter;
import com.buschmais.xo.neo4j.api.annotation.Cypher;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;
import com.buschmais.xo.neo4j.api.annotation.Relation.Incoming;
import com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

import static com.buschmais.jqassistant.plugin.common.api.report.Generic.GenericLanguageElement.Artifact;

/**
 * Describes an artifact.
 *
 * @author ronald.kunzmann@buschmais.com
 *
 */
@Description("An artifact that is identified by its coordinates (group, name, type, classifier and version), e.g. a library.")
@Label(value = "Artifact", usingIndexedPropertyOf = FullQualifiedNameDescriptor.class)
@Generic(Artifact)
public interface ArtifactDescriptor extends NamedDescriptor, FullQualifiedNameDescriptor {

    /**
     * @return the group
     */
    @Description("The group of the artifact, e.g. the group id of a Maven artifact.")
    @Property("group")
    String getGroup();

    /**
     * @param group
     *     the group to set
     */
    void setGroup(String group);

    /**
     * @return the name
     */
    @Description("The name of the artifact, e.g. the artifact id of a Maven artifact.")
    @Override
    @Property("name")
    String getName();

    /**
     * @param name
     *     the name to set
     */
    @Override
    void setName(String name);

    /**
     * @return the version
     */
    @Description("The version of the artifact.")
    @Property("version")
    String getVersion();

    /**
     * @param version
     *     the version to set
     */
    void setVersion(String version);

    @Description("The classifier of the artifact (optional), e.g. 'sources'.")
    @Property("classifier")
    String getClassifier();

    void setClassifier(String classifier);

    @Description("The type of the artifact, e.g. 'jar'.")
    @Property("type")
    String getType();

    void setType(String type);

    @Description("The outgoing dependencies, i.e. to artifacts this artifact depends on.")
    @Outgoing
    List<DependsOnDescriptor> getDependencies();

    @Description("The incoming dependencies, i.e. from artifacts depending on this artifact.")
    @Incoming
    List<DependsOnDescriptor> getDependents();

    /**
     * Create a dependency to another {@link ArtifactDescriptor}.
     *
     * @param dependency
     *     The {@link ArtifactDescriptor} representing the dependency.
     * @param scope
     *     The scope.
     * @param optional
     *     <code>true</code> if the dependency is optional.
     */
    @ResultOf
    @Cypher("MATCH (artifact:Artifact),(dependency:Artifact) WHERE id(artifact)=$this and id(dependency)=$dependency MERGE (artifact)-[dependsOn:DEPENDS_ON{scope:$scope,optional:$optional}]->(dependency) RETURN dependsOn")
    void addDependency(@Parameter("dependency") ArtifactDescriptor dependency, @Parameter("scope") String scope, @Parameter("optional") boolean optional);
}
