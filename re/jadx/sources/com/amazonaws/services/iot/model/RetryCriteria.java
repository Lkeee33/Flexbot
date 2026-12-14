package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class RetryCriteria implements Serializable {
    private String failureType;
    private Integer numberOfRetries;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof RetryCriteria)) {
            return false;
        }
        RetryCriteria retryCriteria = (RetryCriteria) obj;
        if ((retryCriteria.getFailureType() == null) ^ (getFailureType() == null)) {
            return false;
        }
        if (retryCriteria.getFailureType() != null && !retryCriteria.getFailureType().equals(getFailureType())) {
            return false;
        }
        if ((retryCriteria.getNumberOfRetries() == null) ^ (getNumberOfRetries() == null)) {
            return false;
        }
        return retryCriteria.getNumberOfRetries() == null || retryCriteria.getNumberOfRetries().equals(getNumberOfRetries());
    }

    public String getFailureType() {
        return this.failureType;
    }

    public Integer getNumberOfRetries() {
        return this.numberOfRetries;
    }

    public int hashCode() {
        return (((getFailureType() == null ? 0 : getFailureType().hashCode()) + 31) * 31) + (getNumberOfRetries() != null ? getNumberOfRetries().hashCode() : 0);
    }

    public void setFailureType(RetryableFailureType retryableFailureType) {
        this.failureType = retryableFailureType.toString();
    }

    public void setFailureType(String str) {
        this.failureType = str;
    }

    public void setNumberOfRetries(Integer num) {
        this.numberOfRetries = num;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getFailureType() != null) {
            sb.append("failureType: " + getFailureType() + ",");
        }
        if (getNumberOfRetries() != null) {
            sb.append("numberOfRetries: " + getNumberOfRetries());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public RetryCriteria withFailureType(RetryableFailureType retryableFailureType) {
        this.failureType = retryableFailureType.toString();
        return this;
    }

    public RetryCriteria withFailureType(String str) {
        this.failureType = str;
        return this;
    }

    public RetryCriteria withNumberOfRetries(Integer num) {
        this.numberOfRetries = num;
        return this;
    }
}
