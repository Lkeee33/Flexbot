package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class TimestreamTimestamp implements Serializable {
    private String unit;
    private String value;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TimestreamTimestamp)) {
            return false;
        }
        TimestreamTimestamp timestreamTimestamp = (TimestreamTimestamp) obj;
        if ((timestreamTimestamp.getValue() == null) ^ (getValue() == null)) {
            return false;
        }
        if (timestreamTimestamp.getValue() != null && !timestreamTimestamp.getValue().equals(getValue())) {
            return false;
        }
        if ((timestreamTimestamp.getUnit() == null) ^ (getUnit() == null)) {
            return false;
        }
        return timestreamTimestamp.getUnit() == null || timestreamTimestamp.getUnit().equals(getUnit());
    }

    public String getUnit() {
        return this.unit;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((getValue() == null ? 0 : getValue().hashCode()) + 31) * 31) + (getUnit() != null ? getUnit().hashCode() : 0);
    }

    public void setUnit(String str) {
        this.unit = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getValue() != null) {
            sb.append("value: " + getValue() + ",");
        }
        if (getUnit() != null) {
            sb.append("unit: " + getUnit());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public TimestreamTimestamp withUnit(String str) {
        this.unit = str;
        return this;
    }

    public TimestreamTimestamp withValue(String str) {
        this.value = str;
        return this;
    }
}
