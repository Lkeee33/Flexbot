package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListTopicRulesRequest extends AmazonWebServiceRequest implements Serializable {
    private Integer maxResults;
    private String nextToken;
    private Boolean ruleDisabled;
    private String topic;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListTopicRulesRequest)) {
            return false;
        }
        ListTopicRulesRequest listTopicRulesRequest = (ListTopicRulesRequest) obj;
        if ((listTopicRulesRequest.getTopic() == null) ^ (getTopic() == null)) {
            return false;
        }
        if (listTopicRulesRequest.getTopic() != null && !listTopicRulesRequest.getTopic().equals(getTopic())) {
            return false;
        }
        if ((listTopicRulesRequest.getMaxResults() == null) ^ (getMaxResults() == null)) {
            return false;
        }
        if (listTopicRulesRequest.getMaxResults() != null && !listTopicRulesRequest.getMaxResults().equals(getMaxResults())) {
            return false;
        }
        if ((listTopicRulesRequest.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        if (listTopicRulesRequest.getNextToken() != null && !listTopicRulesRequest.getNextToken().equals(getNextToken())) {
            return false;
        }
        if ((listTopicRulesRequest.getRuleDisabled() == null) ^ (getRuleDisabled() == null)) {
            return false;
        }
        return listTopicRulesRequest.getRuleDisabled() == null || listTopicRulesRequest.getRuleDisabled().equals(getRuleDisabled());
    }

    public Integer getMaxResults() {
        return this.maxResults;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public Boolean getRuleDisabled() {
        return this.ruleDisabled;
    }

    public String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return (((((((getTopic() == null ? 0 : getTopic().hashCode()) + 31) * 31) + (getMaxResults() == null ? 0 : getMaxResults().hashCode())) * 31) + (getNextToken() == null ? 0 : getNextToken().hashCode())) * 31) + (getRuleDisabled() != null ? getRuleDisabled().hashCode() : 0);
    }

    public Boolean isRuleDisabled() {
        return this.ruleDisabled;
    }

    public void setMaxResults(Integer num) {
        this.maxResults = num;
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public void setRuleDisabled(Boolean bool) {
        this.ruleDisabled = bool;
    }

    public void setTopic(String str) {
        this.topic = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTopic() != null) {
            sb.append("topic: " + getTopic() + ",");
        }
        if (getMaxResults() != null) {
            sb.append("maxResults: " + getMaxResults() + ",");
        }
        if (getNextToken() != null) {
            sb.append("nextToken: " + getNextToken() + ",");
        }
        if (getRuleDisabled() != null) {
            sb.append("ruleDisabled: " + getRuleDisabled());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListTopicRulesRequest withMaxResults(Integer num) {
        this.maxResults = num;
        return this;
    }

    public ListTopicRulesRequest withNextToken(String str) {
        this.nextToken = str;
        return this;
    }

    public ListTopicRulesRequest withRuleDisabled(Boolean bool) {
        this.ruleDisabled = bool;
        return this;
    }

    public ListTopicRulesRequest withTopic(String str) {
        this.topic = str;
        return this;
    }
}
