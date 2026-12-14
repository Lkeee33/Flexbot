package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class RepublishAction implements Serializable {
    private MqttHeaders headers;
    private Integer qos;
    private String roleArn;
    private String topic;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof RepublishAction)) {
            return false;
        }
        RepublishAction republishAction = (RepublishAction) obj;
        if ((republishAction.getRoleArn() == null) ^ (getRoleArn() == null)) {
            return false;
        }
        if (republishAction.getRoleArn() != null && !republishAction.getRoleArn().equals(getRoleArn())) {
            return false;
        }
        if ((republishAction.getTopic() == null) ^ (getTopic() == null)) {
            return false;
        }
        if (republishAction.getTopic() != null && !republishAction.getTopic().equals(getTopic())) {
            return false;
        }
        if ((republishAction.getQos() == null) ^ (getQos() == null)) {
            return false;
        }
        if (republishAction.getQos() != null && !republishAction.getQos().equals(getQos())) {
            return false;
        }
        if ((republishAction.getHeaders() == null) ^ (getHeaders() == null)) {
            return false;
        }
        return republishAction.getHeaders() == null || republishAction.getHeaders().equals(getHeaders());
    }

    public MqttHeaders getHeaders() {
        return this.headers;
    }

    public Integer getQos() {
        return this.qos;
    }

    public String getRoleArn() {
        return this.roleArn;
    }

    public String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return (((((((getRoleArn() == null ? 0 : getRoleArn().hashCode()) + 31) * 31) + (getTopic() == null ? 0 : getTopic().hashCode())) * 31) + (getQos() == null ? 0 : getQos().hashCode())) * 31) + (getHeaders() != null ? getHeaders().hashCode() : 0);
    }

    public void setHeaders(MqttHeaders mqttHeaders) {
        this.headers = mqttHeaders;
    }

    public void setQos(Integer num) {
        this.qos = num;
    }

    public void setRoleArn(String str) {
        this.roleArn = str;
    }

    public void setTopic(String str) {
        this.topic = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getRoleArn() != null) {
            sb.append("roleArn: " + getRoleArn() + ",");
        }
        if (getTopic() != null) {
            sb.append("topic: " + getTopic() + ",");
        }
        if (getQos() != null) {
            sb.append("qos: " + getQos() + ",");
        }
        if (getHeaders() != null) {
            sb.append("headers: " + getHeaders());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public RepublishAction withHeaders(MqttHeaders mqttHeaders) {
        this.headers = mqttHeaders;
        return this;
    }

    public RepublishAction withQos(Integer num) {
        this.qos = num;
        return this;
    }

    public RepublishAction withRoleArn(String str) {
        this.roleArn = str;
        return this;
    }

    public RepublishAction withTopic(String str) {
        this.topic = str;
        return this;
    }
}
