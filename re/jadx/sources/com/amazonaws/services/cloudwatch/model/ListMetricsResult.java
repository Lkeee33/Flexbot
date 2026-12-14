package com.amazonaws.services.cloudwatch.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListMetricsResult implements Serializable {
    private List<Metric> metrics = new ArrayList();
    private String nextToken;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListMetricsResult)) {
            return false;
        }
        ListMetricsResult listMetricsResult = (ListMetricsResult) obj;
        if ((listMetricsResult.getMetrics() == null) ^ (getMetrics() == null)) {
            return false;
        }
        if (listMetricsResult.getMetrics() != null && !listMetricsResult.getMetrics().equals(getMetrics())) {
            return false;
        }
        if ((listMetricsResult.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return listMetricsResult.getNextToken() == null || listMetricsResult.getNextToken().equals(getNextToken());
    }

    public List<Metric> getMetrics() {
        return this.metrics;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public int hashCode() {
        return (((getMetrics() == null ? 0 : getMetrics().hashCode()) + 31) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setMetrics(Collection<Metric> collection) {
        if (collection == null) {
            this.metrics = null;
        } else {
            this.metrics = new ArrayList(collection);
        }
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getMetrics() != null) {
            sb.append("Metrics: " + getMetrics() + ",");
        }
        if (getNextToken() != null) {
            sb.append("NextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListMetricsResult withMetrics(Collection<Metric> collection) {
        setMetrics(collection);
        return this;
    }

    public ListMetricsResult withMetrics(Metric... metricArr) {
        if (getMetrics() == null) {
            this.metrics = new ArrayList(metricArr.length);
        }
        for (Metric metric : metricArr) {
            this.metrics.add(metric);
        }
        return this;
    }

    public ListMetricsResult withNextToken(String str) {
        this.nextToken = str;
        return this;
    }
}
