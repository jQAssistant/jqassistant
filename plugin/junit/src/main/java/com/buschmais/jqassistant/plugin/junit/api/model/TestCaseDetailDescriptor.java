package com.buschmais.jqassistant.plugin.junit.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;

@Description("Template for details of an unsuccessful test case, i.e. a failure or error.")
public interface TestCaseDetailDescriptor {

    @Description("The type of the failure or error, e.g. 'java.lang.AssertionError'.")
    String getType();

    void setType(String type);

    @Description("The detail information, e.g. the stack trace.")
    String getDetails();

    void setDetails(String details);

}
