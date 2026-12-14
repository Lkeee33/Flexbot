package com.amazon.rabbit.android.securedelivery.validategeofence;

import com.amazon.lastmile.itinerary.models.Geocode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidateGeofenceTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u000e\u001a\u00060\u0003j\u0002`\u0004HÀ\u0003¢\u0006\u0002\b\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÀ\u0003¢\u0006\u0004\b\u0011\u0010\fJ(\u0010\u0012\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/validategeofence/ValidateGeofenceTaskHandlerContract;", "", "geocode", "Lcom/amazon/lastmile/itinerary/models/Geocode;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Geocode;", "distanceThresholdInMeters", "", "<init>", "(Lcom/amazon/lastmile/itinerary/models/Geocode;Ljava/lang/Integer;)V", "getGeocode$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/lastmile/itinerary/models/Geocode;", "getDistanceThresholdInMeters$RabbitAndroidSecureDelivery_release", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "(Lcom/amazon/lastmile/itinerary/models/Geocode;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/securedelivery/validategeofence/ValidateGeofenceTaskHandlerContract;", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidateGeofenceTaskHandlerContract {
    private final Integer distanceThresholdInMeters;
    private final Geocode geocode;

    public ValidateGeofenceTaskHandlerContract(Geocode geocode, Integer num) {
        Intrinsics.checkNotNullParameter(geocode, "geocode");
        this.geocode = geocode;
        this.distanceThresholdInMeters = num;
    }

    public /* synthetic */ ValidateGeofenceTaskHandlerContract(Geocode geocode, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(geocode, (i2 & 2) != 0 ? null : num);
    }

    public static /* synthetic */ ValidateGeofenceTaskHandlerContract copy$default(ValidateGeofenceTaskHandlerContract validateGeofenceTaskHandlerContract, Geocode geocode, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            geocode = validateGeofenceTaskHandlerContract.geocode;
        }
        if ((i2 & 2) != 0) {
            num = validateGeofenceTaskHandlerContract.distanceThresholdInMeters;
        }
        return validateGeofenceTaskHandlerContract.copy(geocode, num);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final Geocode getGeocode() {
        return this.geocode;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final Integer getDistanceThresholdInMeters() {
        return this.distanceThresholdInMeters;
    }

    public final ValidateGeofenceTaskHandlerContract copy(Geocode geocode, Integer distanceThresholdInMeters) {
        Intrinsics.checkNotNullParameter(geocode, "geocode");
        return new ValidateGeofenceTaskHandlerContract(geocode, distanceThresholdInMeters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateGeofenceTaskHandlerContract)) {
            return false;
        }
        ValidateGeofenceTaskHandlerContract validateGeofenceTaskHandlerContract = (ValidateGeofenceTaskHandlerContract) other;
        return Intrinsics.areEqual(this.geocode, validateGeofenceTaskHandlerContract.geocode) && Intrinsics.areEqual(this.distanceThresholdInMeters, validateGeofenceTaskHandlerContract.distanceThresholdInMeters);
    }

    public final Integer getDistanceThresholdInMeters$RabbitAndroidSecureDelivery_release() {
        return this.distanceThresholdInMeters;
    }

    public final Geocode getGeocode$RabbitAndroidSecureDelivery_release() {
        return this.geocode;
    }

    public int hashCode() {
        int iHashCode = this.geocode.hashCode() * 31;
        Integer num = this.distanceThresholdInMeters;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ValidateGeofenceTaskHandlerContract(geocode=" + this.geocode + ", distanceThresholdInMeters=" + this.distanceThresholdInMeters + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
