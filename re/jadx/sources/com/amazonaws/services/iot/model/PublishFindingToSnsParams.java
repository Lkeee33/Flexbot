package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class PublishFindingToSnsParams implements Serializable {
    private String topicArn;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof PublishFindingToSnsParams)) {
            return false;
        }
        PublishFindingToSnsParams publishFindingToSnsParams = (PublishFindingToSnsParams) obj;
        if ((publishFindingToSnsParams.getTopicArn() == null) ^ (getTopicArn() == null)) {
            return false;
        }
        return publishFindingToSnsParams.getTopicArn() == null || publishFindingToSnsParams.getTopicArn().equals(getTopicArn());
    }

    public String getTopicArn() {
        return this.topicArn;
    }

    public int hashCode() {
        return 31 + (getTopicArn() == null ? 0 : getTopicArn().hashCode());
    }

    public void setTopicArn(String str) {
        this.topicArn = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTopicArn() != null) {
            sb.append("topicArn: " + getTopicArn());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public PublishFindingToSnsParams withTopicArn(String str) {
        this.topicArn = str;
        return this;
    }
}
