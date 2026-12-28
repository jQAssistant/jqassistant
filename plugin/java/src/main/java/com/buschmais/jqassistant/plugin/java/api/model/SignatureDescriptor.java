package com.buschmais.jqassistant.plugin.java.api.model;

import com.buschmais.jqassistant.core.shared.annotation.Description;

@Description("Template for Java elements having a signature, e.g. fields and methods.")
public interface SignatureDescriptor {

    /**
     * Return the signature.
     *
     * @return The signature.
     */
    @Description("The raw signature, e.g. 'int id' for a field or 'java.lang.String concat(java.lang.String,java.lang.String)' for a method.")
    String getSignature();

    void setSignature(String signature);

}
