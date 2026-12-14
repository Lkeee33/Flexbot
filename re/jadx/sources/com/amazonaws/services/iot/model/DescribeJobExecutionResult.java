package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeJobExecutionResult implements Serializable {
    private JobExecution execution;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeJobExecutionResult)) {
            return false;
        }
        DescribeJobExecutionResult describeJobExecutionResult = (DescribeJobExecutionResult) obj;
        if ((describeJobExecutionResult.getExecution() == null) ^ (getExecution() == null)) {
            return false;
        }
        return describeJobExecutionResult.getExecution() == null || describeJobExecutionResult.getExecution().equals(getExecution());
    }

    public JobExecution getExecution() {
        return this.execution;
    }

    public int hashCode() {
        return 31 + (getExecution() == null ? 0 : getExecution().hashCode());
    }

    public void setExecution(JobExecution jobExecution) {
        this.execution = jobExecution;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getExecution() != null) {
            sb.append("execution: " + getExecution());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DescribeJobExecutionResult withExecution(JobExecution jobExecution) {
        this.execution = jobExecution;
        return this;
    }
}
