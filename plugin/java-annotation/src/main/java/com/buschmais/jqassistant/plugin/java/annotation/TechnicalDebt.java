package com.buschmais.jqassistant.plugin.java.annotation;

import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;

import lombok.RequiredArgsConstructor;

import static java.lang.annotation.RetentionPolicy.CLASS;

/**
 * Indicates technical debt related to the annotated element.
 * <p>
 * May be used as meta annotation, i.e. elements annotated by an annotation which is itself annotated by {@link TechnicalDebt} are reported as technical debt.
 * That annotation may declare the attributes <code>value</code>, <code>priority</code> and <code>issue</code> to override the values specified by the meta
 * annotation.
 */
@Retention(CLASS)
@Repeatable(TechnicalDebt.Repeatable.class)
public @interface TechnicalDebt {

    /**
     * Description of the technical debt.
     */
    String value();

    Priority priority() default Priority.MEDIUM;

    /**
     * id of a linked issue (optional).
     */
    String issue() default "";

    /**
     * Classes which are related to this technical debt.
     */
    Class<?>[] seeAlso() default {};

    @RequiredArgsConstructor
    enum Priority {
        HIGH(0),
        MEDIUM(1),
        LOW(2);

        /**
         * Used for sorting in report
         */
        private final int value;
    }

    @Retention(CLASS)
    @interface Repeatable {
        TechnicalDebt[] value();
    }
}
