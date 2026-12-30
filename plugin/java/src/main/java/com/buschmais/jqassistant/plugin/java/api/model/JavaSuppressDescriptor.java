package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.report.api.model.SuppressDescriptor;
import com.buschmais.jqassistant.core.shared.annotation.Description;

@Description("A Java element annotated with '@jQASuppress', i.e. it is hidden from the results of the specified rules.")
public interface JavaSuppressDescriptor extends JavaDescriptor, SuppressDescriptor {
}
