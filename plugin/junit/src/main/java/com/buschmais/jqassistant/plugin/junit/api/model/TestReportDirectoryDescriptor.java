package com.buschmais.jqassistant.plugin.junit.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.DirectoryDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;

@Description("A directory containing JUnit test reports.")
@Label("TestReport")
public interface TestReportDirectoryDescriptor extends JUnitDescriptor, DirectoryDescriptor {
}
