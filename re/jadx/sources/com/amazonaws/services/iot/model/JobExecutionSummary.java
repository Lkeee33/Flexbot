package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class JobExecutionSummary implements Serializable {
    private Long executionNumber;
    private Date lastUpdatedAt;
    private Date queuedAt;
    private Integer retryAttempt;
    private Date startedAt;
    private String status;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof JobExecutionSummary)) {
            return false;
        }
        JobExecutionSummary jobExecutionSummary = (JobExecutionSummary) obj;
        if ((jobExecutionSummary.getStatus() == null) ^ (getStatus() == null)) {
            return false;
        }
        if (jobExecutionSummary.getStatus() != null && !jobExecutionSummary.getStatus().equals(getStatus())) {
            return false;
        }
        if ((jobExecutionSummary.getQueuedAt() == null) ^ (getQueuedAt() == null)) {
            return false;
        }
        if (jobExecutionSummary.getQueuedAt() != null && !jobExecutionSummary.getQueuedAt().equals(getQueuedAt())) {
            return false;
        }
        if ((jobExecutionSummary.getStartedAt() == null) ^ (getStartedAt() == null)) {
            return false;
        }
        if (jobExecutionSummary.getStartedAt() != null && !jobExecutionSummary.getStartedAt().equals(getStartedAt())) {
            return false;
        }
        if ((jobExecutionSummary.getLastUpdatedAt() == null) ^ (getLastUpdatedAt() == null)) {
            return false;
        }
        if (jobExecutionSummary.getLastUpdatedAt() != null && !jobExecutionSummary.getLastUpdatedAt().equals(getLastUpdatedAt())) {
            return false;
        }
        if ((jobExecutionSummary.getExecutionNumber() == null) ^ (getExecutionNumber() == null)) {
            return false;
        }
        if (jobExecutionSummary.getExecutionNumber() != null && !jobExecutionSummary.getExecutionNumber().equals(getExecutionNumber())) {
            return false;
        }
        if ((jobExecutionSummary.getRetryAttempt() == null) ^ (getRetryAttempt() == null)) {
            return false;
        }
        return jobExecutionSummary.getRetryAttempt() == null || jobExecutionSummary.getRetryAttempt().equals(getRetryAttempt());
    }

    public Long getExecutionNumber() {
        return this.executionNumber;
    }

    public Date getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public Date getQueuedAt() {
        return this.queuedAt;
    }

    public Integer getRetryAttempt() {
        return this.retryAttempt;
    }

    public Date getStartedAt() {
        return this.startedAt;
    }

    public String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((((((((getStatus() == null ? 0 : getStatus().hashCode()) + 31) * 31) + (getQueuedAt() == null ? 0 : getQueuedAt().hashCode())) * 31) + (getStartedAt() == null ? 0 : getStartedAt().hashCode())) * 31) + (getLastUpdatedAt() == null ? 0 : getLastUpdatedAt().hashCode())) * 31) + (getExecutionNumber() == null ? 0 : getExecutionNumber().hashCode())) * 31) + (getRetryAttempt() != null ? getRetryAttempt().hashCode() : 0);
    }

    public void setExecutionNumber(Long l2) {
        this.executionNumber = l2;
    }

    public void setLastUpdatedAt(Date date) {
        this.lastUpdatedAt = date;
    }

    public void setQueuedAt(Date date) {
        this.queuedAt = date;
    }

    public void setRetryAttempt(Integer num) {
        this.retryAttempt = num;
    }

    public void setStartedAt(Date date) {
        this.startedAt = date;
    }

    public void setStatus(JobExecutionStatus jobExecutionStatus) {
        this.status = jobExecutionStatus.toString();
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getStatus() != null) {
            sb.append("status: " + getStatus() + ",");
        }
        if (getQueuedAt() != null) {
            sb.append("queuedAt: " + getQueuedAt() + ",");
        }
        if (getStartedAt() != null) {
            sb.append("startedAt: " + getStartedAt() + ",");
        }
        if (getLastUpdatedAt() != null) {
            sb.append("lastUpdatedAt: " + getLastUpdatedAt() + ",");
        }
        if (getExecutionNumber() != null) {
            sb.append("executionNumber: " + getExecutionNumber() + ",");
        }
        if (getRetryAttempt() != null) {
            sb.append("retryAttempt: " + getRetryAttempt());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public JobExecutionSummary withExecutionNumber(Long l2) {
        this.executionNumber = l2;
        return this;
    }

    public JobExecutionSummary withLastUpdatedAt(Date date) {
        this.lastUpdatedAt = date;
        return this;
    }

    public JobExecutionSummary withQueuedAt(Date date) {
        this.queuedAt = date;
        return this;
    }

    public JobExecutionSummary withRetryAttempt(Integer num) {
        this.retryAttempt = num;
        return this;
    }

    public JobExecutionSummary withStartedAt(Date date) {
        this.startedAt = date;
        return this;
    }

    public JobExecutionSummary withStatus(JobExecutionStatus jobExecutionStatus) {
        this.status = jobExecutionStatus.toString();
        return this;
    }

    public JobExecutionSummary withStatus(String str) {
        this.status = str;
        return this;
    }
}
