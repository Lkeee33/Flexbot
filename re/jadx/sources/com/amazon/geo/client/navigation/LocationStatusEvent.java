package com.amazon.geo.client.navigation;

import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class LocationStatusEvent {
    final Date mTimestamp;
    final LocationStatusEventType mType;

    public LocationStatusEvent(Date date, LocationStatusEventType locationStatusEventType) {
        this.mTimestamp = date;
        this.mType = locationStatusEventType;
    }

    public Date getTimestamp() {
        return this.mTimestamp;
    }

    public LocationStatusEventType getType() {
        return this.mType;
    }

    public String toString() {
        return "LocationStatusEvent{mTimestamp=" + this.mTimestamp + ",mType=" + this.mType + VectorFormat.DEFAULT_SUFFIX;
    }
}
