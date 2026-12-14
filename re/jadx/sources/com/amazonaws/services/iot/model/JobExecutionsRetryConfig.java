package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class JobExecutionsRetryConfig implements Serializable {
    private List<RetryCriteria> criteriaList;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof JobExecutionsRetryConfig)) {
            return false;
        }
        JobExecutionsRetryConfig jobExecutionsRetryConfig = (JobExecutionsRetryConfig) obj;
        if ((jobExecutionsRetryConfig.getCriteriaList() == null) ^ (getCriteriaList() == null)) {
            return false;
        }
        return jobExecutionsRetryConfig.getCriteriaList() == null || jobExecutionsRetryConfig.getCriteriaList().equals(getCriteriaList());
    }

    public List<RetryCriteria> getCriteriaList() {
        return this.criteriaList;
    }

    public int hashCode() {
        return 31 + (getCriteriaList() == null ? 0 : getCriteriaList().hashCode());
    }

    public void setCriteriaList(Collection<RetryCriteria> collection) {
        if (collection == null) {
            this.criteriaList = null;
        } else {
            this.criteriaList = new ArrayList(collection);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getCriteriaList() != null) {
            sb.append("criteriaList: " + getCriteriaList());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public JobExecutionsRetryConfig withCriteriaList(Collection<RetryCriteria> collection) {
        setCriteriaList(collection);
        return this;
    }

    public JobExecutionsRetryConfig withCriteriaList(RetryCriteria... retryCriteriaArr) {
        if (getCriteriaList() == null) {
            this.criteriaList = new ArrayList(retryCriteriaArr.length);
        }
        for (RetryCriteria retryCriteria : retryCriteriaArr) {
            this.criteriaList.add(retryCriteria);
        }
        return this;
    }
}
