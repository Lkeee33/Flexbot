package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class Transporter {
    final String mId;
    final TransporterVehicle mVehicle;

    public Transporter(String str, TransporterVehicle transporterVehicle) {
        this.mId = str;
        this.mVehicle = transporterVehicle;
    }

    public String getId() {
        return this.mId;
    }

    public TransporterVehicle getVehicle() {
        return this.mVehicle;
    }

    public String toString() {
        return "Transporter{mId=" + this.mId + ",mVehicle=" + this.mVehicle + VectorFormat.DEFAULT_SUFFIX;
    }
}
