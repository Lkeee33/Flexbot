package com.amazon.lastmile.iot.beacon.detection.info;

/* JADX INFO: loaded from: classes25.dex */
public class BeaconAttributes {
    private int mBattery;
    private String mBeaconType;
    private boolean mEnabled;
    private String mLocation;
    private String mModel;

    public BeaconAttributes() {
        this.mBattery = 100;
        this.mEnabled = true;
    }

    public BeaconAttributes(String str, int i2, boolean z2, String str2, String str3) {
        this.mModel = str;
        this.mBattery = i2;
        this.mEnabled = z2;
        this.mLocation = str2;
        this.mBeaconType = str3;
    }

    public int getBattery() {
        return this.mBattery;
    }

    public String getBeaconType() {
        return this.mBeaconType;
    }

    public String getLocation() {
        return this.mLocation;
    }

    public String getModel() {
        return this.mModel;
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public void setBattery(int i2) {
        this.mBattery = i2;
    }

    public void setBeaconType(String str) {
        this.mBeaconType = str;
    }

    public void setEnabled(boolean z2) {
        this.mEnabled = z2;
    }

    public void setLocation(String str) {
        this.mLocation = str;
    }

    public void setModel(String str) {
        this.mModel = str;
    }
}
