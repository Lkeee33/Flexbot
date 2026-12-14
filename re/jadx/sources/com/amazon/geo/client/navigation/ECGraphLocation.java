package com.amazon.geo.client.navigation;

import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.error.ErrorCode;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECGraphLocation {
    final long mArcId;
    final double mArcOffset;
    final String mSideOfStreet;
    final Boolean mUTurnAlongArcRestricted;

    public ECGraphLocation(long j2, double d2, String str, Boolean bool) {
        this.mArcId = j2;
        this.mArcOffset = d2;
        this.mSideOfStreet = str;
        this.mUTurnAlongArcRestricted = bool;
    }

    public boolean equals(Object obj) {
        String str;
        if (!(obj instanceof ECGraphLocation)) {
            return false;
        }
        ECGraphLocation eCGraphLocation = (ECGraphLocation) obj;
        if (this.mArcId == eCGraphLocation.mArcId && this.mArcOffset == eCGraphLocation.mArcOffset && (((str = this.mSideOfStreet) == null && eCGraphLocation.mSideOfStreet == null) || (str != null && str.equals(eCGraphLocation.mSideOfStreet)))) {
            Boolean bool = this.mUTurnAlongArcRestricted;
            if (bool == null && eCGraphLocation.mUTurnAlongArcRestricted == null) {
                return true;
            }
            if (bool != null && bool.equals(eCGraphLocation.mUTurnAlongArcRestricted)) {
                return true;
            }
        }
        return false;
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

    public int hashCode() {
        long j2 = this.mArcId;
        int iDoubleToLongBits = (((ErrorCode.SYNC_EES + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.mArcOffset) ^ (Double.doubleToLongBits(this.mArcOffset) >>> 32)))) * 31;
        String str = this.mSideOfStreet;
        int iHashCode = (iDoubleToLongBits + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.mUTurnAlongArcRestricted;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ECGraphLocation{mArcId=");
        sb.append(this.mArcId);
        sb.append(",mArcOffset=");
        sb.append(this.mArcOffset);
        sb.append(",mSideOfStreet=");
        sb.append(this.mSideOfStreet);
        sb.append(",mUTurnAlongArcRestricted=");
        return IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(sb, this.mUTurnAlongArcRestricted, VectorFormat.DEFAULT_SUFFIX);
    }
}
