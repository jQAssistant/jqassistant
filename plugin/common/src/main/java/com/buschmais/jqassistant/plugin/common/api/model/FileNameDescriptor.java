package com.buschmais.jqassistant.plugin.common.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.report.Generic;
import com.buschmais.xo.neo4j.api.annotation.Indexed;
import com.buschmais.xo.neo4j.api.annotation.Property;

import static com.buschmais.jqassistant.plugin.common.api.report.Generic.GenericLanguageElement.File;

@Description("An element that has a file name.")
@Generic(File)
public interface FileNameDescriptor {

    @Description("The name of the file, for contained files relative to the scanned container, e.g. '/com/example/Foo.class' within a JAR file.")
    @Indexed
    @Property("fileName")
    String getFileName();

    void setFileName(String fileName);

}
