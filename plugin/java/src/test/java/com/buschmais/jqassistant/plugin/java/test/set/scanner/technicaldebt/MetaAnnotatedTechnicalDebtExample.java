package com.buschmais.jqassistant.plugin.java.test.set.scanner.technicaldebt;

import static com.buschmais.jqassistant.plugin.java.annotation.TechnicalDebt.Priority.HIGH;

@MarkerTechnicalDebt
public class MetaAnnotatedTechnicalDebtExample {

    @PartialTechnicalDebt(issue = "42")
    private String partial;

    @CustomTechnicalDebt
    private String defaults;

    @CustomTechnicalDebt(value = "repeated description 1", issue = "43")
    @CustomTechnicalDebt(value = "repeated description 2", issue = "44")
    private String repeated;

    @CustomTechnicalDebt(value = "custom description", priority = HIGH, issue = "45")
    public void doSomething() {
    }
}
