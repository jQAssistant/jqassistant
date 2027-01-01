package com.buschmais.jqassistant.core.analysis.impl;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Stream;

import com.buschmais.jqassistant.core.analysis.api.AnalyzerContext;
import com.buschmais.jqassistant.core.analysis.api.baseline.BaselineManager;
import com.buschmais.jqassistant.core.analysis.api.configuration.Analyze;
import com.buschmais.jqassistant.core.report.api.ReportHelper;
import com.buschmais.jqassistant.core.report.api.configuration.Report;
import com.buschmais.jqassistant.core.report.api.model.*;
import com.buschmais.jqassistant.core.rule.api.model.*;
import com.buschmais.jqassistant.core.store.api.Store;

import io.micrometer.core.instrument.MeterRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static com.buschmais.jqassistant.core.report.api.model.Result.Status.FAILURE;
import static com.buschmais.jqassistant.core.report.api.model.Result.Status.SUCCESS;
import static com.buschmais.jqassistant.core.rule.api.model.Severity.BLOCKER;
import static java.util.Collections.emptyList;
import static java.util.Optional.empty;
import static java.util.Optional.of;
import static java.util.stream.Collectors.toSet;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AnalyzerContextImplTest {

    private static final String CONSTRAINT_ID = "constraint";
    public static final String PRIMARY_COLUMN = "primary";
    public static final String SECONDARY_COLUMN = "secondary";
    public static final LocalDate VALID_DATE = LocalDate.parse("2065-06-01");
    public static final LocalDate INVALID_DATE = LocalDate.parse("2025-01-01");
    private static final String REASON = "This is the reason of suppression.";

    private AnalyzerContext analyzerContext;

    @Mock
    private Analyze configuration;

    @Mock
    private Report report;

    @Mock
    private Store store;

    @Mock
    private BaselineManager baselineManager;

    @Mock
    private MeterRegistry meterRegistry;

    @BeforeEach
    void setUp() throws RuleException {
        doReturn(report).when(configuration)
            .report();
        doReturn(Severity.MINOR.name()).when(report)
            .warnOnSeverity();
        doReturn(Severity.MAJOR.name()).when(report)
            .failOnSeverity();
        analyzerContext = new AnalyzerContextImpl(configuration, this.getClass()
            .getClassLoader(), store, baselineManager, meterRegistry);
    }

    @Test
    void createUniqueRowKeys() {
        Concept concept1 = Concept.builder()
            .id("id1")
            .build();
        Concept concept2 = Concept.builder()
            .id("id2")
            .build();

        Row row1_1 = analyzerContext.toRow(concept1, Map.of("c1", analyzerContext.toColumn("v1"), "c2", analyzerContext.toColumn("v2")), of("c1"), SUCCESS);
        Row row1_2 = analyzerContext.toRow(concept1, Map.of("c1", analyzerContext.toColumn("v1"), "c2", analyzerContext.toColumn("v3")), of("c1"), SUCCESS);
        Row row2_1 = analyzerContext.toRow(concept2, Map.of("c1", analyzerContext.toColumn("v1"), "c2", analyzerContext.toColumn("v2")), of("c1"), SUCCESS);

        Set<String> rowKeys = Stream.of(row1_1, row1_2, row2_1)
            .map(Row::getKey)
            .collect(toSet());
        assertThat(rowKeys).hasSize(3);
    }

    @Test
    void rowKeysCoversAllColumnsByDefault() {
        Map<String, Column<?>> columns = Map.of("c1", analyzerContext.toColumn("v1"), "c2", analyzerContext.toColumn("v2"));
        Row rowUsingNoKeyColumns = analyzerContext.toRow(Concept.builder()
            .id("id")
            .report(com.buschmais.jqassistant.core.rule.api.model.Report.builder()
                .keyColumns(null)
                .build())
            .build(), columns, of("c1"), SUCCESS);
        Row rowUsingEmptyKeyColumns = analyzerContext.toRow(Concept.builder()
            .id("id")
            .report(com.buschmais.jqassistant.core.rule.api.model.Report.builder()
                .keyColumns(emptyList())
                .build())
            .build(), columns, of("c1"), SUCCESS);
        Row rowUsingExplicitKeyColumns = analyzerContext.toRow(Concept.builder()
            .id("id")
            .report(com.buschmais.jqassistant.core.rule.api.model.Report.builder()
                .keyColumns(new ArrayList<>(columns.keySet()))
                .build())
            .build(), columns, of("c1"), SUCCESS);

        assertThat(rowUsingNoKeyColumns.getKey()).isEqualTo(rowUsingExplicitKeyColumns.getKey());
        assertThat(rowUsingEmptyKeyColumns.getKey()).isEqualTo(rowUsingExplicitKeyColumns.getKey());
    }

    @Test
    void withoutSuppression() {
        Constraint constraint = getConstraint();
        Row row = analyzerContext.toRow(constraint,
            Map.of(PRIMARY_COLUMN, analyzerContext.toColumn("value1_1"), SECONDARY_COLUMN, analyzerContext.toColumn("value1_2")), of(PRIMARY_COLUMN), FAILURE);

        assertThat(row.isHidden()).isFalse();
    }

    @Test
    void suppressByPrimaryColumn() {
        SuppressDescriptor suppressedValue = createSuppressedValue(empty(), empty(), empty(), CONSTRAINT_ID);
        Constraint constraint = getConstraint();

        Row row = analyzerContext.toRow(constraint,
            Map.of(PRIMARY_COLUMN, analyzerContext.toColumn(suppressedValue), SECONDARY_COLUMN, analyzerContext.toColumn("value")), of(PRIMARY_COLUMN),
            FAILURE);

        assertThat(row.isHidden()).isTrue();
        assertThat(row.getHidden()
            .isPresent()).isTrue();
        assertThat(row.getHidden()
            .get()
            .getBaseline()
            .isPresent()).isFalse();
    }

    @Test
    void suppressByNonPrimaryColumn() {
        SuppressDescriptor suppressedValue = createSuppressedValue(of(SECONDARY_COLUMN), empty(), empty(), CONSTRAINT_ID);
        Constraint constraint = getConstraint();

        Row row = analyzerContext.toRow(constraint,
            Map.of(PRIMARY_COLUMN, analyzerContext.toColumn("value"), SECONDARY_COLUMN, analyzerContext.toColumn(suppressedValue)), of(PRIMARY_COLUMN),
            FAILURE);

        assertThat(row.isHidden()).isTrue();
    }

    @Test
    void nonMatchingSuppressId() {
        SuppressDescriptor suppressedValue = createSuppressedValue(empty(), empty(), empty(), "otherConstraint");
        Constraint constraint = getConstraint();
        Row row = analyzerContext.toRow(constraint,
            Map.of(PRIMARY_COLUMN, analyzerContext.toColumn(suppressedValue), SECONDARY_COLUMN, analyzerContext.toColumn("value")), of(PRIMARY_COLUMN),
            FAILURE);

        assertThat(row.isHidden()).isFalse();
    }

    @Test
    void validSuppressUntilWithReason() {
        SuppressDescriptor suppressedValue = createSuppressedValue(empty(), of(VALID_DATE), of(REASON), CONSTRAINT_ID);
        Constraint constraint = getConstraint();
        Row row = analyzerContext.toRow(constraint,
            Map.of(PRIMARY_COLUMN, analyzerContext.toColumn(suppressedValue), SECONDARY_COLUMN, analyzerContext.toColumn("value")), of(PRIMARY_COLUMN),
            FAILURE);

        assertThat(row.isHidden()).isTrue();
    }

    @Test
    void expiredSuppressUntil() {
        SuppressDescriptor suppressedValue = createSuppressedValue(empty(), of(INVALID_DATE), empty(), CONSTRAINT_ID);
        Constraint constraint = getConstraint();
        Row row = analyzerContext.toRow(constraint,
            Map.of(PRIMARY_COLUMN, analyzerContext.toColumn(suppressedValue), SECONDARY_COLUMN, analyzerContext.toColumn("value")), of(PRIMARY_COLUMN),
            FAILURE);

        assertThat(row.isHidden()).isFalse();
    }

    @Test
    void suppressBySuppression() {
        SuppressDescriptor suppressedValue = createSuppressedValue(empty(), of(VALID_DATE), of(REASON), CONSTRAINT_ID);
        Constraint constraint = getConstraint();
        Row row = analyzerContext.toRow(constraint,
            Map.of(PRIMARY_COLUMN, analyzerContext.toColumn(suppressedValue), SECONDARY_COLUMN, analyzerContext.toColumn("value")), of(PRIMARY_COLUMN),
            FAILURE);

        assertThat(row.isHidden()).isTrue();
        assertThat(row.getHidden()
            .isPresent()).isTrue();
        Hidden hidden = row.getHidden()
            .get();
        assertThat(hidden.getBaseline()
            .isPresent()).isFalse();
        List<Hidden.Suppression> suppressions = hidden.getSuppressions();
        assertThat(suppressions).hasSize(1);
        Hidden.Suppression suppression = suppressions.get(0);
        assertThat(suppression.getUntil()).isEqualTo(LocalDate.parse("2065-06-01"));
        assertThat(suppression.getReason()).isEqualTo("This is the reason of suppression.");
    }

    @Test
    void suppressByBaseline() {
        ExecutableRule<?> rule = getConstraint();
        Map<String, Column<?>> columns = Map.of("c1", Column.builder()
            .label("2")
            .build());
        String key = ReportHelper.getRowKey(rule, columns);
        Row row = Row.builder()
            .key(key)
            .status(FAILURE)
            .columns(columns)
            .build();
        when(baselineManager.isExisting(rule, key, row.getColumns())).thenReturn(true);
        Row suppressedRow = analyzerContext.toRow(rule, row.getColumns(), of("c1"), FAILURE);
        assertThat(suppressedRow.isHidden()).isTrue();
        assertThat(suppressedRow.getHidden()
            .isPresent()).isTrue();
        Hidden hidden = suppressedRow.getHidden()
            .get();
        assertThat(hidden.getBaseline()
            .isPresent()).isTrue();
    }

    @Test
    void suppressedRowMustNotBeAddedToBaseline() {
        SuppressDescriptor suppressedValue = createSuppressedValue(empty(), of(VALID_DATE), of(REASON), CONSTRAINT_ID);

        Row row = analyzerContext.toRow(getConstraint(), Map.of(PRIMARY_COLUMN, analyzerContext.toColumn(suppressedValue)), of(PRIMARY_COLUMN), FAILURE);

        assertThat(row.isHidden()).isTrue();
        // BaselineManager#isExisting adds rows to the baseline
        verify(baselineManager, never()).isExisting(any(), any(), any());
    }

    @Test
    void rowWithExpiredSuppressionMustBeEvaluatedAgainstBaseline() {
        SuppressDescriptor suppressedValue = createSuppressedValue(empty(), of(INVALID_DATE), empty(), CONSTRAINT_ID);
        Constraint constraint = getConstraint();
        Map<String, Column<?>> columns = Map.of(PRIMARY_COLUMN, analyzerContext.toColumn(suppressedValue));
        doReturn(true).when(baselineManager)
            .isExisting(constraint, ReportHelper.getRowKey(constraint, columns), columns);

        Row row = analyzerContext.toRow(constraint, columns, of(PRIMARY_COLUMN), FAILURE);

        assertThat(row.getHidden()).hasValueSatisfying(hidden -> {
            assertThat(hidden.getSuppressions()).isEmpty();
            assertThat(hidden.getBaseline()).isPresent();
        });
    }

    @Test
    void getStatus() {
        assertThat(analyzerContext.getStatus(VerificationResult.builder()
            .success(true)
            .build(), BLOCKER)).isEqualTo(SUCCESS);
        assertThat(analyzerContext.getStatus(VerificationResult.builder()
            .success(false)
            .build(), Severity.INFO)).isEqualTo(SUCCESS);
        assertThat(analyzerContext.getStatus(VerificationResult.builder()
            .success(false)
            .build(), Severity.MINOR)).isEqualTo(Result.Status.WARNING);
        assertThat(analyzerContext.getStatus(VerificationResult.builder()
            .success(false)
            .build(), Severity.MAJOR)).isEqualTo(Result.Status.FAILURE);
    }

    private Constraint getConstraint() {
        com.buschmais.jqassistant.core.rule.api.model.Report report = com.buschmais.jqassistant.core.rule.api.model.Report.builder()
            .primaryColumn(PRIMARY_COLUMN)
            .build();
        return Constraint.builder()
            .id(CONSTRAINT_ID)
            .report(report)
            .build();
    }

    private static SuppressDescriptor createSuppressedValue(Optional<String> column, Optional<LocalDate> until, Optional<String> reason, String... ruleIds) {
        List<SuppressionDescriptor> suppressions = new ArrayList<>();
        for (String ruleId : ruleIds) {
            SuppressionDescriptor suppressionDescriptor = mock(SuppressionDescriptor.class);
            doReturn(ruleId).when(suppressionDescriptor)
                .getRuleId();
            column.ifPresent(value -> doReturn(value).when(suppressionDescriptor)
                .getColumn());
            until.ifPresent(value -> doReturn(value).when(suppressionDescriptor)
                .getUntil());
            reason.ifPresent(value -> doReturn(value).when(suppressionDescriptor)
                .getReason());
            suppressions.add(suppressionDescriptor);
        }
        SuppressDescriptor suppressDescriptor = mock(SuppressDescriptor.class);
        doReturn(suppressions).when(suppressDescriptor).getSuppressions();
        return suppressDescriptor;
    }
}
