package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class HttpActionHeader implements Serializable {
    private String key;
    private String value;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof HttpActionHeader)) {
            return false;
        }
        HttpActionHeader httpActionHeader = (HttpActionHeader) obj;
        if ((httpActionHeader.getKey() == null) ^ (getKey() == null)) {
            return false;
        }
        if (httpActionHeader.getKey() != null && !httpActionHeader.getKey().equals(getKey())) {
            return false;
        }
        if ((httpActionHeader.getValue() == null) ^ (getValue() == null)) {
            return false;
        }
        return httpActionHeader.getValue() == null || httpActionHeader.getValue().equals(getValue());
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((getKey() == null ? 0 : getKey().hashCode()) + 31) * 31) + (getValue() != null ? getValue().hashCode() : 0);
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getKey() != null) {
            sb.append("key: " + getKey() + ",");
        }
        if (getValue() != null) {
            sb.append("value: " + getValue());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public HttpActionHeader withKey(String str) {
        this.key = str;
        return this;
    }

    public HttpActionHeader withValue(String str) {
        this.value = str;
        return this;
    }
}
