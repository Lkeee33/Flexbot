package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListPackageVersionsRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer maxResults;
    private String nextToken;
    private String packageName;
    private String status;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListPackageVersionsRequest)) {
            return false;
        }
        ListPackageVersionsRequest listPackageVersionsRequest = (ListPackageVersionsRequest) obj;
        if ((listPackageVersionsRequest.getPackageName() == null) ^ (getPackageName() == null)) {
            return false;
        }
        if (listPackageVersionsRequest.getPackageName() != null && !listPackageVersionsRequest.getPackageName().equals(getPackageName())) {
            return false;
        }
        if ((listPackageVersionsRequest.getStatus() == null) ^ (getStatus() == null)) {
            return false;
        }
        if (listPackageVersionsRequest.getStatus() != null && !listPackageVersionsRequest.getStatus().equals(getStatus())) {
            return false;
        }
        if ((listPackageVersionsRequest.getMaxResults() == null) ^ (getMaxResults() == null)) {
            return false;
        }
        if (listPackageVersionsRequest.getMaxResults() != null && !listPackageVersionsRequest.getMaxResults().equals(getMaxResults())) {
            return false;
        }
        if ((listPackageVersionsRequest.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return listPackageVersionsRequest.getNextToken() == null || listPackageVersionsRequest.getNextToken().equals(getNextToken());
    }

    public Integer getMaxResults() {
        return this.maxResults;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((((getPackageName() == null ? 0 : getPackageName().hashCode()) + 31) * 31) + (getStatus() == null ? 0 : getStatus().hashCode())) * 31) + (getMaxResults() == null ? 0 : getMaxResults().hashCode())) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setMaxResults(Integer num) {
        this.maxResults = num;
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setStatus(PackageVersionStatus packageVersionStatus) {
        this.status = packageVersionStatus.toString();
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getPackageName() != null) {
            sb.append("packageName: " + getPackageName() + ",");
        }
        if (getStatus() != null) {
            sb.append("status: " + getStatus() + ",");
        }
        if (getMaxResults() != null) {
            sb.append("maxResults: " + getMaxResults() + ",");
        }
        if (getNextToken() != null) {
            sb.append("nextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListPackageVersionsRequest withMaxResults(Integer num) {
        this.maxResults = num;
        return this;
    }

    public ListPackageVersionsRequest withNextToken(String str) {
        this.nextToken = str;
        return this;
    }

    public ListPackageVersionsRequest withPackageName(String str) {
        this.packageName = str;
        return this;
    }

    public ListPackageVersionsRequest withStatus(PackageVersionStatus packageVersionStatus) {
        this.status = packageVersionStatus.toString();
        return this;
    }

    public ListPackageVersionsRequest withStatus(String str) {
        this.status = str;
        return this;
    }
}
