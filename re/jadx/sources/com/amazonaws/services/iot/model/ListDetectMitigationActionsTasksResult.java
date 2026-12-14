package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListDetectMitigationActionsTasksResult implements Serializable {
    private String nextToken;
    private List<DetectMitigationActionsTaskSummary> tasks;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListDetectMitigationActionsTasksResult)) {
            return false;
        }
        ListDetectMitigationActionsTasksResult listDetectMitigationActionsTasksResult = (ListDetectMitigationActionsTasksResult) obj;
        if ((listDetectMitigationActionsTasksResult.getTasks() == null) ^ (getTasks() == null)) {
            return false;
        }
        if (listDetectMitigationActionsTasksResult.getTasks() != null && !listDetectMitigationActionsTasksResult.getTasks().equals(getTasks())) {
            return false;
        }
        if ((listDetectMitigationActionsTasksResult.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return listDetectMitigationActionsTasksResult.getNextToken() == null || listDetectMitigationActionsTasksResult.getNextToken().equals(getNextToken());
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public List<DetectMitigationActionsTaskSummary> getTasks() {
        return this.tasks;
    }

    public int hashCode() {
        return (((getTasks() == null ? 0 : getTasks().hashCode()) + 31) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public void setTasks(Collection<DetectMitigationActionsTaskSummary> collection) {
        if (collection == null) {
            this.tasks = null;
        } else {
            this.tasks = new ArrayList(collection);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTasks() != null) {
            sb.append("tasks: " + getTasks() + ",");
        }
        if (getNextToken() != null) {
            sb.append("nextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListDetectMitigationActionsTasksResult withNextToken(String str) {
        this.nextToken = str;
        return this;
    }

    public ListDetectMitigationActionsTasksResult withTasks(Collection<DetectMitigationActionsTaskSummary> collection) {
        setTasks(collection);
        return this;
    }

    public ListDetectMitigationActionsTasksResult withTasks(DetectMitigationActionsTaskSummary... detectMitigationActionsTaskSummaryArr) {
        if (getTasks() == null) {
            this.tasks = new ArrayList(detectMitigationActionsTaskSummaryArr.length);
        }
        for (DetectMitigationActionsTaskSummary detectMitigationActionsTaskSummary : detectMitigationActionsTaskSummaryArr) {
            this.tasks.add(detectMitigationActionsTaskSummary);
        }
        return this;
    }
}
