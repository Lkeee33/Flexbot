package com.amazon.lastmile.iot.beacon.detection.info;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes25.dex */
public class BeaconConfig {
    private int battery;
    private String beaconId;
    private String beaconType;
    private String beaconUUID;
    private boolean enable;
    private String location;
    private String model;
    private int noSignalLatency;
    private String protocol;
    private int rssiIn;
    private int rssiOut;
    private int stateTranLatency;

    public boolean canEqual(Object obj) {
        return obj instanceof BeaconConfig;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BeaconConfig)) {
            return false;
        }
        BeaconConfig beaconConfig = (BeaconConfig) obj;
        if (!beaconConfig.canEqual(this) || isEnable() != beaconConfig.isEnable() || getBattery() != beaconConfig.getBattery() || getRssiIn() != beaconConfig.getRssiIn() || getRssiOut() != beaconConfig.getRssiOut() || getStateTranLatency() != beaconConfig.getStateTranLatency() || getNoSignalLatency() != beaconConfig.getNoSignalLatency()) {
            return false;
        }
        String beaconId = getBeaconId();
        String beaconId2 = beaconConfig.getBeaconId();
        if (beaconId != null ? !beaconId.equals(beaconId2) : beaconId2 != null) {
            return false;
        }
        String beaconUUID = getBeaconUUID();
        String beaconUUID2 = beaconConfig.getBeaconUUID();
        if (beaconUUID != null ? !beaconUUID.equals(beaconUUID2) : beaconUUID2 != null) {
            return false;
        }
        String protocol = getProtocol();
        String protocol2 = beaconConfig.getProtocol();
        if (protocol != null ? !protocol.equals(protocol2) : protocol2 != null) {
            return false;
        }
        String model = getModel();
        String model2 = beaconConfig.getModel();
        if (model != null ? !model.equals(model2) : model2 != null) {
            return false;
        }
        String location = getLocation();
        String location2 = beaconConfig.getLocation();
        if (location != null ? !location.equals(location2) : location2 != null) {
            return false;
        }
        String beaconType = getBeaconType();
        String beaconType2 = beaconConfig.getBeaconType();
        return beaconType != null ? beaconType.equals(beaconType2) : beaconType2 == null;
    }

    public int getBattery() {
        return this.battery;
    }

    public String getBeaconId() {
        return this.beaconId;
    }

    public String getBeaconType() {
        return this.beaconType;
    }

    public String getBeaconUUID() {
        return this.beaconUUID;
    }

    public String getLocation() {
        return this.location;
    }

    public String getModel() {
        return this.model;
    }

    public int getNoSignalLatency() {
        return this.noSignalLatency;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public int getRssiIn() {
        return this.rssiIn;
    }

    public int getRssiOut() {
        return this.rssiOut;
    }

    public int getStateTranLatency() {
        return this.stateTranLatency;
    }

    public int hashCode() {
        int noSignalLatency = getNoSignalLatency() + ((getStateTranLatency() + ((getRssiOut() + ((getRssiIn() + ((getBattery() + (((isEnable() ? 79 : 97) + 59) * 59)) * 59)) * 59)) * 59)) * 59);
        String beaconId = getBeaconId();
        int iHashCode = (noSignalLatency * 59) + (beaconId == null ? 43 : beaconId.hashCode());
        String beaconUUID = getBeaconUUID();
        int iHashCode2 = (iHashCode * 59) + (beaconUUID == null ? 43 : beaconUUID.hashCode());
        String protocol = getProtocol();
        int iHashCode3 = (iHashCode2 * 59) + (protocol == null ? 43 : protocol.hashCode());
        String model = getModel();
        int iHashCode4 = (iHashCode3 * 59) + (model == null ? 43 : model.hashCode());
        String location = getLocation();
        int i2 = iHashCode4 * 59;
        int iHashCode5 = location == null ? 43 : location.hashCode();
        String beaconType = getBeaconType();
        return ((i2 + iHashCode5) * 59) + (beaconType != null ? beaconType.hashCode() : 43);
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setBattery(int i2) {
        this.battery = i2;
    }

    public void setBeaconId(String str) {
        this.beaconId = str;
    }

    public void setBeaconType(String str) {
        this.beaconType = str;
    }

    public void setBeaconUUID(String str) {
        this.beaconUUID = str;
    }

    public void setEnable(boolean z2) {
        this.enable = z2;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setNoSignalLatency(int i2) {
        this.noSignalLatency = i2;
    }

    public void setProtocol(String str) {
        this.protocol = str;
    }

    public void setRssiIn(int i2) {
        this.rssiIn = i2;
    }

    public void setRssiOut(int i2) {
        this.rssiOut = i2;
    }

    public void setStateTranLatency(int i2) {
        this.stateTranLatency = i2;
    }

    public String toString() {
        return "BeaconConfig(beaconId=" + getBeaconId() + ", beaconUUID=" + getBeaconUUID() + ", protocol=" + getProtocol() + ", enable=" + isEnable() + ", model=" + getModel() + ", location=" + getLocation() + ", battery=" + getBattery() + ", beaconType=" + getBeaconType() + ", rssiIn=" + getRssiIn() + ", rssiOut=" + getRssiOut() + ", stateTranLatency=" + getStateTranLatency() + ", noSignalLatency=" + getNoSignalLatency() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
