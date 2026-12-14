package com.amazonaws.services.logs.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ExportTaskStatus implements Serializable {
    private String code;
    private String message;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ExportTaskStatus)) {
            return false;
        }
        ExportTaskStatus exportTaskStatus = (ExportTaskStatus) obj;
        if ((exportTaskStatus.getCode() == null) ^ (getCode() == null)) {
            return false;
        }
        if (exportTaskStatus.getCode() != null && !exportTaskStatus.getCode().equals(getCode())) {
            return false;
        }
        if ((exportTaskStatus.getMessage() == null) ^ (getMessage() == null)) {
            return false;
        }
        return exportTaskStatus.getMessage() == null || exportTaskStatus.getMessage().equals(getMessage());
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

    public void setCode(ExportTaskStatusCode exportTaskStatusCode) {
        this.code = exportTaskStatusCode.toString();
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

    public ExportTaskStatus withCode(ExportTaskStatusCode exportTaskStatusCode) {
        this.code = exportTaskStatusCode.toString();
        return this;
    }

    public ExportTaskStatus withCode(String str) {
        this.code = str;
        return this;
    }

    public ExportTaskStatus withMessage(String str) {
        this.message = str;
        return this;
    }
}
