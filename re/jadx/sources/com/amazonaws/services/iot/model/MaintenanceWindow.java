package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class MaintenanceWindow implements Serializable {
    private Integer durationInMinutes;
    private String startTime;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof MaintenanceWindow)) {
            return false;
        }
        MaintenanceWindow maintenanceWindow = (MaintenanceWindow) obj;
        if ((maintenanceWindow.getStartTime() == null) ^ (getStartTime() == null)) {
            return false;
        }
        if (maintenanceWindow.getStartTime() != null && !maintenanceWindow.getStartTime().equals(getStartTime())) {
            return false;
        }
        if ((maintenanceWindow.getDurationInMinutes() == null) ^ (getDurationInMinutes() == null)) {
            return false;
        }
        return maintenanceWindow.getDurationInMinutes() == null || maintenanceWindow.getDurationInMinutes().equals(getDurationInMinutes());
    }

    public Integer getDurationInMinutes() {
        return this.durationInMinutes;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((getStartTime() == null ? 0 : getStartTime().hashCode()) + 31) * 31) + (getDurationInMinutes() != null ? getDurationInMinutes().hashCode() : 0);
    }

    public void setDurationInMinutes(Integer num) {
        this.durationInMinutes = num;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getStartTime() != null) {
            sb.append("startTime: " + getStartTime() + ",");
        }
        if (getDurationInMinutes() != null) {
            sb.append("durationInMinutes: " + getDurationInMinutes());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public MaintenanceWindow withDurationInMinutes(Integer num) {
        this.durationInMinutes = num;
        return this;
    }

    public MaintenanceWindow withStartTime(String str) {
        this.startTime = str;
        return this;
    }
}
