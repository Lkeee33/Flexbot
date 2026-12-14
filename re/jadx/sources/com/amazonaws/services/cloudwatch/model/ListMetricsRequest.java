package com.amazonaws.services.cloudwatch.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListMetricsRequest extends AmazonWebServiceRequest implements Serializable {
    private List<DimensionFilter> dimensions = new ArrayList();
    private String metricName;
    private String namespace;
    private String nextToken;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListMetricsRequest)) {
            return false;
        }
        ListMetricsRequest listMetricsRequest = (ListMetricsRequest) obj;
        if ((listMetricsRequest.getNamespace() == null) ^ (getNamespace() == null)) {
            return false;
        }
        if (listMetricsRequest.getNamespace() != null && !listMetricsRequest.getNamespace().equals(getNamespace())) {
            return false;
        }
        if ((listMetricsRequest.getMetricName() == null) ^ (getMetricName() == null)) {
            return false;
        }
        if (listMetricsRequest.getMetricName() != null && !listMetricsRequest.getMetricName().equals(getMetricName())) {
            return false;
        }
        if ((listMetricsRequest.getDimensions() == null) ^ (getDimensions() == null)) {
            return false;
        }
        if (listMetricsRequest.getDimensions() != null && !listMetricsRequest.getDimensions().equals(getDimensions())) {
            return false;
        }
        if ((listMetricsRequest.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return listMetricsRequest.getNextToken() == null || listMetricsRequest.getNextToken().equals(getNextToken());
    }

    public List<DimensionFilter> getDimensions() {
        return this.dimensions;
    }

    public String getMetricName() {
        return this.metricName;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public int hashCode() {
        return (((((((getNamespace() == null ? 0 : getNamespace().hashCode()) + 31) * 31) + (getMetricName() == null ? 0 : getMetricName().hashCode())) * 31) + (getDimensions() == null ? 0 : getDimensions().hashCode())) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setDimensions(Collection<DimensionFilter> collection) {
        if (collection == null) {
            this.dimensions = null;
        } else {
            this.dimensions = new ArrayList(collection);
        }
    }

    public void setMetricName(String str) {
        this.metricName = str;
    }

    public void setNamespace(String str) {
        this.namespace = str;
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getNamespace() != null) {
            sb.append("Namespace: " + getNamespace() + ",");
        }
        if (getMetricName() != null) {
            sb.append("MetricName: " + getMetricName() + ",");
        }
        if (getDimensions() != null) {
            sb.append("Dimensions: " + getDimensions() + ",");
        }
        if (getNextToken() != null) {
            sb.append("NextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListMetricsRequest withDimensions(Collection<DimensionFilter> collection) {
        setDimensions(collection);
        return this;
    }

    public ListMetricsRequest withDimensions(DimensionFilter... dimensionFilterArr) {
        if (getDimensions() == null) {
            this.dimensions = new ArrayList(dimensionFilterArr.length);
        }
        for (DimensionFilter dimensionFilter : dimensionFilterArr) {
            this.dimensions.add(dimensionFilter);
        }
        return this;
    }

    public ListMetricsRequest withMetricName(String str) {
        this.metricName = str;
        return this;
    }

    public ListMetricsRequest withNamespace(String str) {
        this.namespace = str;
        return this;
    }

    public ListMetricsRequest withNextToken(String str) {
        this.nextToken = str;
        return this;
    }
}
