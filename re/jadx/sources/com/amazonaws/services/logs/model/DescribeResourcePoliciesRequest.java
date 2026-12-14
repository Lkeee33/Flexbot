package com.amazonaws.services.logs.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeResourcePoliciesRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer limit;
    private String nextToken;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeResourcePoliciesRequest)) {
            return false;
        }
        DescribeResourcePoliciesRequest describeResourcePoliciesRequest = (DescribeResourcePoliciesRequest) obj;
        if ((describeResourcePoliciesRequest.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        if (describeResourcePoliciesRequest.getNextToken() != null && !describeResourcePoliciesRequest.getNextToken().equals(getNextToken())) {
            return false;
        }
        if ((describeResourcePoliciesRequest.getLimit() == null) ^ (getLimit() == null)) {
            return false;
        }
        return describeResourcePoliciesRequest.getLimit() == null || describeResourcePoliciesRequest.getLimit().equals(getLimit());
    }

    public Integer getLimit() {
        return this.limit;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public int hashCode() {
        return (((getNextToken() == null ? 0 : getNextToken().hashCode()) + 31) * 31) + (getLimit() != null ? getLimit().hashCode() : 0);
    }

    public void setLimit(Integer num) {
        this.limit = num;
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getNextToken() != null) {
            sb.append("nextToken: " + getNextToken() + ",");
        }
        if (getLimit() != null) {
            sb.append("limit: " + getLimit());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DescribeResourcePoliciesRequest withLimit(Integer num) {
        this.limit = num;
        return this;
    }

    public DescribeResourcePoliciesRequest withNextToken(String str) {
        this.nextToken = str;
        return this;
    }
}
