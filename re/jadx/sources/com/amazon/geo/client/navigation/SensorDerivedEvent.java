package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class SensorDerivedEvent {
    final GPSLocation mLocation;
    final String mSubtype;
    final long mTimestamp;
    final String mType;

    public SensorDerivedEvent(long j2, String str, String str2, GPSLocation gPSLocation) {
        this.mTimestamp = j2;
        this.mType = str;
        this.mSubtype = str2;
        this.mLocation = gPSLocation;
    }

    public GPSLocation getLocation() {
        return this.mLocation;
    }

    public String getSubtype() {
        return this.mSubtype;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public String getType() {
        return this.mType;
    }

    public String toString() {
        return "SensorDerivedEvent{mTimestamp=" + this.mTimestamp + ",mType=" + this.mType + ",mSubtype=" + this.mSubtype + ",mLocation=" + this.mLocation + VectorFormat.DEFAULT_SUFFIX;
    }
}
