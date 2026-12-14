package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class PercentPair implements Serializable {
    private Double percent;
    private Double value;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof PercentPair)) {
            return false;
        }
        PercentPair percentPair = (PercentPair) obj;
        if ((percentPair.getPercent() == null) ^ (getPercent() == null)) {
            return false;
        }
        if (percentPair.getPercent() != null && !percentPair.getPercent().equals(getPercent())) {
            return false;
        }
        if ((percentPair.getValue() == null) ^ (getValue() == null)) {
            return false;
        }
        return percentPair.getValue() == null || percentPair.getValue().equals(getValue());
    }

    public Double getPercent() {
        return this.percent;
    }

    public Double getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((getPercent() == null ? 0 : getPercent().hashCode()) + 31) * 31) + (getValue() != null ? getValue().hashCode() : 0);
    }

    public void setPercent(Double d2) {
        this.percent = d2;
    }

    public void setValue(Double d2) {
        this.value = d2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getPercent() != null) {
            sb.append("percent: " + getPercent() + ",");
        }
        if (getValue() != null) {
            sb.append("value: " + getValue());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public PercentPair withPercent(Double d2) {
        this.percent = d2;
        return this;
    }

    public PercentPair withValue(Double d2) {
        this.value = d2;
        return this;
    }
}
