package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class CloudwatchLogsAction implements Serializable {
    private Boolean batchMode;
    private String logGroupName;
    private String roleArn;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CloudwatchLogsAction)) {
            return false;
        }
        CloudwatchLogsAction cloudwatchLogsAction = (CloudwatchLogsAction) obj;
        if ((cloudwatchLogsAction.getRoleArn() == null) ^ (getRoleArn() == null)) {
            return false;
        }
        if (cloudwatchLogsAction.getRoleArn() != null && !cloudwatchLogsAction.getRoleArn().equals(getRoleArn())) {
            return false;
        }
        if ((cloudwatchLogsAction.getLogGroupName() == null) ^ (getLogGroupName() == null)) {
            return false;
        }
        if (cloudwatchLogsAction.getLogGroupName() != null && !cloudwatchLogsAction.getLogGroupName().equals(getLogGroupName())) {
            return false;
        }
        if ((cloudwatchLogsAction.getBatchMode() == null) ^ (getBatchMode() == null)) {
            return false;
        }
        return cloudwatchLogsAction.getBatchMode() == null || cloudwatchLogsAction.getBatchMode().equals(getBatchMode());
    }

    public Boolean getBatchMode() {
        return this.batchMode;
    }

    public String getLogGroupName() {
        return this.logGroupName;
    }

    public String getRoleArn() {
        return this.roleArn;
    }

    public int hashCode() {
        return (((((getRoleArn() == null ? 0 : getRoleArn().hashCode()) + 31) * 31) + (getLogGroupName() == null ? 0 : getLogGroupName().hashCode())) * 31) + (getBatchMode() != null ? getBatchMode().hashCode() : 0);
    }

    public Boolean isBatchMode() {
        return this.batchMode;
    }

    public void setBatchMode(Boolean bool) {
        this.batchMode = bool;
    }

    public void setLogGroupName(String str) {
        this.logGroupName = str;
    }

    public void setRoleArn(String str) {
        this.roleArn = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getRoleArn() != null) {
            sb.append("roleArn: " + getRoleArn() + ",");
        }
        if (getLogGroupName() != null) {
            sb.append("logGroupName: " + getLogGroupName() + ",");
        }
        if (getBatchMode() != null) {
            sb.append("batchMode: " + getBatchMode());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public CloudwatchLogsAction withBatchMode(Boolean bool) {
        this.batchMode = bool;
        return this;
    }

    public CloudwatchLogsAction withLogGroupName(String str) {
        this.logGroupName = str;
        return this;
    }

    public CloudwatchLogsAction withRoleArn(String str) {
        this.roleArn = str;
        return this;
    }
}
