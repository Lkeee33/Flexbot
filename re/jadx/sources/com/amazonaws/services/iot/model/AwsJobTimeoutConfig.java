package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class AwsJobTimeoutConfig implements Serializable {
    private Long inProgressTimeoutInMinutes;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AwsJobTimeoutConfig)) {
            return false;
        }
        AwsJobTimeoutConfig awsJobTimeoutConfig = (AwsJobTimeoutConfig) obj;
        if ((awsJobTimeoutConfig.getInProgressTimeoutInMinutes() == null) ^ (getInProgressTimeoutInMinutes() == null)) {
            return false;
        }
        return awsJobTimeoutConfig.getInProgressTimeoutInMinutes() == null || awsJobTimeoutConfig.getInProgressTimeoutInMinutes().equals(getInProgressTimeoutInMinutes());
    }

    public Long getInProgressTimeoutInMinutes() {
        return this.inProgressTimeoutInMinutes;
    }

    public int hashCode() {
        return 31 + (getInProgressTimeoutInMinutes() == null ? 0 : getInProgressTimeoutInMinutes().hashCode());
    }

    public void setInProgressTimeoutInMinutes(Long l2) {
        this.inProgressTimeoutInMinutes = l2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getInProgressTimeoutInMinutes() != null) {
            sb.append("inProgressTimeoutInMinutes: " + getInProgressTimeoutInMinutes());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public AwsJobTimeoutConfig withInProgressTimeoutInMinutes(Long l2) {
        this.inProgressTimeoutInMinutes = l2;
        return this;
    }
}
