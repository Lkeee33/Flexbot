package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class PolicyVersionIdentifier implements Serializable {
    private String policyName;
    private String policyVersionId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof PolicyVersionIdentifier)) {
            return false;
        }
        PolicyVersionIdentifier policyVersionIdentifier = (PolicyVersionIdentifier) obj;
        if ((policyVersionIdentifier.getPolicyName() == null) ^ (getPolicyName() == null)) {
            return false;
        }
        if (policyVersionIdentifier.getPolicyName() != null && !policyVersionIdentifier.getPolicyName().equals(getPolicyName())) {
            return false;
        }
        if ((policyVersionIdentifier.getPolicyVersionId() == null) ^ (getPolicyVersionId() == null)) {
            return false;
        }
        return policyVersionIdentifier.getPolicyVersionId() == null || policyVersionIdentifier.getPolicyVersionId().equals(getPolicyVersionId());
    }

    public String getPolicyName() {
        return this.policyName;
    }

    public String getPolicyVersionId() {
        return this.policyVersionId;
    }

    public int hashCode() {
        return (((getPolicyName() == null ? 0 : getPolicyName().hashCode()) + 31) * 31) + (getPolicyVersionId() != null ? getPolicyVersionId().hashCode() : 0);
    }

    public void setPolicyName(String str) {
        this.policyName = str;
    }

    public void setPolicyVersionId(String str) {
        this.policyVersionId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getPolicyName() != null) {
            sb.append("policyName: " + getPolicyName() + ",");
        }
        if (getPolicyVersionId() != null) {
            sb.append("policyVersionId: " + getPolicyVersionId());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public PolicyVersionIdentifier withPolicyName(String str) {
        this.policyName = str;
        return this;
    }

    public PolicyVersionIdentifier withPolicyVersionId(String str) {
        this.policyVersionId = str;
        return this;
    }
}
