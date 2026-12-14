package com.iloq.lock.communication.sdk.api.data;

import android.location.Location;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes15.dex */
public final class LocationResult {
    public static final Companion Companion = new Companion(0);
    private static final SimpleDateFormat e1;
    public final Double accuracyRadiusMeters;
    public final Double latitude;
    public final LocationInfo locationInfo;
    public final String locationTimeUTC;
    public final Double longitude;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/iloq/lock/communication/sdk/api/data/LocationResult$Companion;", "", "<init>", "()V", "Ljava/text/SimpleDateFormat;", "e1", "Ljava/text/SimpleDateFormat;", "getNfcDeviceType"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static LocationResult create$default(Companion companion, LocationInfo locationInfo, Location location, int i2, Object obj) {
            BigDecimal scale;
            BigDecimal scale2;
            Double dValueOf = null;
            if ((i2 & 2) != 0) {
                location = null;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(locationInfo, "");
            Double dValueOf2 = (location == null || (scale2 = new BigDecimal(String.valueOf(location.getLongitude())).setScale(15, RoundingMode.UP)) == null) ? null : Double.valueOf(scale2.doubleValue());
            Double dValueOf3 = (location == null || (scale = new BigDecimal(String.valueOf(location.getLatitude())).setScale(15, RoundingMode.UP)) == null) ? null : Double.valueOf(scale.doubleValue());
            String str = location != null ? LocationResult.e1.format(new Date(location.getTime())) : null;
            if (location != null && location.hasAccuracy()) {
                dValueOf = Double.valueOf(new BigDecimal(String.valueOf(location.getAccuracy())).setScale(3, RoundingMode.UP).doubleValue());
            }
            return new LocationResult(locationInfo, dValueOf2, dValueOf3, str, dValueOf);
        }
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        e1 = simpleDateFormat;
    }

    public LocationResult(LocationInfo locationInfo, Double d2, Double d3, String str, Double d4) {
        Intrinsics.checkNotNullParameter(locationInfo, "");
        this.locationInfo = locationInfo;
        this.longitude = d2;
        this.latitude = d3;
        this.locationTimeUTC = str;
        this.accuracyRadiusMeters = d4;
    }

    public static LocationResult copy$default(LocationResult locationResult, LocationInfo locationInfo, Double d2, Double d3, String str, Double d4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            locationInfo = locationResult.locationInfo;
        }
        if ((i2 & 2) != 0) {
            d2 = locationResult.longitude;
        }
        if ((i2 & 4) != 0) {
            d3 = locationResult.latitude;
        }
        if ((i2 & 8) != 0) {
            str = locationResult.locationTimeUTC;
        }
        if ((i2 & 16) != 0) {
            d4 = locationResult.accuracyRadiusMeters;
        }
        Double d5 = d4;
        locationResult.getClass();
        Intrinsics.checkNotNullParameter(locationInfo, "");
        Double d6 = d3;
        return new LocationResult(locationInfo, d2, d6, str, d5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        return this.locationInfo == locationResult.locationInfo && Intrinsics.areEqual((Object) this.longitude, (Object) locationResult.longitude) && Intrinsics.areEqual((Object) this.latitude, (Object) locationResult.latitude) && Intrinsics.areEqual(this.locationTimeUTC, locationResult.locationTimeUTC) && Intrinsics.areEqual((Object) this.accuracyRadiusMeters, (Object) locationResult.accuracyRadiusMeters);
    }

    public final int hashCode() {
        int iHashCode = this.locationInfo.hashCode() * 31;
        Double d2 = this.longitude;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.latitude;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str = this.locationTimeUTC;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Double d4 = this.accuracyRadiusMeters;
        return iHashCode4 + (d4 != null ? d4.hashCode() : 0);
    }

    public final String toString() {
        return "LocationResult(locationInfo=" + this.locationInfo + ", longitude=" + this.longitude + ", latitude=" + this.latitude + ", locationTimeUTC=" + this.locationTimeUTC + ", accuracyRadiusMeters=" + this.accuracyRadiusMeters + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
