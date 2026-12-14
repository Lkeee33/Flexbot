package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class AbortConfig implements Serializable {
    private List<AbortCriteria> criteriaList;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AbortConfig)) {
            return false;
        }
        AbortConfig abortConfig = (AbortConfig) obj;
        if ((abortConfig.getCriteriaList() == null) ^ (getCriteriaList() == null)) {
            return false;
        }
        return abortConfig.getCriteriaList() == null || abortConfig.getCriteriaList().equals(getCriteriaList());
    }

    public List<AbortCriteria> getCriteriaList() {
        return this.criteriaList;
    }

    public int hashCode() {
        return 31 + (getCriteriaList() == null ? 0 : getCriteriaList().hashCode());
    }

    public void setCriteriaList(Collection<AbortCriteria> collection) {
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

    public AbortConfig withCriteriaList(Collection<AbortCriteria> collection) {
        setCriteriaList(collection);
        return this;
    }

    public AbortConfig withCriteriaList(AbortCriteria... abortCriteriaArr) {
        if (getCriteriaList() == null) {
            this.criteriaList = new ArrayList(abortCriteriaArr.length);
        }
        for (AbortCriteria abortCriteria : abortCriteriaArr) {
            this.criteriaList.add(abortCriteria);
        }
        return this;
    }
}
