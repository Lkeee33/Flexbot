package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class StopThingRegistrationTaskRequest extends AmazonWebServiceRequest implements Serializable {
    private String taskId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof StopThingRegistrationTaskRequest)) {
            return false;
        }
        StopThingRegistrationTaskRequest stopThingRegistrationTaskRequest = (StopThingRegistrationTaskRequest) obj;
        if ((stopThingRegistrationTaskRequest.getTaskId() == null) ^ (getTaskId() == null)) {
            return false;
        }
        return stopThingRegistrationTaskRequest.getTaskId() == null || stopThingRegistrationTaskRequest.getTaskId().equals(getTaskId());
    }

    public String getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        return 31 + (getTaskId() == null ? 0 : getTaskId().hashCode());
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTaskId() != null) {
            sb.append("taskId: " + getTaskId());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public StopThingRegistrationTaskRequest withTaskId(String str) {
        this.taskId = str;
        return this;
    }
}
