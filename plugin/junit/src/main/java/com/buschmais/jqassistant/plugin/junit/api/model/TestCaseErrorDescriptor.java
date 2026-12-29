package com.buschmais.jqassistant.plugin.junit.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("An error of a test case, i.e. it terminated unexpectedly, e.g. by an unhandled exception.")
@Label("Error")
public interface TestCaseErrorDescriptor extends JUnitDescriptor, TestCaseDetailDescriptor {
}
