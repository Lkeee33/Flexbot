package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class TaskStatisticsForAuditCheck implements Serializable {
    private Long canceledFindingsCount;
    private Long failedFindingsCount;
    private Long skippedFindingsCount;
    private Long succeededFindingsCount;
    private Long totalFindingsCount;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TaskStatisticsForAuditCheck)) {
            return false;
        }
        TaskStatisticsForAuditCheck taskStatisticsForAuditCheck = (TaskStatisticsForAuditCheck) obj;
        if ((taskStatisticsForAuditCheck.getTotalFindingsCount() == null) ^ (getTotalFindingsCount() == null)) {
            return false;
        }
        if (taskStatisticsForAuditCheck.getTotalFindingsCount() != null && !taskStatisticsForAuditCheck.getTotalFindingsCount().equals(getTotalFindingsCount())) {
            return false;
        }
        if ((taskStatisticsForAuditCheck.getFailedFindingsCount() == null) ^ (getFailedFindingsCount() == null)) {
            return false;
        }
        if (taskStatisticsForAuditCheck.getFailedFindingsCount() != null && !taskStatisticsForAuditCheck.getFailedFindingsCount().equals(getFailedFindingsCount())) {
            return false;
        }
        if ((taskStatisticsForAuditCheck.getSucceededFindingsCount() == null) ^ (getSucceededFindingsCount() == null)) {
            return false;
        }
        if (taskStatisticsForAuditCheck.getSucceededFindingsCount() != null && !taskStatisticsForAuditCheck.getSucceededFindingsCount().equals(getSucceededFindingsCount())) {
            return false;
        }
        if ((taskStatisticsForAuditCheck.getSkippedFindingsCount() == null) ^ (getSkippedFindingsCount() == null)) {
            return false;
        }
        if (taskStatisticsForAuditCheck.getSkippedFindingsCount() != null && !taskStatisticsForAuditCheck.getSkippedFindingsCount().equals(getSkippedFindingsCount())) {
            return false;
        }
        if ((taskStatisticsForAuditCheck.getCanceledFindingsCount() == null) ^ (getCanceledFindingsCount() == null)) {
            return false;
        }
        return taskStatisticsForAuditCheck.getCanceledFindingsCount() == null || taskStatisticsForAuditCheck.getCanceledFindingsCount().equals(getCanceledFindingsCount());
    }

    public Long getCanceledFindingsCount() {
        return this.canceledFindingsCount;
    }

    public Long getFailedFindingsCount() {
        return this.failedFindingsCount;
    }

    public Long getSkippedFindingsCount() {
        return this.skippedFindingsCount;
    }

    public Long getSucceededFindingsCount() {
        return this.succeededFindingsCount;
    }

    public Long getTotalFindingsCount() {
        return this.totalFindingsCount;
    }

    public int hashCode() {
        return (((((((((getTotalFindingsCount() == null ? 0 : getTotalFindingsCount().hashCode()) + 31) * 31) + (getFailedFindingsCount() == null ? 0 : getFailedFindingsCount().hashCode())) * 31) + (getSucceededFindingsCount() == null ? 0 : getSucceededFindingsCount().hashCode())) * 31) + (getSkippedFindingsCount() == null ? 0 : getSkippedFindingsCount().hashCode())) * 31) + (getCanceledFindingsCount() != null ? getCanceledFindingsCount().hashCode() : 0);
    }

    public void setCanceledFindingsCount(Long l2) {
        this.canceledFindingsCount = l2;
    }

    public void setFailedFindingsCount(Long l2) {
        this.failedFindingsCount = l2;
    }

    public void setSkippedFindingsCount(Long l2) {
        this.skippedFindingsCount = l2;
    }

    public void setSucceededFindingsCount(Long l2) {
        this.succeededFindingsCount = l2;
    }

    public void setTotalFindingsCount(Long l2) {
        this.totalFindingsCount = l2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTotalFindingsCount() != null) {
            sb.append("totalFindingsCount: " + getTotalFindingsCount() + ",");
        }
        if (getFailedFindingsCount() != null) {
            sb.append("failedFindingsCount: " + getFailedFindingsCount() + ",");
        }
        if (getSucceededFindingsCount() != null) {
            sb.append("succeededFindingsCount: " + getSucceededFindingsCount() + ",");
        }
        if (getSkippedFindingsCount() != null) {
            sb.append("skippedFindingsCount: " + getSkippedFindingsCount() + ",");
        }
        if (getCanceledFindingsCount() != null) {
            sb.append("canceledFindingsCount: " + getCanceledFindingsCount());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public TaskStatisticsForAuditCheck withCanceledFindingsCount(Long l2) {
        this.canceledFindingsCount = l2;
        return this;
    }

    public TaskStatisticsForAuditCheck withFailedFindingsCount(Long l2) {
        this.failedFindingsCount = l2;
        return this;
    }

    public TaskStatisticsForAuditCheck withSkippedFindingsCount(Long l2) {
        this.skippedFindingsCount = l2;
        return this;
    }

    public TaskStatisticsForAuditCheck withSucceededFindingsCount(Long l2) {
        this.succeededFindingsCount = l2;
        return this;
    }

    public TaskStatisticsForAuditCheck withTotalFindingsCount(Long l2) {
        this.totalFindingsCount = l2;
        return this;
    }
}
