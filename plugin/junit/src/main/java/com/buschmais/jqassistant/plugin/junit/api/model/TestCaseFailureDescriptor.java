package com.buschmais.jqassistant.plugin.junit.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("A failure of a test case, i.e. an assertion failed.")
@Label("Failure")
public interface TestCaseFailureDescriptor extends JUnitDescriptor, TestCaseDetailDescriptor {
}
