package com.amazonaws.services.iotdata.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class GetRetainedMessageRequest extends AmazonWebServiceRequest implements Serializable {
    private String topic;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetRetainedMessageRequest)) {
            return false;
        }
        GetRetainedMessageRequest getRetainedMessageRequest = (GetRetainedMessageRequest) obj;
        if ((getRetainedMessageRequest.getTopic() == null) ^ (getTopic() == null)) {
            return false;
        }
        return getRetainedMessageRequest.getTopic() == null || getRetainedMessageRequest.getTopic().equals(getTopic());
    }

    public String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return 31 + (getTopic() == null ? 0 : getTopic().hashCode());
    }

    public void setTopic(String str) {
        this.topic = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTopic() != null) {
            sb.append("topic: " + getTopic());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public GetRetainedMessageRequest withTopic(String str) {
        this.topic = str;
        return this;
    }
}
