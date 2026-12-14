package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListPackagesRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer maxResults;
    private String nextToken;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListPackagesRequest)) {
            return false;
        }
        ListPackagesRequest listPackagesRequest = (ListPackagesRequest) obj;
        if ((listPackagesRequest.getMaxResults() == null) ^ (getMaxResults() == null)) {
            return false;
        }
        if (listPackagesRequest.getMaxResults() != null && !listPackagesRequest.getMaxResults().equals(getMaxResults())) {
            return false;
        }
        if ((listPackagesRequest.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return listPackagesRequest.getNextToken() == null || listPackagesRequest.getNextToken().equals(getNextToken());
    }

    public Integer getMaxResults() {
        return this.maxResults;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public int hashCode() {
        return (((getMaxResults() == null ? 0 : getMaxResults().hashCode()) + 31) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setMaxResults(Integer num) {
        this.maxResults = num;
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getMaxResults() != null) {
            sb.append("maxResults: " + getMaxResults() + ",");
        }
        if (getNextToken() != null) {
            sb.append("nextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListPackagesRequest withMaxResults(Integer num) {
        this.maxResults = num;
        return this;
    }

    public ListPackagesRequest withNextToken(String str) {
        this.nextToken = str;
        return this;
    }
}
