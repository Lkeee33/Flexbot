package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class BucketsAggregationType implements Serializable {
    private TermsAggregation termsAggregation;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof BucketsAggregationType)) {
            return false;
        }
        BucketsAggregationType bucketsAggregationType = (BucketsAggregationType) obj;
        if ((bucketsAggregationType.getTermsAggregation() == null) ^ (getTermsAggregation() == null)) {
            return false;
        }
        return bucketsAggregationType.getTermsAggregation() == null || bucketsAggregationType.getTermsAggregation().equals(getTermsAggregation());
    }

    public TermsAggregation getTermsAggregation() {
        return this.termsAggregation;
    }

    public int hashCode() {
        return 31 + (getTermsAggregation() == null ? 0 : getTermsAggregation().hashCode());
    }

    public void setTermsAggregation(TermsAggregation termsAggregation) {
        this.termsAggregation = termsAggregation;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTermsAggregation() != null) {
            sb.append("termsAggregation: " + getTermsAggregation());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public BucketsAggregationType withTermsAggregation(TermsAggregation termsAggregation) {
        this.termsAggregation = termsAggregation;
        return this;
    }
}
