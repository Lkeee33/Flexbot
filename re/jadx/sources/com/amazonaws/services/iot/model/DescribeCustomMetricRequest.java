package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeCustomMetricRequest extends AmazonWebServiceRequest implements Serializable {
    private String metricName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeCustomMetricRequest)) {
            return false;
        }
        DescribeCustomMetricRequest describeCustomMetricRequest = (DescribeCustomMetricRequest) obj;
        if ((describeCustomMetricRequest.getMetricName() == null) ^ (getMetricName() == null)) {
            return false;
        }
        return describeCustomMetricRequest.getMetricName() == null || describeCustomMetricRequest.getMetricName().equals(getMetricName());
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

    public DescribeCustomMetricRequest withMetricName(String str) {
        this.metricName = str;
        return this;
    }
}
