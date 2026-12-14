package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeDetectMitigationActionsTaskRequest extends AmazonWebServiceRequest implements Serializable {
    private String taskId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeDetectMitigationActionsTaskRequest)) {
            return false;
        }
        DescribeDetectMitigationActionsTaskRequest describeDetectMitigationActionsTaskRequest = (DescribeDetectMitigationActionsTaskRequest) obj;
        if ((describeDetectMitigationActionsTaskRequest.getTaskId() == null) ^ (getTaskId() == null)) {
            return false;
        }
        return describeDetectMitigationActionsTaskRequest.getTaskId() == null || describeDetectMitigationActionsTaskRequest.getTaskId().equals(getTaskId());
    }

    public String getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        return 31 + (getTaskId() == null ? 0 : getTaskId().hashCode());
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTaskId() != null) {
            sb.append("taskId: " + getTaskId());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DescribeDetectMitigationActionsTaskRequest withTaskId(String str) {
        this.taskId = str;
        return this;
    }
}
