package com.amazonaws.services.cloudwatch.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class StatisticSet implements Serializable {
    private Double maximum;
    private Double minimum;
    private Double sampleCount;
    private Double sum;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof StatisticSet)) {
            return false;
        }
        StatisticSet statisticSet = (StatisticSet) obj;
        if ((statisticSet.getSampleCount() == null) ^ (getSampleCount() == null)) {
            return false;
        }
        if (statisticSet.getSampleCount() != null && !statisticSet.getSampleCount().equals(getSampleCount())) {
            return false;
        }
        if ((statisticSet.getSum() == null) ^ (getSum() == null)) {
            return false;
        }
        if (statisticSet.getSum() != null && !statisticSet.getSum().equals(getSum())) {
            return false;
        }
        if ((statisticSet.getMinimum() == null) ^ (getMinimum() == null)) {
            return false;
        }
        if (statisticSet.getMinimum() != null && !statisticSet.getMinimum().equals(getMinimum())) {
            return false;
        }
        if ((statisticSet.getMaximum() == null) ^ (getMaximum() == null)) {
            return false;
        }
        return statisticSet.getMaximum() == null || statisticSet.getMaximum().equals(getMaximum());
    }

    public Double getMaximum() {
        return this.maximum;
    }

    public Double getMinimum() {
        return this.minimum;
    }

    public Double getSampleCount() {
        return this.sampleCount;
    }

    public Double getSum() {
        return this.sum;
    }

    public int hashCode() {
        return (((((((getSampleCount() == null ? 0 : getSampleCount().hashCode()) + 31) * 31) + (getSum() == null ? 0 : getSum().hashCode())) * 31) + (getMinimum() == null ? 0 : getMinimum().hashCode())) * 31) + (getMaximum() != null ? getMaximum().hashCode() : 0);
    }

    public void setMaximum(Double d2) {
        this.maximum = d2;
    }

    public void setMinimum(Double d2) {
        this.minimum = d2;
    }

    public void setSampleCount(Double d2) {
        this.sampleCount = d2;
    }

    public void setSum(Double d2) {
        this.sum = d2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getSampleCount() != null) {
            sb.append("SampleCount: " + getSampleCount() + ",");
        }
        if (getSum() != null) {
            sb.append("Sum: " + getSum() + ",");
        }
        if (getMinimum() != null) {
            sb.append("Minimum: " + getMinimum() + ",");
        }
        if (getMaximum() != null) {
            sb.append("Maximum: " + getMaximum());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public StatisticSet withMaximum(Double d2) {
        this.maximum = d2;
        return this;
    }

    public StatisticSet withMinimum(Double d2) {
        this.minimum = d2;
        return this;
    }

    public StatisticSet withSampleCount(Double d2) {
        this.sampleCount = d2;
        return this;
    }

    public StatisticSet withSum(Double d2) {
        this.sum = d2;
        return this;
    }
}
