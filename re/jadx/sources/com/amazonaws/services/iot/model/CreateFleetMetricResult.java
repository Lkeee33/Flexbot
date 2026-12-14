package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class CreateFleetMetricResult implements Serializable {
    private String metricArn;
    private String metricName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CreateFleetMetricResult)) {
            return false;
        }
        CreateFleetMetricResult createFleetMetricResult = (CreateFleetMetricResult) obj;
        if ((createFleetMetricResult.getMetricName() == null) ^ (getMetricName() == null)) {
            return false;
        }
        if (createFleetMetricResult.getMetricName() != null && !createFleetMetricResult.getMetricName().equals(getMetricName())) {
            return false;
        }
        if ((createFleetMetricResult.getMetricArn() == null) ^ (getMetricArn() == null)) {
            return false;
        }
        return createFleetMetricResult.getMetricArn() == null || createFleetMetricResult.getMetricArn().equals(getMetricArn());
    }

    public String getMetricArn() {
        return this.metricArn;
    }

    public String getMetricName() {
        return this.metricName;
    }

    public int hashCode() {
        return (((getMetricName() == null ? 0 : getMetricName().hashCode()) + 31) * 31) + (getMetricArn() != null ? getMetricArn().hashCode() : 0);
    }

    public void setMetricArn(String str) {
        this.metricArn = str;
    }

    public void setMetricName(String str) {
        this.metricName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getMetricName() != null) {
            sb.append("metricName: " + getMetricName() + ",");
        }
        if (getMetricArn() != null) {
            sb.append("metricArn: " + getMetricArn());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public CreateFleetMetricResult withMetricArn(String str) {
        this.metricArn = str;
        return this;
    }

    public CreateFleetMetricResult withMetricName(String str) {
        this.metricName = str;
        return this;
    }
}
