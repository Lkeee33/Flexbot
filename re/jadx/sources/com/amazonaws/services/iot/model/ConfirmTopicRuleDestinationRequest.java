package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ConfirmTopicRuleDestinationRequest extends AmazonWebServiceRequest implements Serializable {
    private String confirmationToken;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ConfirmTopicRuleDestinationRequest)) {
            return false;
        }
        ConfirmTopicRuleDestinationRequest confirmTopicRuleDestinationRequest = (ConfirmTopicRuleDestinationRequest) obj;
        if ((confirmTopicRuleDestinationRequest.getConfirmationToken() == null) ^ (getConfirmationToken() == null)) {
            return false;
        }
        return confirmTopicRuleDestinationRequest.getConfirmationToken() == null || confirmTopicRuleDestinationRequest.getConfirmationToken().equals(getConfirmationToken());
    }

    public String getConfirmationToken() {
        return this.confirmationToken;
    }

    public int hashCode() {
        return 31 + (getConfirmationToken() == null ? 0 : getConfirmationToken().hashCode());
    }

    public void setConfirmationToken(String str) {
        this.confirmationToken = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getConfirmationToken() != null) {
            sb.append("confirmationToken: " + getConfirmationToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ConfirmTopicRuleDestinationRequest withConfirmationToken(String str) {
        this.confirmationToken = str;
        return this;
    }
}
