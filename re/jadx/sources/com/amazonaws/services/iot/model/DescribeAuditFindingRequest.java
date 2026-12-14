package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeAuditFindingRequest extends AmazonWebServiceRequest implements Serializable {
    private String findingId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeAuditFindingRequest)) {
            return false;
        }
        DescribeAuditFindingRequest describeAuditFindingRequest = (DescribeAuditFindingRequest) obj;
        if ((describeAuditFindingRequest.getFindingId() == null) ^ (getFindingId() == null)) {
            return false;
        }
        return describeAuditFindingRequest.getFindingId() == null || describeAuditFindingRequest.getFindingId().equals(getFindingId());
    }

    public String getFindingId() {
        return this.findingId;
    }

    public int hashCode() {
        return 31 + (getFindingId() == null ? 0 : getFindingId().hashCode());
    }

    public void setFindingId(String str) {
        this.findingId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getFindingId() != null) {
            sb.append("findingId: " + getFindingId());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DescribeAuditFindingRequest withFindingId(String str) {
        this.findingId = str;
        return this;
    }
}
