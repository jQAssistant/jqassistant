package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;
import com.buschmais.jqassistant.plugin.common.api.model.ValueDescriptor;
import com.buschmais.xo.neo4j.api.annotation.Label;
import com.buschmais.xo.neo4j.api.annotation.Property;

@Description("An entry of a manifest section, i.e. a key-value pair with the name representing the key, e.g. 'Main-Class'.")
@Label("ManifestEntry")
public interface ManifestEntryDescriptor extends ValueDescriptor<String> {

    /**
     * Set the value.
     * 
     * @param value
     *            The value.
     */
    void setValue(String value);

    /**
     * Return the value.
     * 
     * @return The value.
     */
    @Description("The value of the manifest entry.")
    @Property("value")
    String getValue();
}
