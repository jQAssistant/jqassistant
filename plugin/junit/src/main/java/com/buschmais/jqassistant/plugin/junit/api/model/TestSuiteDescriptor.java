package com.buschmais.jqassistant.plugin.junit.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.NamedDescriptor;
import com.buschmais.jqassistant.plugin.xml.api.model.XmlFileDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("A JUnit test suite represented by a test report file, usually for a test class.")
@Label("TestSuite")
public interface TestSuiteDescriptor extends JUnitDescriptor, NamedDescriptor, XmlFileDescriptor {

    @Description("The number of tests in the test suite.")
    @Property("tests")
    int getTests();

    void setTests(int tests);

    @Description("The number of failed tests.")
    @Property("failures")
    int getFailures();

    void setFailures(int failures);

    @Description("The number of tests that terminated with an error.")
    @Property("errors")
    int getErrors();

    void setErrors(int errors);

    @Description("The number of skipped tests.")
    @Property("skipped")
    int getSkipped();

    void setSkipped(int skipped);

    @Description("The execution time of the test suite in seconds.")
    @Property("time")
    Number getTime();

    void setTime(Number time);

    @Description("The test cases of the test suite.")
    @Relation("CONTAINS")
    List<TestCaseDescriptor> getTestCases();
}
