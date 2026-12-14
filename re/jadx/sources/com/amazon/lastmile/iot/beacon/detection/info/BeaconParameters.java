package com.amazon.lastmile.iot.beacon.detection.info;

/* JADX INFO: loaded from: classes25.dex */
public class BeaconParameters {
    private int mInRssiThreshold;
    private int mNoSignalLatencyInMs;
    private int mOutRssiThreshold;
    private int mStateTranLatencyInMs;

    public BeaconParameters(int i2, int i3, int i4, int i5) {
        this.mInRssiThreshold = i2;
        this.mOutRssiThreshold = i3;
        this.mStateTranLatencyInMs = i4;
        this.mNoSignalLatencyInMs = i5;
    }

    public BeaconParameters(BeaconParameters beaconParameters) {
        this.mInRssiThreshold = beaconParameters.getInRssiThreshold();
        this.mOutRssiThreshold = beaconParameters.getOutRssiThreshold();
        this.mStateTranLatencyInMs = beaconParameters.getStateTranLatencyInMs();
        this.mNoSignalLatencyInMs = beaconParameters.getNoSignalLatencyInMs();
    }

    public int getInRssiThreshold() {
        return this.mInRssiThreshold;
    }

    public int getNoSignalLatencyInMs() {
        return this.mNoSignalLatencyInMs;
    }

    public int getOutRssiThreshold() {
        return this.mOutRssiThreshold;
    }

    public int getStateTranLatencyInMs() {
        return this.mStateTranLatencyInMs;
    }

    public void setInRssiThreshold(int i2) {
        this.mInRssiThreshold = i2;
    }

    public void setNoSignalLatencyInMs(int i2) {
        this.mNoSignalLatencyInMs = i2;
    }

    public void setOutRssiThreshold(int i2) {
        this.mOutRssiThreshold = i2;
    }

    public void setStateTranLatencyInMs(int i2) {
        this.mStateTranLatencyInMs = i2;
    }
}
