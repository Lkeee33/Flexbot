package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ReplaceDefaultPolicyVersionParams implements Serializable {
    private String templateName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ReplaceDefaultPolicyVersionParams)) {
            return false;
        }
        ReplaceDefaultPolicyVersionParams replaceDefaultPolicyVersionParams = (ReplaceDefaultPolicyVersionParams) obj;
        if ((replaceDefaultPolicyVersionParams.getTemplateName() == null) ^ (getTemplateName() == null)) {
            return false;
        }
        return replaceDefaultPolicyVersionParams.getTemplateName() == null || replaceDefaultPolicyVersionParams.getTemplateName().equals(getTemplateName());
    }

    public String getTemplateName() {
        return this.templateName;
    }

    public int hashCode() {
        return 31 + (getTemplateName() == null ? 0 : getTemplateName().hashCode());
    }

    public void setTemplateName(PolicyTemplateName policyTemplateName) {
        this.templateName = policyTemplateName.toString();
    }

    public void setTemplateName(String str) {
        this.templateName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTemplateName() != null) {
            sb.append("templateName: " + getTemplateName());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ReplaceDefaultPolicyVersionParams withTemplateName(PolicyTemplateName policyTemplateName) {
        this.templateName = policyTemplateName.toString();
        return this;
    }

    public ReplaceDefaultPolicyVersionParams withTemplateName(String str) {
        this.templateName = str;
        return this;
    }
}
