package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class UpdateCustomMetricRequest extends AmazonWebServiceRequest implements Serializable {
    private String displayName;
    private String metricName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UpdateCustomMetricRequest)) {
            return false;
        }
        UpdateCustomMetricRequest updateCustomMetricRequest = (UpdateCustomMetricRequest) obj;
        if ((updateCustomMetricRequest.getMetricName() == null) ^ (getMetricName() == null)) {
            return false;
        }
        if (updateCustomMetricRequest.getMetricName() != null && !updateCustomMetricRequest.getMetricName().equals(getMetricName())) {
            return false;
        }
        if ((updateCustomMetricRequest.getDisplayName() == null) ^ (getDisplayName() == null)) {
            return false;
        }
        return updateCustomMetricRequest.getDisplayName() == null || updateCustomMetricRequest.getDisplayName().equals(getDisplayName());
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getMetricName() {
        return this.metricName;
    }

    public int hashCode() {
        return (((getMetricName() == null ? 0 : getMetricName().hashCode()) + 31) * 31) + (getDisplayName() != null ? getDisplayName().hashCode() : 0);
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setMetricName(String str) {
        this.metricName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getMetricName() != null) {
            sb.append("metricName: " + getMetricName() + ",");
        }
        if (getDisplayName() != null) {
            sb.append("displayName: " + getDisplayName());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public UpdateCustomMetricRequest withDisplayName(String str) {
        this.displayName = str;
        return this;
    }

    public UpdateCustomMetricRequest withMetricName(String str) {
        this.metricName = str;
        return this;
    }
}
