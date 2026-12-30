package com.buschmais.jqassistant.plugin.java.test.set.scanner.technicaldebt;

import com.buschmais.jqassistant.plugin.java.annotation.TechnicalDebt;

import static com.buschmais.jqassistant.plugin.java.annotation.TechnicalDebt.Priority.HIGH;

/**
 * Declares only some attributes without default values.
 */
@TechnicalDebt(value = "partial description", priority = HIGH, issue = "3")
public @interface PartialTechnicalDebt {

    String issue();
}
