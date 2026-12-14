package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class LowClearancePathDiag {
    final LowClearancePathDiagCoraltype mCoralType;
    final ErrorLevel mLevel;
    final String mMessage;
    final ArrayList<Long> mSegmentIds;
    final LowClearancePathDiagType mType;
    final double mVehicleHeightMeters;

    public LowClearancePathDiag(ArrayList<Long> arrayList, double d2, LowClearancePathDiagType lowClearancePathDiagType, LowClearancePathDiagCoraltype lowClearancePathDiagCoraltype, ErrorLevel errorLevel, String str) {
        this.mSegmentIds = arrayList;
        this.mVehicleHeightMeters = d2;
        this.mType = lowClearancePathDiagType;
        this.mCoralType = lowClearancePathDiagCoraltype;
        this.mLevel = errorLevel;
        this.mMessage = str;
    }

    public LowClearancePathDiagCoraltype getCoralType() {
        return this.mCoralType;
    }

    public ErrorLevel getLevel() {
        return this.mLevel;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public ArrayList<Long> getSegmentIds() {
        return this.mSegmentIds;
    }

    public LowClearancePathDiagType getType() {
        return this.mType;
    }

    public double getVehicleHeightMeters() {
        return this.mVehicleHeightMeters;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LowClearancePathDiag{mSegmentIds=");
        sb.append(this.mSegmentIds);
        sb.append(",mVehicleHeightMeters=");
        sb.append(this.mVehicleHeightMeters);
        sb.append(",mType=");
        sb.append(this.mType);
        sb.append(",mCoralType=");
        sb.append(this.mCoralType);
        sb.append(",mLevel=");
        sb.append(this.mLevel);
        sb.append(",mMessage=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mMessage, VectorFormat.DEFAULT_SUFFIX);
    }
}
