package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListDetectMitigationActionsExecutionsResult implements Serializable {
    private List<DetectMitigationActionExecution> actionsExecutions;
    private String nextToken;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListDetectMitigationActionsExecutionsResult)) {
            return false;
        }
        ListDetectMitigationActionsExecutionsResult listDetectMitigationActionsExecutionsResult = (ListDetectMitigationActionsExecutionsResult) obj;
        if ((listDetectMitigationActionsExecutionsResult.getActionsExecutions() == null) ^ (getActionsExecutions() == null)) {
            return false;
        }
        if (listDetectMitigationActionsExecutionsResult.getActionsExecutions() != null && !listDetectMitigationActionsExecutionsResult.getActionsExecutions().equals(getActionsExecutions())) {
            return false;
        }
        if ((listDetectMitigationActionsExecutionsResult.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return listDetectMitigationActionsExecutionsResult.getNextToken() == null || listDetectMitigationActionsExecutionsResult.getNextToken().equals(getNextToken());
    }

    public List<DetectMitigationActionExecution> getActionsExecutions() {
        return this.actionsExecutions;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public int hashCode() {
        return (((getActionsExecutions() == null ? 0 : getActionsExecutions().hashCode()) + 31) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setActionsExecutions(Collection<DetectMitigationActionExecution> collection) {
        if (collection == null) {
            this.actionsExecutions = null;
        } else {
            this.actionsExecutions = new ArrayList(collection);
        }
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getActionsExecutions() != null) {
            sb.append("actionsExecutions: " + getActionsExecutions() + ",");
        }
        if (getNextToken() != null) {
            sb.append("nextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListDetectMitigationActionsExecutionsResult withActionsExecutions(Collection<DetectMitigationActionExecution> collection) {
        setActionsExecutions(collection);
        return this;
    }

    public ListDetectMitigationActionsExecutionsResult withActionsExecutions(DetectMitigationActionExecution... detectMitigationActionExecutionArr) {
        if (getActionsExecutions() == null) {
            this.actionsExecutions = new ArrayList(detectMitigationActionExecutionArr.length);
        }
        for (DetectMitigationActionExecution detectMitigationActionExecution : detectMitigationActionExecutionArr) {
            this.actionsExecutions.add(detectMitigationActionExecution);
        }
        return this;
    }

    public ListDetectMitigationActionsExecutionsResult withNextToken(String str) {
        this.nextToken = str;
        return this;
    }
}
