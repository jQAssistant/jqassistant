package com.buschmais.jqassistant.plugin.junit.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.NamedDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;
import com.buschmais.xo.neo4j.api.annotation.Relation;

@Description("An executed test case of a test suite, usually a test method.")
@Label("TestCase")
public interface TestCaseDescriptor extends JUnitDescriptor, NamedDescriptor {

    enum Result {
        SUCCESS, FAILURE, ERROR, SKIPPED
    }

    @Description("The details of the error if the test case terminated unexpectedly.")
    @Relation("HAS_ERROR")
    TestCaseErrorDescriptor getError();

    void setError(TestCaseErrorDescriptor errorDescriptor);

    @Description("The details of the failure if an assertion of the test case failed.")
    @Relation("HAS_FAILURE")
    TestCaseFailureDescriptor getFailure();

    void setFailure(TestCaseFailureDescriptor failureDescriptor);

    @Description("The fully qualified name of the class containing the test case.")
    @Property("className")
    String getClassName();

    void setClassName(String className);

    @Description("The execution time of the test case in seconds.")
    @Property("time")
    Number getTime();

    void setTime(Number time);

    @Description("The result of the test case: SUCCESS, FAILURE, ERROR or SKIPPED.")
    @Property("result")
    Result getResult();

    void setResult(Result result);

}
