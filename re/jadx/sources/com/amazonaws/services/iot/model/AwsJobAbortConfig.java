package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class AwsJobAbortConfig implements Serializable {
    private List<AwsJobAbortCriteria> abortCriteriaList;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AwsJobAbortConfig)) {
            return false;
        }
        AwsJobAbortConfig awsJobAbortConfig = (AwsJobAbortConfig) obj;
        if ((awsJobAbortConfig.getAbortCriteriaList() == null) ^ (getAbortCriteriaList() == null)) {
            return false;
        }
        return awsJobAbortConfig.getAbortCriteriaList() == null || awsJobAbortConfig.getAbortCriteriaList().equals(getAbortCriteriaList());
    }

    public List<AwsJobAbortCriteria> getAbortCriteriaList() {
        return this.abortCriteriaList;
    }

    public int hashCode() {
        return 31 + (getAbortCriteriaList() == null ? 0 : getAbortCriteriaList().hashCode());
    }

    public void setAbortCriteriaList(Collection<AwsJobAbortCriteria> collection) {
        if (collection == null) {
            this.abortCriteriaList = null;
        } else {
            this.abortCriteriaList = new ArrayList(collection);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getAbortCriteriaList() != null) {
            sb.append("abortCriteriaList: " + getAbortCriteriaList());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public AwsJobAbortConfig withAbortCriteriaList(Collection<AwsJobAbortCriteria> collection) {
        setAbortCriteriaList(collection);
        return this;
    }

    public AwsJobAbortConfig withAbortCriteriaList(AwsJobAbortCriteria... awsJobAbortCriteriaArr) {
        if (getAbortCriteriaList() == null) {
            this.abortCriteriaList = new ArrayList(awsJobAbortCriteriaArr.length);
        }
        for (AwsJobAbortCriteria awsJobAbortCriteria : awsJobAbortCriteriaArr) {
            this.abortCriteriaList.add(awsJobAbortCriteria);
        }
        return this;
    }
}
