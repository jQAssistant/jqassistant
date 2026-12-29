package com.buschmais.jqassistant.plugin.java.api.model;

import java.util.List;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.FileDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;

import static com.buschmais.xo.neo4j.api.annotation.Relation.Outgoing;

@Description("A Java manifest file, i.e. 'META-INF/MANIFEST.MF'.")
@Label("Manifest")
public interface ManifestFileDescriptor extends JavaDescriptor, FileDescriptor {

    @Description("The main section of the manifest.")
    @Declares
    @Outgoing
    ManifestSectionDescriptor getMainSection();

    void setMainSection(ManifestSectionDescriptor mainSection);

    @Description("The sections of the manifest.")
    @Declares
    @Outgoing
    List<ManifestSectionDescriptor> getManifestSections();
}
