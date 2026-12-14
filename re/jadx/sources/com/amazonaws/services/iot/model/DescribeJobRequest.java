package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeJobRequest extends AmazonWebServiceRequest implements Serializable {
    private String jobId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeJobRequest)) {
            return false;
        }
        DescribeJobRequest describeJobRequest = (DescribeJobRequest) obj;
        if ((describeJobRequest.getJobId() == null) ^ (getJobId() == null)) {
            return false;
        }
        return describeJobRequest.getJobId() == null || describeJobRequest.getJobId().equals(getJobId());
    }

    public String getJobId() {
        return this.jobId;
    }

    public int hashCode() {
        return 31 + (getJobId() == null ? 0 : getJobId().hashCode());
    }

    public void setJobId(String str) {
        this.jobId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getJobId() != null) {
            sb.append("jobId: " + getJobId());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DescribeJobRequest withJobId(String str) {
        this.jobId = str;
        return this;
    }
}
