package com.buschmais.jqassistant.core.analysis.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Relation;

/**
 * Describes an executed concept.
 */
@Description("A constraint that has been referenced or executed by an analysis. Constraints detect violations of defined rules.")
@Label("Constraint")
public interface ConstraintDescriptor extends RuleDescriptor, ExecutableRuleTemplate {

    @Description("The constraint which is overridden (i.e. replaced) by this constraint.")
    @Relation("OVERRIDES_CONSTRAINT")
    ConstraintDescriptor getOverridesConstraint();

    void setOverridesConstraint(ConstraintDescriptor constraintDescriptor);

}
