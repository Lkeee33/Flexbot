package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class GetCardinalityResult implements Serializable {
    private Integer cardinality;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetCardinalityResult)) {
            return false;
        }
        GetCardinalityResult getCardinalityResult = (GetCardinalityResult) obj;
        if ((getCardinalityResult.getCardinality() == null) ^ (getCardinality() == null)) {
            return false;
        }
        return getCardinalityResult.getCardinality() == null || getCardinalityResult.getCardinality().equals(getCardinality());
    }

    public Integer getCardinality() {
        return this.cardinality;
    }

    public int hashCode() {
        return 31 + (getCardinality() == null ? 0 : getCardinality().hashCode());
    }

    public void setCardinality(Integer num) {
        this.cardinality = num;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getCardinality() != null) {
            sb.append("cardinality: " + getCardinality());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public GetCardinalityResult withCardinality(Integer num) {
        this.cardinality = num;
        return this;
    }
}
