package com.amazonaws.services.cognitoidentityprovider.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class SetLogDeliveryConfigurationRequest extends AmazonWebServiceRequest implements Serializable {
    private List<LogConfigurationType> logConfigurations;
    private String userPoolId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SetLogDeliveryConfigurationRequest)) {
            return false;
        }
        SetLogDeliveryConfigurationRequest setLogDeliveryConfigurationRequest = (SetLogDeliveryConfigurationRequest) obj;
        if ((setLogDeliveryConfigurationRequest.getUserPoolId() == null) ^ (getUserPoolId() == null)) {
            return false;
        }
        if (setLogDeliveryConfigurationRequest.getUserPoolId() != null && !setLogDeliveryConfigurationRequest.getUserPoolId().equals(getUserPoolId())) {
            return false;
        }
        if ((setLogDeliveryConfigurationRequest.getLogConfigurations() == null) ^ (getLogConfigurations() == null)) {
            return false;
        }
        return setLogDeliveryConfigurationRequest.getLogConfigurations() == null || setLogDeliveryConfigurationRequest.getLogConfigurations().equals(getLogConfigurations());
    }

    public List<LogConfigurationType> getLogConfigurations() {
        return this.logConfigurations;
    }

    public String getUserPoolId() {
        return this.userPoolId;
    }

    public int hashCode() {
        return (((getUserPoolId() == null ? 0 : getUserPoolId().hashCode()) + 31) * 31) + (getLogConfigurations() != null ? getLogConfigurations().hashCode() : 0);
    }

    public void setLogConfigurations(Collection<LogConfigurationType> collection) {
        if (collection == null) {
            this.logConfigurations = null;
        } else {
            this.logConfigurations = new ArrayList(collection);
        }
    }

    public void setUserPoolId(String str) {
        this.userPoolId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getUserPoolId() != null) {
            sb.append("UserPoolId: " + getUserPoolId() + ",");
        }
        if (getLogConfigurations() != null) {
            sb.append("LogConfigurations: " + getLogConfigurations());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public SetLogDeliveryConfigurationRequest withLogConfigurations(Collection<LogConfigurationType> collection) {
        setLogConfigurations(collection);
        return this;
    }

    public SetLogDeliveryConfigurationRequest withLogConfigurations(LogConfigurationType... logConfigurationTypeArr) {
        if (getLogConfigurations() == null) {
            this.logConfigurations = new ArrayList(logConfigurationTypeArr.length);
        }
        for (LogConfigurationType logConfigurationType : logConfigurationTypeArr) {
            this.logConfigurations.add(logConfigurationType);
        }
        return this;
    }

    public SetLogDeliveryConfigurationRequest withUserPoolId(String str) {
        this.userPoolId = str;
        return this;
    }
}
