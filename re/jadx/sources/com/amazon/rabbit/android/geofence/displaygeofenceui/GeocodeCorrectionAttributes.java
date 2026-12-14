package com.amazon.rabbit.android.geofence.displaygeofenceui;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayGeofenceUiContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b\f\u0010\bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b\u000e\u0010\bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/geofence/displaygeofenceui/GeocodeCorrectionAttributes;", "", "latitude", "", "longitude", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "getLatitude$RabbitAndroidStandardDelivery_release", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude$RabbitAndroidStandardDelivery_release", "component1", "component1$RabbitAndroidStandardDelivery_release", "component2", "component2$RabbitAndroidStandardDelivery_release", "copy", "(Ljava/lang/Double;Ljava/lang/Double;)Lcom/amazon/rabbit/android/geofence/displaygeofenceui/GeocodeCorrectionAttributes;", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeocodeCorrectionAttributes {
    private final Double latitude;
    private final Double longitude;

    public GeocodeCorrectionAttributes(Double d2, Double d3) {
        this.latitude = d2;
        this.longitude = d3;
    }

    public static /* synthetic */ GeocodeCorrectionAttributes copy$default(GeocodeCorrectionAttributes geocodeCorrectionAttributes, Double d2, Double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = geocodeCorrectionAttributes.latitude;
        }
        if ((i2 & 2) != 0) {
            d3 = geocodeCorrectionAttributes.longitude;
        }
        return geocodeCorrectionAttributes.copy(d2, d3);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    public final GeocodeCorrectionAttributes copy(Double latitude, Double longitude) {
        return new GeocodeCorrectionAttributes(latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeocodeCorrectionAttributes)) {
            return false;
        }
        GeocodeCorrectionAttributes geocodeCorrectionAttributes = (GeocodeCorrectionAttributes) other;
        return Intrinsics.areEqual((Object) this.latitude, (Object) geocodeCorrectionAttributes.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) geocodeCorrectionAttributes.longitude);
    }

    public final Double getLatitude$RabbitAndroidStandardDelivery_release() {
        return this.latitude;
    }

    public final Double getLongitude$RabbitAndroidStandardDelivery_release() {
        return this.longitude;
    }

    public int hashCode() {
        Double d2 = this.latitude;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.longitude;
        return iHashCode + (d3 != null ? d3.hashCode() : 0);
    }

    public String toString() {
        return "GeocodeCorrectionAttributes(latitude=" + this.latitude + ", longitude=" + this.longitude + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
