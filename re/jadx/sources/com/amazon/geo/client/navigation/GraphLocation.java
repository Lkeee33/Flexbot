package com.amazon.geo.client.navigation;

import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class GraphLocation {
    final long mArcId;
    final double mArcOffset;
    final String mSideOfStreet;
    final Boolean mUTurnAlongArcRestricted;

    public GraphLocation(long j2, double d2, String str, Boolean bool) {
        this.mArcId = j2;
        this.mArcOffset = d2;
        this.mSideOfStreet = str;
        this.mUTurnAlongArcRestricted = bool;
    }

    public long getArcId() {
        return this.mArcId;
    }

    public double getArcOffset() {
        return this.mArcOffset;
    }

    public String getSideOfStreet() {
        return this.mSideOfStreet;
    }

    public Boolean getUTurnAlongArcRestricted() {
        return this.mUTurnAlongArcRestricted;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GraphLocation{mArcId=");
        sb.append(this.mArcId);
        sb.append(",mArcOffset=");
        sb.append(this.mArcOffset);
        sb.append(",mSideOfStreet=");
        sb.append(this.mSideOfStreet);
        sb.append(",mUTurnAlongArcRestricted=");
        return IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(sb, this.mUTurnAlongArcRestricted, VectorFormat.DEFAULT_SUFFIX);
    }
}
