package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteMitigationActionRequest extends AmazonWebServiceRequest implements Serializable {
    private String actionName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DeleteMitigationActionRequest)) {
            return false;
        }
        DeleteMitigationActionRequest deleteMitigationActionRequest = (DeleteMitigationActionRequest) obj;
        if ((deleteMitigationActionRequest.getActionName() == null) ^ (getActionName() == null)) {
            return false;
        }
        return deleteMitigationActionRequest.getActionName() == null || deleteMitigationActionRequest.getActionName().equals(getActionName());
    }

    public String getActionName() {
        return this.actionName;
    }

    public int hashCode() {
        return 31 + (getActionName() == null ? 0 : getActionName().hashCode());
    }

    public void setActionName(String str) {
        this.actionName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getActionName() != null) {
            sb.append("actionName: " + getActionName());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DeleteMitigationActionRequest withActionName(String str) {
        this.actionName = str;
        return this;
    }
}
