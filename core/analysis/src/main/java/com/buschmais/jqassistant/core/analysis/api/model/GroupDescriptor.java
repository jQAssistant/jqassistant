package com.buschmais.jqassistant.core.analysis.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Describes an executed group.
 */
@Description("A group that has been referenced or executed by an analysis. Groups include concepts, constraints and other groups.")
@Label("Group")
public interface GroupDescriptor extends RuleDescriptor, RuleGroupTemplate {

    @Description("The group which is overridden (i.e. replaced) by this group.")
    @Relation("OVERRIDES_GROUP")
    GroupDescriptor getOverridesGroup();

    void setOverridesGroup(GroupDescriptor groupDescriptor);
}
