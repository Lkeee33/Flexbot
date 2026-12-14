package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListMitigationActionsRequest extends AmazonWebServiceRequest implements Serializable {
    private String actionType;
    private Integer maxResults;
    private String nextToken;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListMitigationActionsRequest)) {
            return false;
        }
        ListMitigationActionsRequest listMitigationActionsRequest = (ListMitigationActionsRequest) obj;
        if ((listMitigationActionsRequest.getActionType() == null) ^ (getActionType() == null)) {
            return false;
        }
        if (listMitigationActionsRequest.getActionType() != null && !listMitigationActionsRequest.getActionType().equals(getActionType())) {
            return false;
        }
        if ((listMitigationActionsRequest.getMaxResults() == null) ^ (getMaxResults() == null)) {
            return false;
        }
        if (listMitigationActionsRequest.getMaxResults() != null && !listMitigationActionsRequest.getMaxResults().equals(getMaxResults())) {
            return false;
        }
        if ((listMitigationActionsRequest.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return listMitigationActionsRequest.getNextToken() == null || listMitigationActionsRequest.getNextToken().equals(getNextToken());
    }

    public String getActionType() {
        return this.actionType;
    }

    public Integer getMaxResults() {
        return this.maxResults;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public int hashCode() {
        return (((((getActionType() == null ? 0 : getActionType().hashCode()) + 31) * 31) + (getMaxResults() == null ? 0 : getMaxResults().hashCode())) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setActionType(MitigationActionType mitigationActionType) {
        this.actionType = mitigationActionType.toString();
    }

    public void setActionType(String str) {
        this.actionType = str;
    }

    public void setMaxResults(Integer num) {
        this.maxResults = num;
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getActionType() != null) {
            sb.append("actionType: " + getActionType() + ",");
        }
        if (getMaxResults() != null) {
            sb.append("maxResults: " + getMaxResults() + ",");
        }
        if (getNextToken() != null) {
            sb.append("nextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListMitigationActionsRequest withActionType(MitigationActionType mitigationActionType) {
        this.actionType = mitigationActionType.toString();
        return this;
    }

    public ListMitigationActionsRequest withActionType(String str) {
        this.actionType = str;
        return this;
    }

    public ListMitigationActionsRequest withMaxResults(Integer num) {
        this.maxResults = num;
        return this;
    }

    public ListMitigationActionsRequest withNextToken(String str) {
        this.nextToken = str;
        return this;
    }
}
