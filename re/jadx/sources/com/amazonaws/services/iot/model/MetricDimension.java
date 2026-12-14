package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class MetricDimension implements Serializable {
    private String dimensionName;
    private String operator;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof MetricDimension)) {
            return false;
        }
        MetricDimension metricDimension = (MetricDimension) obj;
        if ((metricDimension.getDimensionName() == null) ^ (getDimensionName() == null)) {
            return false;
        }
        if (metricDimension.getDimensionName() != null && !metricDimension.getDimensionName().equals(getDimensionName())) {
            return false;
        }
        if ((metricDimension.getOperator() == null) ^ (getOperator() == null)) {
            return false;
        }
        return metricDimension.getOperator() == null || metricDimension.getOperator().equals(getOperator());
    }

    public String getDimensionName() {
        return this.dimensionName;
    }

    public String getOperator() {
        return this.operator;
    }

    public int hashCode() {
        return (((getDimensionName() == null ? 0 : getDimensionName().hashCode()) + 31) * 31) + (getOperator() != null ? getOperator().hashCode() : 0);
    }

    public void setDimensionName(String str) {
        this.dimensionName = str;
    }

    public void setOperator(DimensionValueOperator dimensionValueOperator) {
        this.operator = dimensionValueOperator.toString();
    }

    public void setOperator(String str) {
        this.operator = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getDimensionName() != null) {
            sb.append("dimensionName: " + getDimensionName() + ",");
        }
        if (getOperator() != null) {
            sb.append("operator: " + getOperator());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public MetricDimension withDimensionName(String str) {
        this.dimensionName = str;
        return this;
    }

    public MetricDimension withOperator(DimensionValueOperator dimensionValueOperator) {
        this.operator = dimensionValueOperator.toString();
        return this;
    }

    public MetricDimension withOperator(String str) {
        this.operator = str;
        return this;
    }
}
