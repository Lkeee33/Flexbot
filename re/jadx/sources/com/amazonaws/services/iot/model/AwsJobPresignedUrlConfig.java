package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class AwsJobPresignedUrlConfig implements Serializable {
    private Long expiresInSec;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AwsJobPresignedUrlConfig)) {
            return false;
        }
        AwsJobPresignedUrlConfig awsJobPresignedUrlConfig = (AwsJobPresignedUrlConfig) obj;
        if ((awsJobPresignedUrlConfig.getExpiresInSec() == null) ^ (getExpiresInSec() == null)) {
            return false;
        }
        return awsJobPresignedUrlConfig.getExpiresInSec() == null || awsJobPresignedUrlConfig.getExpiresInSec().equals(getExpiresInSec());
    }

    public Long getExpiresInSec() {
        return this.expiresInSec;
    }

    public int hashCode() {
        return 31 + (getExpiresInSec() == null ? 0 : getExpiresInSec().hashCode());
    }

    public void setExpiresInSec(Long l2) {
        this.expiresInSec = l2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getExpiresInSec() != null) {
            sb.append("expiresInSec: " + getExpiresInSec());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public AwsJobPresignedUrlConfig withExpiresInSec(Long l2) {
        this.expiresInSec = l2;
        return this;
    }
}
