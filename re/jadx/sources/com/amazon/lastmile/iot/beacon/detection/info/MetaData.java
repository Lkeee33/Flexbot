package com.amazon.lastmile.iot.beacon.detection.info;

import android.os.Build;

/* JADX INFO: loaded from: classes25.dex */
public class MetaData {
    private String manufacturer = Build.MANUFACTURER;
    private String model = Build.MODEL;

    public String getManufacturer() {
        return this.manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public void setModel(String str) {
        this.model = str;
    }
}
