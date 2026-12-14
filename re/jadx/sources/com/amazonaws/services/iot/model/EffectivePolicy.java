package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class EffectivePolicy implements Serializable {
    private String policyArn;
    private String policyDocument;
    private String policyName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof EffectivePolicy)) {
            return false;
        }
        EffectivePolicy effectivePolicy = (EffectivePolicy) obj;
        if ((effectivePolicy.getPolicyName() == null) ^ (getPolicyName() == null)) {
            return false;
        }
        if (effectivePolicy.getPolicyName() != null && !effectivePolicy.getPolicyName().equals(getPolicyName())) {
            return false;
        }
        if ((effectivePolicy.getPolicyArn() == null) ^ (getPolicyArn() == null)) {
            return false;
        }
        if (effectivePolicy.getPolicyArn() != null && !effectivePolicy.getPolicyArn().equals(getPolicyArn())) {
            return false;
        }
        if ((effectivePolicy.getPolicyDocument() == null) ^ (getPolicyDocument() == null)) {
            return false;
        }
        return effectivePolicy.getPolicyDocument() == null || effectivePolicy.getPolicyDocument().equals(getPolicyDocument());
    }

    public String getPolicyArn() {
        return this.policyArn;
    }

    public String getPolicyDocument() {
        return this.policyDocument;
    }

    public String getPolicyName() {
        return this.policyName;
    }

    public int hashCode() {
        return (((((getPolicyName() == null ? 0 : getPolicyName().hashCode()) + 31) * 31) + (getPolicyArn() == null ? 0 : getPolicyArn().hashCode())) * 31) + (getPolicyDocument() != null ? getPolicyDocument().hashCode() : 0);
    }

    public void setPolicyArn(String str) {
        this.policyArn = str;
    }

    public void setPolicyDocument(String str) {
        this.policyDocument = str;
    }

    public void setPolicyName(String str) {
        this.policyName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getPolicyName() != null) {
            sb.append("policyName: " + getPolicyName() + ",");
        }
        if (getPolicyArn() != null) {
            sb.append("policyArn: " + getPolicyArn() + ",");
        }
        if (getPolicyDocument() != null) {
            sb.append("policyDocument: " + getPolicyDocument());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public EffectivePolicy withPolicyArn(String str) {
        this.policyArn = str;
        return this;
    }

    public EffectivePolicy withPolicyDocument(String str) {
        this.policyDocument = str;
        return this;
    }

    public EffectivePolicy withPolicyName(String str) {
        this.policyName = str;
        return this;
    }
}
