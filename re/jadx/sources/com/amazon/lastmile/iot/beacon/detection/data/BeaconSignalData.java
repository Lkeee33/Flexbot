package com.amazon.lastmile.iot.beacon.detection.data;

/* JADX INFO: loaded from: classes25.dex */
public class BeaconSignalData extends BeaconData {
    private int mRssi;

    public BeaconSignalData() {
    }

    public BeaconSignalData(long j2, int i2) {
        super(j2);
        this.mRssi = i2;
    }

    public int getRssi() {
        return this.mRssi;
    }

    public void setRssi(int i2) {
        this.mRssi = i2;
    }
}
