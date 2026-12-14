package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteTopicRuleDestinationRequest extends AmazonWebServiceRequest implements Serializable {
    private String arn;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DeleteTopicRuleDestinationRequest)) {
            return false;
        }
        DeleteTopicRuleDestinationRequest deleteTopicRuleDestinationRequest = (DeleteTopicRuleDestinationRequest) obj;
        if ((deleteTopicRuleDestinationRequest.getArn() == null) ^ (getArn() == null)) {
            return false;
        }
        return deleteTopicRuleDestinationRequest.getArn() == null || deleteTopicRuleDestinationRequest.getArn().equals(getArn());
    }

    public String getArn() {
        return this.arn;
    }

    public int hashCode() {
        return 31 + (getArn() == null ? 0 : getArn().hashCode());
    }

    public void setArn(String str) {
        this.arn = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getArn() != null) {
            sb.append("arn: " + getArn());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DeleteTopicRuleDestinationRequest withArn(String str) {
        this.arn = str;
        return this;
    }
}
