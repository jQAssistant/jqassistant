package com.buschmais.jqassistant.core.analysis.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.TaskDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("An execution of the analyze task, references the rules (groups, concepts, constraints) that have been selected for execution.")
@Label("Analyze")
public interface AnalyzeTaskDescriptor extends TaskDescriptor, RuleGroupTemplate {
}
