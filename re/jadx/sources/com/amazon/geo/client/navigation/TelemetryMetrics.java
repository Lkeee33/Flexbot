package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class TelemetryMetrics {
    final String mExtrapolatedGpsData;
    final String mExtrapolatedSnappedData;
    final String mFixedGpsData;
    final String mRealGpsData;
    final String mRealSnappedData;

    public TelemetryMetrics(String str, String str2, String str3, String str4, String str5) {
        this.mRealGpsData = str;
        this.mFixedGpsData = str2;
        this.mExtrapolatedGpsData = str3;
        this.mRealSnappedData = str4;
        this.mExtrapolatedSnappedData = str5;
    }

    public String getExtrapolatedGpsData() {
        return this.mExtrapolatedGpsData;
    }

    public String getExtrapolatedSnappedData() {
        return this.mExtrapolatedSnappedData;
    }

    public String getFixedGpsData() {
        return this.mFixedGpsData;
    }

    public String getRealGpsData() {
        return this.mRealGpsData;
    }

    public String getRealSnappedData() {
        return this.mRealSnappedData;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TelemetryMetrics{mRealGpsData=");
        sb.append(this.mRealGpsData);
        sb.append(",mFixedGpsData=");
        sb.append(this.mFixedGpsData);
        sb.append(",mExtrapolatedGpsData=");
        sb.append(this.mExtrapolatedGpsData);
        sb.append(",mRealSnappedData=");
        sb.append(this.mRealSnappedData);
        sb.append(",mExtrapolatedSnappedData=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mExtrapolatedSnappedData, VectorFormat.DEFAULT_SUFFIX);
    }
}
