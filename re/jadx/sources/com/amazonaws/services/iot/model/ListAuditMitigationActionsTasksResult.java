package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListAuditMitigationActionsTasksResult implements Serializable {
    private String nextToken;
    private List<AuditMitigationActionsTaskMetadata> tasks;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListAuditMitigationActionsTasksResult)) {
            return false;
        }
        ListAuditMitigationActionsTasksResult listAuditMitigationActionsTasksResult = (ListAuditMitigationActionsTasksResult) obj;
        if ((listAuditMitigationActionsTasksResult.getTasks() == null) ^ (getTasks() == null)) {
            return false;
        }
        if (listAuditMitigationActionsTasksResult.getTasks() != null && !listAuditMitigationActionsTasksResult.getTasks().equals(getTasks())) {
            return false;
        }
        if ((listAuditMitigationActionsTasksResult.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return listAuditMitigationActionsTasksResult.getNextToken() == null || listAuditMitigationActionsTasksResult.getNextToken().equals(getNextToken());
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public List<AuditMitigationActionsTaskMetadata> getTasks() {
        return this.tasks;
    }

    public int hashCode() {
        return (((getTasks() == null ? 0 : getTasks().hashCode()) + 31) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public void setTasks(Collection<AuditMitigationActionsTaskMetadata> collection) {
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

    public ListAuditMitigationActionsTasksResult withNextToken(String str) {
        this.nextToken = str;
        return this;
    }

    public ListAuditMitigationActionsTasksResult withTasks(Collection<AuditMitigationActionsTaskMetadata> collection) {
        setTasks(collection);
        return this;
    }

    public ListAuditMitigationActionsTasksResult withTasks(AuditMitigationActionsTaskMetadata... auditMitigationActionsTaskMetadataArr) {
        if (getTasks() == null) {
            this.tasks = new ArrayList(auditMitigationActionsTaskMetadataArr.length);
        }
        for (AuditMitigationActionsTaskMetadata auditMitigationActionsTaskMetadata : auditMitigationActionsTaskMetadataArr) {
            this.tasks.add(auditMitigationActionsTaskMetadata);
        }
        return this;
    }
}
