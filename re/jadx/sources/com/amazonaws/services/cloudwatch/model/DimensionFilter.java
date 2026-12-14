package com.amazonaws.services.cloudwatch.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DimensionFilter implements Serializable {
    private String name;
    private String value;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DimensionFilter)) {
            return false;
        }
        DimensionFilter dimensionFilter = (DimensionFilter) obj;
        if ((dimensionFilter.getName() == null) ^ (getName() == null)) {
            return false;
        }
        if (dimensionFilter.getName() != null && !dimensionFilter.getName().equals(getName())) {
            return false;
        }
        if ((dimensionFilter.getValue() == null) ^ (getValue() == null)) {
            return false;
        }
        return dimensionFilter.getValue() == null || dimensionFilter.getValue().equals(getValue());
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((getName() == null ? 0 : getName().hashCode()) + 31) * 31) + (getValue() != null ? getValue().hashCode() : 0);
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getName() != null) {
            sb.append("Name: " + getName() + ",");
        }
        if (getValue() != null) {
            sb.append("Value: " + getValue());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DimensionFilter withName(String str) {
        this.name = str;
        return this;
    }

    public DimensionFilter withValue(String str) {
        this.value = str;
        return this;
    }
}
