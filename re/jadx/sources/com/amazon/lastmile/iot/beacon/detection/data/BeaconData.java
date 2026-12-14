package com.amazon.lastmile.iot.beacon.detection.data;

/* JADX INFO: loaded from: classes25.dex */
public abstract class BeaconData {
    private long mTimeStamp;

    public BeaconData() {
    }

    public BeaconData(long j2) {
        this.mTimeStamp = j2;
    }

    public long getTimeStamp() {
        return this.mTimeStamp;
    }

    public void setTimeStamp(long j2) {
        this.mTimeStamp = j2;
    }
}
