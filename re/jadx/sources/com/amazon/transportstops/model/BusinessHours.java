package com.amazon.transportstops.model;

import java.util.List;
import org.joda.time.LocalTime;

/* JADX INFO: loaded from: classes18.dex */
public class BusinessHours {
    private LocalTime end;
    private Boolean isOpen24Hours;
    private LocalTime start;

    public BusinessHours(LocalTime localTime, LocalTime localTime2) {
        this.start = localTime;
        this.end = localTime2;
        this.isOpen24Hours = Boolean.FALSE;
    }

    public BusinessHours(LocalTime localTime, LocalTime localTime2, Boolean bool) {
        this.start = localTime;
        this.end = localTime2;
        this.isOpen24Hours = bool;
    }

    public static BusinessHours aggregateBusinessHours(List<BusinessHours> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        LocalTime start = null;
        LocalTime end = null;
        for (BusinessHours businessHours : list) {
            if (businessHours.getStart() != null && (start == null || start.isAfter(businessHours.getStart()))) {
                start = businessHours.getStart();
            }
            if (businessHours.getEnd() != null && (end == null || end.isBefore(businessHours.getEnd()))) {
                end = businessHours.getEnd();
            }
        }
        if (start == null && end == null) {
            return null;
        }
        return new BusinessHours(start, end);
    }

    public boolean canEqual(Object obj) {
        return obj instanceof BusinessHours;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BusinessHours)) {
            return false;
        }
        BusinessHours businessHours = (BusinessHours) obj;
        if (!businessHours.canEqual(this)) {
            return false;
        }
        LocalTime start = getStart();
        LocalTime start2 = businessHours.getStart();
        if (start != null ? !start.equals(start2) : start2 != null) {
            return false;
        }
        LocalTime end = getEnd();
        LocalTime end2 = businessHours.getEnd();
        if (end != null ? !end.equals(end2) : end2 != null) {
            return false;
        }
        Boolean isOpen24Hours = getIsOpen24Hours();
        Boolean isOpen24Hours2 = businessHours.getIsOpen24Hours();
        return isOpen24Hours != null ? isOpen24Hours.equals(isOpen24Hours2) : isOpen24Hours2 == null;
    }

    public LocalTime getEnd() {
        return this.end;
    }

    public Boolean getIsOpen24Hours() {
        return this.isOpen24Hours;
    }

    public LocalTime getStart() {
        return this.start;
    }

    public int hashCode() {
        LocalTime start = getStart();
        int iHashCode = start == null ? 0 : start.hashCode();
        LocalTime end = getEnd();
        int i2 = (iHashCode + 59) * 59;
        int iHashCode2 = end == null ? 0 : end.hashCode();
        Boolean isOpen24Hours = getIsOpen24Hours();
        return ((i2 + iHashCode2) * 59) + (isOpen24Hours != null ? isOpen24Hours.hashCode() : 0);
    }
}
