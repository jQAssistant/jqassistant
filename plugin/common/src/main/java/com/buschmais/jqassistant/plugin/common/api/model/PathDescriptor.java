package com.buschmais.jqassistant.plugin.common.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.xo.api.annotation.Abstract;
import com.buschmais.xo.neo4j.api.annotation.Label;

/**
 * Represents a path, e.g. in a file system.
 */
@Description("An element that is located by a path, e.g. in a file system.")
@Abstract
@Label("Path")
public interface PathDescriptor extends Descriptor {

    /**
     * Return the path relative to the project root.
     * May include archives, paths are concatenated, e.g. "files/assets.zip/styles.css"
     *
     * @return The path.
     */
    @Description("The path relative to the project root, may include archives, e.g. 'files/assets.zip/styles.css'.")
    String getPath();

    void setPath(String path);

}
