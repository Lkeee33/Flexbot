package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeAuditFindingResult implements Serializable {
    private AuditFinding finding;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeAuditFindingResult)) {
            return false;
        }
        DescribeAuditFindingResult describeAuditFindingResult = (DescribeAuditFindingResult) obj;
        if ((describeAuditFindingResult.getFinding() == null) ^ (getFinding() == null)) {
            return false;
        }
        return describeAuditFindingResult.getFinding() == null || describeAuditFindingResult.getFinding().equals(getFinding());
    }

    public AuditFinding getFinding() {
        return this.finding;
    }

    public int hashCode() {
        return 31 + (getFinding() == null ? 0 : getFinding().hashCode());
    }

    public void setFinding(AuditFinding auditFinding) {
        this.finding = auditFinding;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getFinding() != null) {
            sb.append("finding: " + getFinding());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DescribeAuditFindingResult withFinding(AuditFinding auditFinding) {
        this.finding = auditFinding;
        return this;
    }
}
