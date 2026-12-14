package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class UpdateThingGroupResult implements Serializable {
    private Long version;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UpdateThingGroupResult)) {
            return false;
        }
        UpdateThingGroupResult updateThingGroupResult = (UpdateThingGroupResult) obj;
        if ((updateThingGroupResult.getVersion() == null) ^ (getVersion() == null)) {
            return false;
        }
        return updateThingGroupResult.getVersion() == null || updateThingGroupResult.getVersion().equals(getVersion());
    }

    public Long getVersion() {
        return this.version;
    }

    public int hashCode() {
        return 31 + (getVersion() == null ? 0 : getVersion().hashCode());
    }

    public void setVersion(Long l2) {
        this.version = l2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getVersion() != null) {
            sb.append("version: " + getVersion());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public UpdateThingGroupResult withVersion(Long l2) {
        this.version = l2;
        return this;
    }
}
