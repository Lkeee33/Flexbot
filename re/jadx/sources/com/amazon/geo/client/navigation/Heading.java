package com.amazon.geo.client.navigation;

import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class Heading {
    final Float mHeadingAccuracy;
    final float mMagneticHeading;
    final Float mTrueHeading;

    public Heading(float f2, Float f3, Float f4) {
        this.mMagneticHeading = f2;
        this.mTrueHeading = f3;
        this.mHeadingAccuracy = f4;
    }

    public boolean equals(Object obj) {
        Float f2;
        if (!(obj instanceof Heading)) {
            return false;
        }
        Heading heading = (Heading) obj;
        if (this.mMagneticHeading == heading.mMagneticHeading && (((f2 = this.mTrueHeading) == null && heading.mTrueHeading == null) || (f2 != null && f2.equals(heading.mTrueHeading)))) {
            Float f3 = this.mHeadingAccuracy;
            if (f3 == null && heading.mHeadingAccuracy == null) {
                return true;
            }
            if (f3 != null && f3.equals(heading.mHeadingAccuracy)) {
                return true;
            }
        }
        return false;
    }

    public Float getHeadingAccuracy() {
        return this.mHeadingAccuracy;
    }

    public float getMagneticHeading() {
        return this.mMagneticHeading;
    }

    public Float getTrueHeading() {
        return this.mTrueHeading;
    }

    public int hashCode() {
        int iM = Format$$ExternalSyntheticOutline0.m(this.mMagneticHeading, ErrorCode.SYNC_EES, 31);
        Float f2 = this.mTrueHeading;
        int iHashCode = (iM + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.mHeadingAccuracy;
        return iHashCode + (f3 != null ? f3.hashCode() : 0);
    }

    public String toString() {
        return "Heading{mMagneticHeading=" + this.mMagneticHeading + ",mTrueHeading=" + this.mTrueHeading + ",mHeadingAccuracy=" + this.mHeadingAccuracy + VectorFormat.DEFAULT_SUFFIX;
    }
}
