package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class TermsAggregation implements Serializable {
    private Integer maxBuckets;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TermsAggregation)) {
            return false;
        }
        TermsAggregation termsAggregation = (TermsAggregation) obj;
        if ((termsAggregation.getMaxBuckets() == null) ^ (getMaxBuckets() == null)) {
            return false;
        }
        return termsAggregation.getMaxBuckets() == null || termsAggregation.getMaxBuckets().equals(getMaxBuckets());
    }

    public Integer getMaxBuckets() {
        return this.maxBuckets;
    }

    public int hashCode() {
        return 31 + (getMaxBuckets() == null ? 0 : getMaxBuckets().hashCode());
    }

    public void setMaxBuckets(Integer num) {
        this.maxBuckets = num;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getMaxBuckets() != null) {
            sb.append("maxBuckets: " + getMaxBuckets());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public TermsAggregation withMaxBuckets(Integer num) {
        this.maxBuckets = num;
        return this;
    }
}
