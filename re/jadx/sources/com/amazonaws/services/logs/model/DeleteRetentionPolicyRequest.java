package com.amazonaws.services.logs.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteRetentionPolicyRequest extends AmazonWebServiceRequest implements Serializable {
    private String logGroupName;

    public DeleteRetentionPolicyRequest() {
    }

    public DeleteRetentionPolicyRequest(String str) {
        setLogGroupName(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DeleteRetentionPolicyRequest)) {
            return false;
        }
        DeleteRetentionPolicyRequest deleteRetentionPolicyRequest = (DeleteRetentionPolicyRequest) obj;
        if ((deleteRetentionPolicyRequest.getLogGroupName() == null) ^ (getLogGroupName() == null)) {
            return false;
        }
        return deleteRetentionPolicyRequest.getLogGroupName() == null || deleteRetentionPolicyRequest.getLogGroupName().equals(getLogGroupName());
    }

    public String getLogGroupName() {
        return this.logGroupName;
    }

    public int hashCode() {
        return 31 + (getLogGroupName() == null ? 0 : getLogGroupName().hashCode());
    }

    public void setLogGroupName(String str) {
        this.logGroupName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getLogGroupName() != null) {
            sb.append("logGroupName: " + getLogGroupName());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DeleteRetentionPolicyRequest withLogGroupName(String str) {
        this.logGroupName = str;
        return this;
    }
}
