package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ErrorInfo implements Serializable {
    private String code;
    private String message;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ErrorInfo)) {
            return false;
        }
        ErrorInfo errorInfo = (ErrorInfo) obj;
        if ((errorInfo.getCode() == null) ^ (getCode() == null)) {
            return false;
        }
        if (errorInfo.getCode() != null && !errorInfo.getCode().equals(getCode())) {
            return false;
        }
        if ((errorInfo.getMessage() == null) ^ (getMessage() == null)) {
            return false;
        }
        return errorInfo.getMessage() == null || errorInfo.getMessage().equals(getMessage());
    }

    public String getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return (((getCode() == null ? 0 : getCode().hashCode()) + 31) * 31) + (getMessage() != null ? getMessage().hashCode() : 0);
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getCode() != null) {
            sb.append("code: " + getCode() + ",");
        }
        if (getMessage() != null) {
            sb.append("message: " + getMessage());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ErrorInfo withCode(String str) {
        this.code = str;
        return this;
    }

    public ErrorInfo withMessage(String str) {
        this.message = str;
        return this;
    }
}
