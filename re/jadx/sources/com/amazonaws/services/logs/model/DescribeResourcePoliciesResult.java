package com.amazonaws.services.logs.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeResourcePoliciesResult implements Serializable {
    private String nextToken;
    private List<ResourcePolicy> resourcePolicies;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeResourcePoliciesResult)) {
            return false;
        }
        DescribeResourcePoliciesResult describeResourcePoliciesResult = (DescribeResourcePoliciesResult) obj;
        if ((describeResourcePoliciesResult.getResourcePolicies() == null) ^ (getResourcePolicies() == null)) {
            return false;
        }
        if (describeResourcePoliciesResult.getResourcePolicies() != null && !describeResourcePoliciesResult.getResourcePolicies().equals(getResourcePolicies())) {
            return false;
        }
        if ((describeResourcePoliciesResult.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return describeResourcePoliciesResult.getNextToken() == null || describeResourcePoliciesResult.getNextToken().equals(getNextToken());
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public List<ResourcePolicy> getResourcePolicies() {
        return this.resourcePolicies;
    }

    public int hashCode() {
        return (((getResourcePolicies() == null ? 0 : getResourcePolicies().hashCode()) + 31) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public void setResourcePolicies(Collection<ResourcePolicy> collection) {
        if (collection == null) {
            this.resourcePolicies = null;
        } else {
            this.resourcePolicies = new ArrayList(collection);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getResourcePolicies() != null) {
            sb.append("resourcePolicies: " + getResourcePolicies() + ",");
        }
        if (getNextToken() != null) {
            sb.append("nextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DescribeResourcePoliciesResult withNextToken(String str) {
        this.nextToken = str;
        return this;
    }

    public DescribeResourcePoliciesResult withResourcePolicies(Collection<ResourcePolicy> collection) {
        setResourcePolicies(collection);
        return this;
    }

    public DescribeResourcePoliciesResult withResourcePolicies(ResourcePolicy... resourcePolicyArr) {
        if (getResourcePolicies() == null) {
            this.resourcePolicies = new ArrayList(resourcePolicyArr.length);
        }
        for (ResourcePolicy resourcePolicy : resourcePolicyArr) {
            this.resourcePolicies.add(resourcePolicy);
        }
        return this;
    }
}
