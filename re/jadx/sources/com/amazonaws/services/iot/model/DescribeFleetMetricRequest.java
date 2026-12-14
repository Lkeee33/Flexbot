package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeFleetMetricRequest extends AmazonWebServiceRequest implements Serializable {
    private String metricName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeFleetMetricRequest)) {
            return false;
        }
        DescribeFleetMetricRequest describeFleetMetricRequest = (DescribeFleetMetricRequest) obj;
        if ((describeFleetMetricRequest.getMetricName() == null) ^ (getMetricName() == null)) {
            return false;
        }
        return describeFleetMetricRequest.getMetricName() == null || describeFleetMetricRequest.getMetricName().equals(getMetricName());
    }

    public String getMetricName() {
        return this.metricName;
    }

    public int hashCode() {
        return 31 + (getMetricName() == null ? 0 : getMetricName().hashCode());
    }

    public void setMetricName(String str) {
        this.metricName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getMetricName() != null) {
            sb.append("metricName: " + getMetricName());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DescribeFleetMetricRequest withMetricName(String str) {
        this.metricName = str;
        return this;
    }
}
