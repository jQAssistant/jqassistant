package com.buschmais.jqassistant.core.analysis.api.model;

import java.time.ZonedDateTime;

import com.buschmais.jqassistant.core.rule.api.model.Severity;
import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.jQAssistantDescriptor;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("A rule that has been referenced or executed by an analysis, i.e. a concept, constraint or group.")
@Label("Rule")
@Abstract
public interface RuleDescriptor extends jQAssistantDescriptor {

    @Description("The unique id of the rule, e.g. 'java:TestMethod'.")
    String getId();

    void setId(String id);

    @Description("The severity declared by the rule itself.")
    Severity getSeverity();

    void setSeverity(Severity severity);

    @Description("The severity used for execution, may differ from the declared severity if it is overridden, e.g. by an including group.")
    Severity getEffectiveSeverity();

    void setEffectiveSeverity(Severity severity);

    @Description("The date and time of the last execution of the rule.")
    ZonedDateTime getTimestamp();

    void setTimestamp(ZonedDateTime timestamp);
}
