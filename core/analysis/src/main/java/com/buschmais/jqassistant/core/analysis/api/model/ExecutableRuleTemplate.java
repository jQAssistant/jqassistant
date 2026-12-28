package com.buschmais.jqassistant.core.analysis.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.report.api.model.Result;
import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("Template for rules that can be executed and have a result, i.e. concepts and constraints.")
public interface ExecutableRuleTemplate {

    @Description("The result status of the last execution of the rule: SUCCESS, WARNING, FAILURE or SKIPPED.")
    Result.Status getStatus();

    void setStatus(Result.Status status);

    @Description("The concepts that are required by this rule and therefore executed before it.")
    @Relation("REQUIRES_CONCEPT")
    List<ConceptDescriptor> getRequiresConcepts();

}
