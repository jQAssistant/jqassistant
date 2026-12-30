package com.buschmais.jqassistant.plugin.java.test.set.scanner.technicaldebt;

import java.lang.annotation.Repeatable;

import com.buschmais.jqassistant.plugin.java.annotation.TechnicalDebt;

import static com.buschmais.jqassistant.plugin.java.annotation.TechnicalDebt.Priority.HIGH;
import static com.buschmais.jqassistant.plugin.java.annotation.TechnicalDebt.Priority.LOW;

/**
 * Declares all attributes, partly with default values overriding those of the meta annotation.
 */
@TechnicalDebt(value = "meta description", priority = HIGH, issue = "1")
@Repeatable(CustomTechnicalDebt.Container.class)
public @interface CustomTechnicalDebt {

    String value() default "default description";

    TechnicalDebt.Priority priority() default LOW;

    String issue() default "";

    @interface Container {
        CustomTechnicalDebt[] value();
    }
}
