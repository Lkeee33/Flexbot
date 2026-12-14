package com.withpersona.sdk2.inquiry.shared.inquiry_session;

import android.location.Location;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GpsData.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class GpsData {
    public final Location location;
    public final GpsPrecisionAuthorization precision;

    public GpsData(Location location, GpsPrecisionAuthorization precision) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(precision, "precision");
        this.location = location;
        this.precision = precision;
    }

    public static GpsData copy$default(GpsData gpsData, Location location, GpsPrecisionAuthorization precision, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            location = gpsData.location;
        }
        if ((i2 & 2) != 0) {
            precision = gpsData.precision;
        }
        gpsData.getClass();
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(precision, "precision");
        return new GpsData(location, precision);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GpsData)) {
            return false;
        }
        GpsData gpsData = (GpsData) obj;
        return Intrinsics.areEqual(this.location, gpsData.location) && this.precision == gpsData.precision;
    }

    public final int hashCode() {
        return this.precision.hashCode() + (this.location.hashCode() * 31);
    }

    public final String toString() {
        return "GpsData(location=" + this.location + ", precision=" + this.precision + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
