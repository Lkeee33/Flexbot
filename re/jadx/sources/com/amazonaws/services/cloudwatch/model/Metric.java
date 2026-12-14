package com.amazonaws.services.cloudwatch.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class Metric implements Serializable {
    private List<Dimension> dimensions = new ArrayList();
    private String metricName;
    private String namespace;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Metric)) {
            return false;
        }
        Metric metric = (Metric) obj;
        if ((metric.getNamespace() == null) ^ (getNamespace() == null)) {
            return false;
        }
        if (metric.getNamespace() != null && !metric.getNamespace().equals(getNamespace())) {
            return false;
        }
        if ((metric.getMetricName() == null) ^ (getMetricName() == null)) {
            return false;
        }
        if (metric.getMetricName() != null && !metric.getMetricName().equals(getMetricName())) {
            return false;
        }
        if ((metric.getDimensions() == null) ^ (getDimensions() == null)) {
            return false;
        }
        return metric.getDimensions() == null || metric.getDimensions().equals(getDimensions());
    }

    public List<Dimension> getDimensions() {
        return this.dimensions;
    }

    public String getMetricName() {
        return this.metricName;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public int hashCode() {
        return (((((getNamespace() == null ? 0 : getNamespace().hashCode()) + 31) * 31) + (getMetricName() == null ? 0 : getMetricName().hashCode())) * 31) + (getDimensions() != null ? getDimensions().hashCode() : 0);
    }

    public void setDimensions(Collection<Dimension> collection) {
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

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getNamespace() != null) {
            sb.append("Namespace: " + getNamespace() + ",");
        }
        if (getMetricName() != null) {
            sb.append("MetricName: " + getMetricName() + ",");
        }
        if (getDimensions() != null) {
            sb.append("Dimensions: " + getDimensions());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public Metric withDimensions(Collection<Dimension> collection) {
        setDimensions(collection);
        return this;
    }

    public Metric withDimensions(Dimension... dimensionArr) {
        if (getDimensions() == null) {
            this.dimensions = new ArrayList(dimensionArr.length);
        }
        for (Dimension dimension : dimensionArr) {
            this.dimensions.add(dimension);
        }
        return this;
    }

    public Metric withMetricName(String str) {
        this.metricName = str;
        return this;
    }

    public Metric withNamespace(String str) {
        this.namespace = str;
        return this;
    }
}
