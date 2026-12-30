package com.buschmais.jqassistant.plugin.java.test.set.scanner.technicaldebt;

import com.buschmais.jqassistant.plugin.java.annotation.TechnicalDebt;

/**
 * Declares no attributes, i.e. all values are provided by the meta annotation.
 */
@TechnicalDebt(value = "marker description", issue = "2")
public @interface MarkerTechnicalDebt {
}
