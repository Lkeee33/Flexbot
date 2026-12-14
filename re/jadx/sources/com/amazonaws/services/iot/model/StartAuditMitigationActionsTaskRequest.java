package com.amazonaws.services.iot.model;

import androidx.core.os.Profiling$$ExternalSyntheticApiModelOutline1;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class StartAuditMitigationActionsTaskRequest extends AmazonWebServiceRequest implements Serializable {
    private Map<String, List<String>> auditCheckToActionsMapping;
    private String clientRequestToken;
    private AuditMitigationActionsTaskTarget target;
    private String taskId;

    public StartAuditMitigationActionsTaskRequest addauditCheckToActionsMappingEntry(String str, List<String> list) {
        if (this.auditCheckToActionsMapping == null) {
            this.auditCheckToActionsMapping = new HashMap();
        }
        if (this.auditCheckToActionsMapping.containsKey(str)) {
            throw new IllegalArgumentException(Profiling$$ExternalSyntheticApiModelOutline1.m(new StringBuilder("Duplicated keys ("), str, ") are provided."));
        }
        this.auditCheckToActionsMapping.put(str, list);
        return this;
    }

    public StartAuditMitigationActionsTaskRequest clearauditCheckToActionsMappingEntries() {
        this.auditCheckToActionsMapping = null;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof StartAuditMitigationActionsTaskRequest)) {
            return false;
        }
        StartAuditMitigationActionsTaskRequest startAuditMitigationActionsTaskRequest = (StartAuditMitigationActionsTaskRequest) obj;
        if ((startAuditMitigationActionsTaskRequest.getTaskId() == null) ^ (getTaskId() == null)) {
            return false;
        }
        if (startAuditMitigationActionsTaskRequest.getTaskId() != null && !startAuditMitigationActionsTaskRequest.getTaskId().equals(getTaskId())) {
            return false;
        }
        if ((startAuditMitigationActionsTaskRequest.getTarget() == null) ^ (getTarget() == null)) {
            return false;
        }
        if (startAuditMitigationActionsTaskRequest.getTarget() != null && !startAuditMitigationActionsTaskRequest.getTarget().equals(getTarget())) {
            return false;
        }
        if ((startAuditMitigationActionsTaskRequest.getAuditCheckToActionsMapping() == null) ^ (getAuditCheckToActionsMapping() == null)) {
            return false;
        }
        if (startAuditMitigationActionsTaskRequest.getAuditCheckToActionsMapping() != null && !startAuditMitigationActionsTaskRequest.getAuditCheckToActionsMapping().equals(getAuditCheckToActionsMapping())) {
            return false;
        }
        if ((startAuditMitigationActionsTaskRequest.getClientRequestToken() == null) ^ (getClientRequestToken() == null)) {
            return false;
        }
        return startAuditMitigationActionsTaskRequest.getClientRequestToken() == null || startAuditMitigationActionsTaskRequest.getClientRequestToken().equals(getClientRequestToken());
    }

    public Map<String, List<String>> getAuditCheckToActionsMapping() {
        return this.auditCheckToActionsMapping;
    }

    public String getClientRequestToken() {
        return this.clientRequestToken;
    }

    public AuditMitigationActionsTaskTarget getTarget() {
        return this.target;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        return (((((((getTaskId() == null ? 0 : getTaskId().hashCode()) + 31) * 31) + (getTarget() == null ? 0 : getTarget().hashCode())) * 31) + (getAuditCheckToActionsMapping() == null ? 0 : getAuditCheckToActionsMapping().hashCode())) * 31) + (getClientRequestToken() != null ? getClientRequestToken().hashCode() : 0);
    }

    public void setAuditCheckToActionsMapping(Map<String, List<String>> map) {
        this.auditCheckToActionsMapping = map;
    }

    public void setClientRequestToken(String str) {
        this.clientRequestToken = str;
    }

    public void setTarget(AuditMitigationActionsTaskTarget auditMitigationActionsTaskTarget) {
        this.target = auditMitigationActionsTaskTarget;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTaskId() != null) {
            sb.append("taskId: " + getTaskId() + ",");
        }
        if (getTarget() != null) {
            sb.append("target: " + getTarget() + ",");
        }
        if (getAuditCheckToActionsMapping() != null) {
            sb.append("auditCheckToActionsMapping: " + getAuditCheckToActionsMapping() + ",");
        }
        if (getClientRequestToken() != null) {
            sb.append("clientRequestToken: " + getClientRequestToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public StartAuditMitigationActionsTaskRequest withAuditCheckToActionsMapping(Map<String, List<String>> map) {
        this.auditCheckToActionsMapping = map;
        return this;
    }

    public StartAuditMitigationActionsTaskRequest withClientRequestToken(String str) {
        this.clientRequestToken = str;
        return this;
    }

    public StartAuditMitigationActionsTaskRequest withTarget(AuditMitigationActionsTaskTarget auditMitigationActionsTaskTarget) {
        this.target = auditMitigationActionsTaskTarget;
        return this;
    }

    public StartAuditMitigationActionsTaskRequest withTaskId(String str) {
        this.taskId = str;
        return this;
    }
}
