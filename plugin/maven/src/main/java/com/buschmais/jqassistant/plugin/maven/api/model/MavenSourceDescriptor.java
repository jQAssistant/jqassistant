package com.buschmais.jqassistant.plugin.maven.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;

/**
 * Descriptor for a source definition in a Maven 4.1.0 build.
 */
@Description("A source definition of a Maven build (POM model version 4.1.0), only available if scanned using Maven 4.")
@Label("Source")
public interface MavenSourceDescriptor extends MavenDescriptor {

    @Description("The context in which the source files are used, typically 'main' or 'test'.")
    @Property("scope")
    String getScope();

    void setScope(String scope);

    @Description("The language of the source files, typically 'java' or 'resources'.")
    @Property("lang")
    String getLang();

    void setLang(String lang);

    @Description("The name of the Java module which is built from the sources (optional).")
    @Property("module")
    String getModule();

    void setModule(String module);

    @Description("The directory containing the source files (optional).")
    @Property("directory")
    String getDirectory();

    void setDirectory(String directory);

    @Description("The version of the platform where the code is executed, e.g. the value of the compiler option '--release' for Java (optional).")
    @Property("targetVersion")
    String getTargetVersion();

    void setTargetVersion(String targetVersion);

    @Description("The explicit target path which overrides the default output directory (optional).")
    @Property("targetPath")
    String getTargetPath();

    void setTargetPath(String targetPath);

    @Description("Indicates if tokens in the files are replaced by parameterized values.")
    @Property("stringFiltering")
    Boolean isStringFiltering();

    void setStringFiltering(Boolean stringFiltering);

    @Description("Indicates if the source definition is included in the build.")
    @Property("enabled")
    Boolean isEnabled();

    void setEnabled(Boolean enabled);
}
