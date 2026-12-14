package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ProvidedContext implements Serializable {
    private String contextAssertion;
    private String providerArn;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ProvidedContext)) {
            return false;
        }
        ProvidedContext providedContext = (ProvidedContext) obj;
        if ((providedContext.getProviderArn() == null) ^ (getProviderArn() == null)) {
            return false;
        }
        if (providedContext.getProviderArn() != null && !providedContext.getProviderArn().equals(getProviderArn())) {
            return false;
        }
        if ((providedContext.getContextAssertion() == null) ^ (getContextAssertion() == null)) {
            return false;
        }
        return providedContext.getContextAssertion() == null || providedContext.getContextAssertion().equals(getContextAssertion());
    }

    public String getContextAssertion() {
        return this.contextAssertion;
    }

    public String getProviderArn() {
        return this.providerArn;
    }

    public int hashCode() {
        return (((getProviderArn() == null ? 0 : getProviderArn().hashCode()) + 31) * 31) + (getContextAssertion() != null ? getContextAssertion().hashCode() : 0);
    }

    public void setContextAssertion(String str) {
        this.contextAssertion = str;
    }

    public void setProviderArn(String str) {
        this.providerArn = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getProviderArn() != null) {
            sb.append("ProviderArn: " + getProviderArn() + ",");
        }
        if (getContextAssertion() != null) {
            sb.append("ContextAssertion: " + getContextAssertion());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ProvidedContext withContextAssertion(String str) {
        this.contextAssertion = str;
        return this;
    }

    public ProvidedContext withProviderArn(String str) {
        this.providerArn = str;
        return this;
    }
}
