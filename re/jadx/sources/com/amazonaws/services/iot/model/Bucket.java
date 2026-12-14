package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class Bucket implements Serializable {
    private Integer count;
    private String keyValue;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Bucket)) {
            return false;
        }
        Bucket bucket = (Bucket) obj;
        if ((bucket.getKeyValue() == null) ^ (getKeyValue() == null)) {
            return false;
        }
        if (bucket.getKeyValue() != null && !bucket.getKeyValue().equals(getKeyValue())) {
            return false;
        }
        if ((bucket.getCount() == null) ^ (getCount() == null)) {
            return false;
        }
        return bucket.getCount() == null || bucket.getCount().equals(getCount());
    }

    public Integer getCount() {
        return this.count;
    }

    public String getKeyValue() {
        return this.keyValue;
    }

    public int hashCode() {
        return (((getKeyValue() == null ? 0 : getKeyValue().hashCode()) + 31) * 31) + (getCount() != null ? getCount().hashCode() : 0);
    }

    public void setCount(Integer num) {
        this.count = num;
    }

    public void setKeyValue(String str) {
        this.keyValue = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getKeyValue() != null) {
            sb.append("keyValue: " + getKeyValue() + ",");
        }
        if (getCount() != null) {
            sb.append("count: " + getCount());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public Bucket withCount(Integer num) {
        this.count = num;
        return this;
    }

    public Bucket withKeyValue(String str) {
        this.keyValue = str;
        return this;
    }
}
