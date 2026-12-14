package com.amazonaws.services.logs.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class PutResourcePolicyResult implements Serializable {
    private ResourcePolicy resourcePolicy;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof PutResourcePolicyResult)) {
            return false;
        }
        PutResourcePolicyResult putResourcePolicyResult = (PutResourcePolicyResult) obj;
        if ((putResourcePolicyResult.getResourcePolicy() == null) ^ (getResourcePolicy() == null)) {
            return false;
        }
        return putResourcePolicyResult.getResourcePolicy() == null || putResourcePolicyResult.getResourcePolicy().equals(getResourcePolicy());
    }

    public ResourcePolicy getResourcePolicy() {
        return this.resourcePolicy;
    }

    public int hashCode() {
        return 31 + (getResourcePolicy() == null ? 0 : getResourcePolicy().hashCode());
    }

    public void setResourcePolicy(ResourcePolicy resourcePolicy) {
        this.resourcePolicy = resourcePolicy;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getResourcePolicy() != null) {
            sb.append("resourcePolicy: " + getResourcePolicy());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public PutResourcePolicyResult withResourcePolicy(ResourcePolicy resourcePolicy) {
        this.resourcePolicy = resourcePolicy;
        return this;
    }
}
