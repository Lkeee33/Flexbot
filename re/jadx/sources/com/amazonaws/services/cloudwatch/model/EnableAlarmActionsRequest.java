package com.amazonaws.services.cloudwatch.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class EnableAlarmActionsRequest extends AmazonWebServiceRequest implements Serializable {
    private List<String> alarmNames = new ArrayList();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof EnableAlarmActionsRequest)) {
            return false;
        }
        EnableAlarmActionsRequest enableAlarmActionsRequest = (EnableAlarmActionsRequest) obj;
        if ((enableAlarmActionsRequest.getAlarmNames() == null) ^ (getAlarmNames() == null)) {
            return false;
        }
        return enableAlarmActionsRequest.getAlarmNames() == null || enableAlarmActionsRequest.getAlarmNames().equals(getAlarmNames());
    }

    public List<String> getAlarmNames() {
        return this.alarmNames;
    }

    public int hashCode() {
        return 31 + (getAlarmNames() == null ? 0 : getAlarmNames().hashCode());
    }

    public void setAlarmNames(Collection<String> collection) {
        if (collection == null) {
            this.alarmNames = null;
        } else {
            this.alarmNames = new ArrayList(collection);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getAlarmNames() != null) {
            sb.append("AlarmNames: " + getAlarmNames());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public EnableAlarmActionsRequest withAlarmNames(Collection<String> collection) {
        setAlarmNames(collection);
        return this;
    }

    public EnableAlarmActionsRequest withAlarmNames(String... strArr) {
        if (getAlarmNames() == null) {
            this.alarmNames = new ArrayList(strArr.length);
        }
        for (String str : strArr) {
            this.alarmNames.add(str);
        }
        return this;
    }
}
