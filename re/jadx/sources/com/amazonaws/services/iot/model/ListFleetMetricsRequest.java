package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListFleetMetricsRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer maxResults;
    private String nextToken;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListFleetMetricsRequest)) {
            return false;
        }
        ListFleetMetricsRequest listFleetMetricsRequest = (ListFleetMetricsRequest) obj;
        if ((listFleetMetricsRequest.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        if (listFleetMetricsRequest.getNextToken() != null && !listFleetMetricsRequest.getNextToken().equals(getNextToken())) {
            return false;
        }
        if ((listFleetMetricsRequest.getMaxResults() == null) ^ (getMaxResults() == null)) {
            return false;
        }
        return listFleetMetricsRequest.getMaxResults() == null || listFleetMetricsRequest.getMaxResults().equals(getMaxResults());
    }

    public Integer getMaxResults() {
        return this.maxResults;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public int hashCode() {
        return (((getNextToken() == null ? 0 : getNextToken().hashCode()) + 31) * 31) + (getMaxResults() != null ? getMaxResults().hashCode() : 0);
    }

    public void setMaxResults(Integer num) {
        this.maxResults = num;
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getNextToken() != null) {
            sb.append("nextToken: " + getNextToken() + ",");
        }
        if (getMaxResults() != null) {
            sb.append("maxResults: " + getMaxResults());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListFleetMetricsRequest withMaxResults(Integer num) {
        this.maxResults = num;
        return this;
    }

    public ListFleetMetricsRequest withNextToken(String str) {
        this.nextToken = str;
        return this;
    }
}
