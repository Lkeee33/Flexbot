package com.amazonaws.services.logs.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ExportTaskExecutionInfo implements Serializable {
    private Long completionTime;
    private Long creationTime;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ExportTaskExecutionInfo)) {
            return false;
        }
        ExportTaskExecutionInfo exportTaskExecutionInfo = (ExportTaskExecutionInfo) obj;
        if ((exportTaskExecutionInfo.getCreationTime() == null) ^ (getCreationTime() == null)) {
            return false;
        }
        if (exportTaskExecutionInfo.getCreationTime() != null && !exportTaskExecutionInfo.getCreationTime().equals(getCreationTime())) {
            return false;
        }
        if ((exportTaskExecutionInfo.getCompletionTime() == null) ^ (getCompletionTime() == null)) {
            return false;
        }
        return exportTaskExecutionInfo.getCompletionTime() == null || exportTaskExecutionInfo.getCompletionTime().equals(getCompletionTime());
    }

    public Long getCompletionTime() {
        return this.completionTime;
    }

    public Long getCreationTime() {
        return this.creationTime;
    }

    public int hashCode() {
        return (((getCreationTime() == null ? 0 : getCreationTime().hashCode()) + 31) * 31) + (getCompletionTime() != null ? getCompletionTime().hashCode() : 0);
    }

    public void setCompletionTime(Long l2) {
        this.completionTime = l2;
    }

    public void setCreationTime(Long l2) {
        this.creationTime = l2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getCreationTime() != null) {
            sb.append("creationTime: " + getCreationTime() + ",");
        }
        if (getCompletionTime() != null) {
            sb.append("completionTime: " + getCompletionTime());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ExportTaskExecutionInfo withCompletionTime(Long l2) {
        this.completionTime = l2;
        return this;
    }

    public ExportTaskExecutionInfo withCreationTime(Long l2) {
        this.creationTime = l2;
        return this;
    }
}
