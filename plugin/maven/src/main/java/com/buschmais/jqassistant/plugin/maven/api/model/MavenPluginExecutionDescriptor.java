package com.buschmais.jqassistant.plugin.maven.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;
import com.buschmais.xo.neo4j.api.annotation.Relation;

import org.apache.maven.model.PluginExecution;

/**
 * Descriptor for plugin executions.
 *
 * @see PluginExecution
 * @author ronald.kunzmann@buschmais.com
 */
@Description("An execution of a Maven plugin, i.e. a set of goals with a common configuration.")
@Label("PluginExecution")
public interface MavenPluginExecutionDescriptor extends MavenDescriptor, ConfigurableDescriptor {

    /**
     * Get the identifier of this execution for labelling the goals during the
     * build, and for matching executions to merge during inheritance and
     * profile injection.
     *
     * @return The id.
     */
    @Description("The id of the execution.")
    @Property("id")
    String getId();

    /**
     * Sets the id.
     *
     * @param id
     *            The id.
     */
    void setId(String id);

    /**
     * Get whether any configuration should be propagated to child POMs.
     *
     * @return true, if configuration should be propagated to child POMs.
     */
    @Description("Indicates if the execution is propagated to child POMs.")
    @Property("inherited")
    boolean isInherited();

    /**
     *
     * Set whether any configuration should be propagated to child POMs.
     *
     * @param inherited
     *            true, if configuration should be propagated to child POMs.
     */
    void setInherited(boolean inherited);

    /**
     * Get the build lifecycle phase to bind the goals in this execution to. If
     * omitted, the goals will be bound to the default phase specified in their
     * metadata.
     *
     * @return The phase.
     */
    @Description("The lifecycle phase the goals are bound to. If not present the default phases of the goals are used.")
    @Property("phase")
    String getPhase();

    /**
     * Sets the phase.
     *
     * @param phase
     *            The phase.
     */
    void setPhase(String phase);

    /**
     * Get the execution priority (Maven 4.1.0).
     *
     * @return the priority, or null if not set.
     */
    @Description("The priority of the execution compared to other executions bound to the same phase, only available if scanned using Maven 4.")
    @Property("priority")
    Integer getPriority();

    /**
     * Set the execution priority (Maven 4.1.0).
     *
     * @param priority
     *            the priority.
     */
    void setPriority(Integer priority);

    /**
     * Returns execution goals.
     *
     * @return The goals.
     */
    @Description("The goals to execute.")
    @Relation("HAS_GOAL")
    List<MavenExecutionGoalDescriptor> getGoals();

}
