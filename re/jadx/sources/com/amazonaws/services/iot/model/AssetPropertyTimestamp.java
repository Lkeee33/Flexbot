package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class AssetPropertyTimestamp implements Serializable {
    private String offsetInNanos;
    private String timeInSeconds;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AssetPropertyTimestamp)) {
            return false;
        }
        AssetPropertyTimestamp assetPropertyTimestamp = (AssetPropertyTimestamp) obj;
        if ((assetPropertyTimestamp.getTimeInSeconds() == null) ^ (getTimeInSeconds() == null)) {
            return false;
        }
        if (assetPropertyTimestamp.getTimeInSeconds() != null && !assetPropertyTimestamp.getTimeInSeconds().equals(getTimeInSeconds())) {
            return false;
        }
        if ((assetPropertyTimestamp.getOffsetInNanos() == null) ^ (getOffsetInNanos() == null)) {
            return false;
        }
        return assetPropertyTimestamp.getOffsetInNanos() == null || assetPropertyTimestamp.getOffsetInNanos().equals(getOffsetInNanos());
    }

    public String getOffsetInNanos() {
        return this.offsetInNanos;
    }

    public String getTimeInSeconds() {
        return this.timeInSeconds;
    }

    public int hashCode() {
        return (((getTimeInSeconds() == null ? 0 : getTimeInSeconds().hashCode()) + 31) * 31) + (getOffsetInNanos() != null ? getOffsetInNanos().hashCode() : 0);
    }

    public void setOffsetInNanos(String str) {
        this.offsetInNanos = str;
    }

    public void setTimeInSeconds(String str) {
        this.timeInSeconds = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTimeInSeconds() != null) {
            sb.append("timeInSeconds: " + getTimeInSeconds() + ",");
        }
        if (getOffsetInNanos() != null) {
            sb.append("offsetInNanos: " + getOffsetInNanos());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public AssetPropertyTimestamp withOffsetInNanos(String str) {
        this.offsetInNanos = str;
        return this;
    }

    public AssetPropertyTimestamp withTimeInSeconds(String str) {
        this.timeInSeconds = str;
        return this;
    }
}
