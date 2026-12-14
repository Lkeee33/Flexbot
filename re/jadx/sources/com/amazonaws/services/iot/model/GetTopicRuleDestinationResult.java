package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class GetTopicRuleDestinationResult implements Serializable {
    private TopicRuleDestination topicRuleDestination;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetTopicRuleDestinationResult)) {
            return false;
        }
        GetTopicRuleDestinationResult getTopicRuleDestinationResult = (GetTopicRuleDestinationResult) obj;
        if ((getTopicRuleDestinationResult.getTopicRuleDestination() == null) ^ (getTopicRuleDestination() == null)) {
            return false;
        }
        return getTopicRuleDestinationResult.getTopicRuleDestination() == null || getTopicRuleDestinationResult.getTopicRuleDestination().equals(getTopicRuleDestination());
    }

    public TopicRuleDestination getTopicRuleDestination() {
        return this.topicRuleDestination;
    }

    public int hashCode() {
        return 31 + (getTopicRuleDestination() == null ? 0 : getTopicRuleDestination().hashCode());
    }

    public void setTopicRuleDestination(TopicRuleDestination topicRuleDestination) {
        this.topicRuleDestination = topicRuleDestination;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTopicRuleDestination() != null) {
            sb.append("topicRuleDestination: " + getTopicRuleDestination());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public GetTopicRuleDestinationResult withTopicRuleDestination(TopicRuleDestination topicRuleDestination) {
        this.topicRuleDestination = topicRuleDestination;
        return this;
    }
}
