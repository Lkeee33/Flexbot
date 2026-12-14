package com.amazonaws.services.cloudwatch.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class SetAlarmStateRequest extends AmazonWebServiceRequest implements Serializable {
    private String alarmName;
    private String stateReason;
    private String stateReasonData;
    private String stateValue;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SetAlarmStateRequest)) {
            return false;
        }
        SetAlarmStateRequest setAlarmStateRequest = (SetAlarmStateRequest) obj;
        if ((setAlarmStateRequest.getAlarmName() == null) ^ (getAlarmName() == null)) {
            return false;
        }
        if (setAlarmStateRequest.getAlarmName() != null && !setAlarmStateRequest.getAlarmName().equals(getAlarmName())) {
            return false;
        }
        if ((setAlarmStateRequest.getStateValue() == null) ^ (getStateValue() == null)) {
            return false;
        }
        if (setAlarmStateRequest.getStateValue() != null && !setAlarmStateRequest.getStateValue().equals(getStateValue())) {
            return false;
        }
        if ((setAlarmStateRequest.getStateReason() == null) ^ (getStateReason() == null)) {
            return false;
        }
        if (setAlarmStateRequest.getStateReason() != null && !setAlarmStateRequest.getStateReason().equals(getStateReason())) {
            return false;
        }
        if ((setAlarmStateRequest.getStateReasonData() == null) ^ (getStateReasonData() == null)) {
            return false;
        }
        return setAlarmStateRequest.getStateReasonData() == null || setAlarmStateRequest.getStateReasonData().equals(getStateReasonData());
    }

    public String getAlarmName() {
        return this.alarmName;
    }

    public String getStateReason() {
        return this.stateReason;
    }

    public String getStateReasonData() {
        return this.stateReasonData;
    }

    public String getStateValue() {
        return this.stateValue;
    }

    public int hashCode() {
        return (((((((getAlarmName() == null ? 0 : getAlarmName().hashCode()) + 31) * 31) + (getStateValue() == null ? 0 : getStateValue().hashCode())) * 31) + (getStateReason() == null ? 0 : getStateReason().hashCode())) * 31) + (getStateReasonData() != null ? getStateReasonData().hashCode() : 0);
    }

    public void setAlarmName(String str) {
        this.alarmName = str;
    }

    public void setStateReason(String str) {
        this.stateReason = str;
    }

    public void setStateReasonData(String str) {
        this.stateReasonData = str;
    }

    public void setStateValue(StateValue stateValue) {
        this.stateValue = stateValue.toString();
    }

    public void setStateValue(String str) {
        this.stateValue = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getAlarmName() != null) {
            sb.append("AlarmName: " + getAlarmName() + ",");
        }
        if (getStateValue() != null) {
            sb.append("StateValue: " + getStateValue() + ",");
        }
        if (getStateReason() != null) {
            sb.append("StateReason: " + getStateReason() + ",");
        }
        if (getStateReasonData() != null) {
            sb.append("StateReasonData: " + getStateReasonData());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public SetAlarmStateRequest withAlarmName(String str) {
        this.alarmName = str;
        return this;
    }

    public SetAlarmStateRequest withStateReason(String str) {
        this.stateReason = str;
        return this;
    }

    public SetAlarmStateRequest withStateReasonData(String str) {
        this.stateReasonData = str;
        return this;
    }

    public SetAlarmStateRequest withStateValue(StateValue stateValue) {
        this.stateValue = stateValue.toString();
        return this;
    }

    public SetAlarmStateRequest withStateValue(String str) {
        this.stateValue = str;
        return this;
    }
}
