package com.buschmais.jqassistant.core.analysis.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("Template for elements that include rules, i.e. groups and analyze tasks.")
public interface RuleGroupTemplate {

    @Description("The included concepts.")
    @Relation("INCLUDES_CONCEPT")
    List<ConceptDescriptor> getIncludesConcepts();

    @Description("The included constraints.")
    @Relation("INCLUDES_CONSTRAINT")
    List<ConstraintDescriptor> getIncludesConstraints();

    @Description("The included groups.")
    @Relation("INCLUDES_GROUP")
    List<GroupDescriptor> getIncludesGroups();

}
