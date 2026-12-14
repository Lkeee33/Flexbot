package com.amazonaws.services.cloudwatch.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class GetMetricStatisticsRequest extends AmazonWebServiceRequest implements Serializable {
    private Date endTime;
    private String metricName;
    private String namespace;
    private Integer period;
    private Date startTime;
    private String unit;
    private List<Dimension> dimensions = new ArrayList();
    private List<String> statistics = new ArrayList();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetMetricStatisticsRequest)) {
            return false;
        }
        GetMetricStatisticsRequest getMetricStatisticsRequest = (GetMetricStatisticsRequest) obj;
        if ((getMetricStatisticsRequest.getNamespace() == null) ^ (getNamespace() == null)) {
            return false;
        }
        if (getMetricStatisticsRequest.getNamespace() != null && !getMetricStatisticsRequest.getNamespace().equals(getNamespace())) {
            return false;
        }
        if ((getMetricStatisticsRequest.getMetricName() == null) ^ (getMetricName() == null)) {
            return false;
        }
        if (getMetricStatisticsRequest.getMetricName() != null && !getMetricStatisticsRequest.getMetricName().equals(getMetricName())) {
            return false;
        }
        if ((getMetricStatisticsRequest.getDimensions() == null) ^ (getDimensions() == null)) {
            return false;
        }
        if (getMetricStatisticsRequest.getDimensions() != null && !getMetricStatisticsRequest.getDimensions().equals(getDimensions())) {
            return false;
        }
        if ((getMetricStatisticsRequest.getStartTime() == null) ^ (getStartTime() == null)) {
            return false;
        }
        if (getMetricStatisticsRequest.getStartTime() != null && !getMetricStatisticsRequest.getStartTime().equals(getStartTime())) {
            return false;
        }
        if ((getMetricStatisticsRequest.getEndTime() == null) ^ (getEndTime() == null)) {
            return false;
        }
        if (getMetricStatisticsRequest.getEndTime() != null && !getMetricStatisticsRequest.getEndTime().equals(getEndTime())) {
            return false;
        }
        if ((getMetricStatisticsRequest.getPeriod() == null) ^ (getPeriod() == null)) {
            return false;
        }
        if (getMetricStatisticsRequest.getPeriod() != null && !getMetricStatisticsRequest.getPeriod().equals(getPeriod())) {
            return false;
        }
        if ((getMetricStatisticsRequest.getStatistics() == null) ^ (getStatistics() == null)) {
            return false;
        }
        if (getMetricStatisticsRequest.getStatistics() != null && !getMetricStatisticsRequest.getStatistics().equals(getStatistics())) {
            return false;
        }
        if ((getMetricStatisticsRequest.getUnit() == null) ^ (getUnit() == null)) {
            return false;
        }
        return getMetricStatisticsRequest.getUnit() == null || getMetricStatisticsRequest.getUnit().equals(getUnit());
    }

    public List<Dimension> getDimensions() {
        return this.dimensions;
    }

    public Date getEndTime() {
        return this.endTime;
    }

    public String getMetricName() {
        return this.metricName;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public Integer getPeriod() {
        return this.period;
    }

    public Date getStartTime() {
        return this.startTime;
    }

    public List<String> getStatistics() {
        return this.statistics;
    }

    public String getUnit() {
        return this.unit;
    }

    public int hashCode() {
        return (((((((((((((((getNamespace() == null ? 0 : getNamespace().hashCode()) + 31) * 31) + (getMetricName() == null ? 0 : getMetricName().hashCode())) * 31) + (getDimensions() == null ? 0 : getDimensions().hashCode())) * 31) + (getStartTime() == null ? 0 : getStartTime().hashCode())) * 31) + (getEndTime() == null ? 0 : getEndTime().hashCode())) * 31) + (getPeriod() == null ? 0 : getPeriod().hashCode())) * 31) + (getStatistics() == null ? 0 : getStatistics().hashCode())) * 31) + (getUnit() != null ? getUnit().hashCode() : 0);
    }

    public void setDimensions(Collection<Dimension> collection) {
        if (collection == null) {
            this.dimensions = null;
        } else {
            this.dimensions = new ArrayList(collection);
        }
    }

    public void setEndTime(Date date) {
        this.endTime = date;
    }

    public void setMetricName(String str) {
        this.metricName = str;
    }

    public void setNamespace(String str) {
        this.namespace = str;
    }

    public void setPeriod(Integer num) {
        this.period = num;
    }

    public void setStartTime(Date date) {
        this.startTime = date;
    }

    public void setStatistics(Collection<String> collection) {
        if (collection == null) {
            this.statistics = null;
        } else {
            this.statistics = new ArrayList(collection);
        }
    }

    public void setUnit(StandardUnit standardUnit) {
        this.unit = standardUnit.toString();
    }

    public void setUnit(String str) {
        this.unit = str;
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
        if (getStartTime() != null) {
            sb.append("StartTime: " + getStartTime() + ",");
        }
        if (getEndTime() != null) {
            sb.append("EndTime: " + getEndTime() + ",");
        }
        if (getPeriod() != null) {
            sb.append("Period: " + getPeriod() + ",");
        }
        if (getStatistics() != null) {
            sb.append("Statistics: " + getStatistics() + ",");
        }
        if (getUnit() != null) {
            sb.append("Unit: " + getUnit());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public GetMetricStatisticsRequest withDimensions(Collection<Dimension> collection) {
        setDimensions(collection);
        return this;
    }

    public GetMetricStatisticsRequest withDimensions(Dimension... dimensionArr) {
        if (getDimensions() == null) {
            this.dimensions = new ArrayList(dimensionArr.length);
        }
        for (Dimension dimension : dimensionArr) {
            this.dimensions.add(dimension);
        }
        return this;
    }

    public GetMetricStatisticsRequest withEndTime(Date date) {
        this.endTime = date;
        return this;
    }

    public GetMetricStatisticsRequest withMetricName(String str) {
        this.metricName = str;
        return this;
    }

    public GetMetricStatisticsRequest withNamespace(String str) {
        this.namespace = str;
        return this;
    }

    public GetMetricStatisticsRequest withPeriod(Integer num) {
        this.period = num;
        return this;
    }

    public GetMetricStatisticsRequest withStartTime(Date date) {
        this.startTime = date;
        return this;
    }

    public GetMetricStatisticsRequest withStatistics(Collection<String> collection) {
        setStatistics(collection);
        return this;
    }

    public GetMetricStatisticsRequest withStatistics(String... strArr) {
        if (getStatistics() == null) {
            this.statistics = new ArrayList(strArr.length);
        }
        for (String str : strArr) {
            this.statistics.add(str);
        }
        return this;
    }

    public GetMetricStatisticsRequest withUnit(StandardUnit standardUnit) {
        this.unit = standardUnit.toString();
        return this;
    }

    public GetMetricStatisticsRequest withUnit(String str) {
        this.unit = str;
        return this;
    }
}
