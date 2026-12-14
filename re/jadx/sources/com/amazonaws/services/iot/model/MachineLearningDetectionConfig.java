package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class MachineLearningDetectionConfig implements Serializable {
    private String confidenceLevel;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof MachineLearningDetectionConfig)) {
            return false;
        }
        MachineLearningDetectionConfig machineLearningDetectionConfig = (MachineLearningDetectionConfig) obj;
        if ((machineLearningDetectionConfig.getConfidenceLevel() == null) ^ (getConfidenceLevel() == null)) {
            return false;
        }
        return machineLearningDetectionConfig.getConfidenceLevel() == null || machineLearningDetectionConfig.getConfidenceLevel().equals(getConfidenceLevel());
    }

    public String getConfidenceLevel() {
        return this.confidenceLevel;
    }

    public int hashCode() {
        return 31 + (getConfidenceLevel() == null ? 0 : getConfidenceLevel().hashCode());
    }

    public void setConfidenceLevel(ConfidenceLevel confidenceLevel) {
        this.confidenceLevel = confidenceLevel.toString();
    }

    public void setConfidenceLevel(String str) {
        this.confidenceLevel = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getConfidenceLevel() != null) {
            sb.append("confidenceLevel: " + getConfidenceLevel());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public MachineLearningDetectionConfig withConfidenceLevel(ConfidenceLevel confidenceLevel) {
        this.confidenceLevel = confidenceLevel.toString();
        return this;
    }

    public MachineLearningDetectionConfig withConfidenceLevel(String str) {
        this.confidenceLevel = str;
        return this;
    }
}
