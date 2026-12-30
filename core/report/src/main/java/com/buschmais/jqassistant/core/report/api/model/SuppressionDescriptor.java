package com.buschmais.jqassistant.core.report.api.model;

import java.time.LocalDate;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.jQAssistantDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Describes a suppression.
 */
@Description("A suppression that hides rows containing the suppressed element from the result of a specific rule.")
@Label("jQASuppression")
public interface SuppressionDescriptor extends jQAssistantDescriptor {

    @Description("The id of the rule the suppression applies to.")
    String getRuleId();

    void setRuleId(String ruleId);

    @Description("The name of the result column which must contain the suppressed element (optional). The suppression always applies to the primary column.")
    String getColumn();

    void setColumn(String column);

    @Description("The date on which the suppression expires (optional), it is only effective before this date.")
    LocalDate getUntil();

    void setUntil(LocalDate until);

    @Description("The human-readable reason for the suppression (optional).")
    String getReason();

    void setReason(String reason);

}
