package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ViolationEventOccurrenceRange implements Serializable {
    private Date endTime;
    private Date startTime;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ViolationEventOccurrenceRange)) {
            return false;
        }
        ViolationEventOccurrenceRange violationEventOccurrenceRange = (ViolationEventOccurrenceRange) obj;
        if ((violationEventOccurrenceRange.getStartTime() == null) ^ (getStartTime() == null)) {
            return false;
        }
        if (violationEventOccurrenceRange.getStartTime() != null && !violationEventOccurrenceRange.getStartTime().equals(getStartTime())) {
            return false;
        }
        if ((violationEventOccurrenceRange.getEndTime() == null) ^ (getEndTime() == null)) {
            return false;
        }
        return violationEventOccurrenceRange.getEndTime() == null || violationEventOccurrenceRange.getEndTime().equals(getEndTime());
    }

    public Date getEndTime() {
        return this.endTime;
    }

    public Date getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((getStartTime() == null ? 0 : getStartTime().hashCode()) + 31) * 31) + (getEndTime() != null ? getEndTime().hashCode() : 0);
    }

    public void setEndTime(Date date) {
        this.endTime = date;
    }

    public void setStartTime(Date date) {
        this.startTime = date;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getStartTime() != null) {
            sb.append("startTime: " + getStartTime() + ",");
        }
        if (getEndTime() != null) {
            sb.append("endTime: " + getEndTime());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ViolationEventOccurrenceRange withEndTime(Date date) {
        this.endTime = date;
        return this;
    }

    public ViolationEventOccurrenceRange withStartTime(Date date) {
        this.startTime = date;
        return this;
    }
}
