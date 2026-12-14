package com.amazon.rabbit.android.attended.delivery.getfeatureflags;

import com.amazon.rabbit.android.delivery.getfeatureflags.GeofenceFeatureFlags;
import com.amazon.rabbit.android.delivery.getfeatureflags.ReasonSelectionFeatureFlags;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetFeatureFlagsTask.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/attended/delivery/getfeatureflags/GetFeatureFlagsOutput;", "", "geofenceFeatureFlags", "Lcom/amazon/rabbit/android/delivery/getfeatureflags/GeofenceFeatureFlags;", "reasonSelectionFeatureFlags", "Lcom/amazon/rabbit/android/delivery/getfeatureflags/ReasonSelectionFeatureFlags;", "attendedDeliveryFeatureFlags", "Lcom/amazon/rabbit/android/attended/delivery/getfeatureflags/AttendedDeliveryFeatureFlags;", "pinVerificationFeatureFlags", "Lcom/amazon/rabbit/android/attended/delivery/getfeatureflags/PINVerificationFeatureFlags;", "<init>", "(Lcom/amazon/rabbit/android/delivery/getfeatureflags/GeofenceFeatureFlags;Lcom/amazon/rabbit/android/delivery/getfeatureflags/ReasonSelectionFeatureFlags;Lcom/amazon/rabbit/android/attended/delivery/getfeatureflags/AttendedDeliveryFeatureFlags;Lcom/amazon/rabbit/android/attended/delivery/getfeatureflags/PINVerificationFeatureFlags;)V", "getGeofenceFeatureFlags", "()Lcom/amazon/rabbit/android/delivery/getfeatureflags/GeofenceFeatureFlags;", "getReasonSelectionFeatureFlags", "()Lcom/amazon/rabbit/android/delivery/getfeatureflags/ReasonSelectionFeatureFlags;", "getAttendedDeliveryFeatureFlags", "()Lcom/amazon/rabbit/android/attended/delivery/getfeatureflags/AttendedDeliveryFeatureFlags;", "getPinVerificationFeatureFlags", "()Lcom/amazon/rabbit/android/attended/delivery/getfeatureflags/PINVerificationFeatureFlags;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAttendedDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetFeatureFlagsOutput {
    private final AttendedDeliveryFeatureFlags attendedDeliveryFeatureFlags;
    private final GeofenceFeatureFlags geofenceFeatureFlags;
    private final PINVerificationFeatureFlags pinVerificationFeatureFlags;
    private final ReasonSelectionFeatureFlags reasonSelectionFeatureFlags;

    public GetFeatureFlagsOutput(GeofenceFeatureFlags geofenceFeatureFlags, ReasonSelectionFeatureFlags reasonSelectionFeatureFlags, AttendedDeliveryFeatureFlags attendedDeliveryFeatureFlags, PINVerificationFeatureFlags pinVerificationFeatureFlags) {
        Intrinsics.checkNotNullParameter(geofenceFeatureFlags, "geofenceFeatureFlags");
        Intrinsics.checkNotNullParameter(reasonSelectionFeatureFlags, "reasonSelectionFeatureFlags");
        Intrinsics.checkNotNullParameter(attendedDeliveryFeatureFlags, "attendedDeliveryFeatureFlags");
        Intrinsics.checkNotNullParameter(pinVerificationFeatureFlags, "pinVerificationFeatureFlags");
        this.geofenceFeatureFlags = geofenceFeatureFlags;
        this.reasonSelectionFeatureFlags = reasonSelectionFeatureFlags;
        this.attendedDeliveryFeatureFlags = attendedDeliveryFeatureFlags;
        this.pinVerificationFeatureFlags = pinVerificationFeatureFlags;
    }

    public static /* synthetic */ GetFeatureFlagsOutput copy$default(GetFeatureFlagsOutput getFeatureFlagsOutput, GeofenceFeatureFlags geofenceFeatureFlags, ReasonSelectionFeatureFlags reasonSelectionFeatureFlags, AttendedDeliveryFeatureFlags attendedDeliveryFeatureFlags, PINVerificationFeatureFlags pINVerificationFeatureFlags, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            geofenceFeatureFlags = getFeatureFlagsOutput.geofenceFeatureFlags;
        }
        if ((i2 & 2) != 0) {
            reasonSelectionFeatureFlags = getFeatureFlagsOutput.reasonSelectionFeatureFlags;
        }
        if ((i2 & 4) != 0) {
            attendedDeliveryFeatureFlags = getFeatureFlagsOutput.attendedDeliveryFeatureFlags;
        }
        if ((i2 & 8) != 0) {
            pINVerificationFeatureFlags = getFeatureFlagsOutput.pinVerificationFeatureFlags;
        }
        return getFeatureFlagsOutput.copy(geofenceFeatureFlags, reasonSelectionFeatureFlags, attendedDeliveryFeatureFlags, pINVerificationFeatureFlags);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GeofenceFeatureFlags getGeofenceFeatureFlags() {
        return this.geofenceFeatureFlags;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReasonSelectionFeatureFlags getReasonSelectionFeatureFlags() {
        return this.reasonSelectionFeatureFlags;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AttendedDeliveryFeatureFlags getAttendedDeliveryFeatureFlags() {
        return this.attendedDeliveryFeatureFlags;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PINVerificationFeatureFlags getPinVerificationFeatureFlags() {
        return this.pinVerificationFeatureFlags;
    }

    public final GetFeatureFlagsOutput copy(GeofenceFeatureFlags geofenceFeatureFlags, ReasonSelectionFeatureFlags reasonSelectionFeatureFlags, AttendedDeliveryFeatureFlags attendedDeliveryFeatureFlags, PINVerificationFeatureFlags pinVerificationFeatureFlags) {
        Intrinsics.checkNotNullParameter(geofenceFeatureFlags, "geofenceFeatureFlags");
        Intrinsics.checkNotNullParameter(reasonSelectionFeatureFlags, "reasonSelectionFeatureFlags");
        Intrinsics.checkNotNullParameter(attendedDeliveryFeatureFlags, "attendedDeliveryFeatureFlags");
        Intrinsics.checkNotNullParameter(pinVerificationFeatureFlags, "pinVerificationFeatureFlags");
        return new GetFeatureFlagsOutput(geofenceFeatureFlags, reasonSelectionFeatureFlags, attendedDeliveryFeatureFlags, pinVerificationFeatureFlags);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetFeatureFlagsOutput)) {
            return false;
        }
        GetFeatureFlagsOutput getFeatureFlagsOutput = (GetFeatureFlagsOutput) other;
        return Intrinsics.areEqual(this.geofenceFeatureFlags, getFeatureFlagsOutput.geofenceFeatureFlags) && Intrinsics.areEqual(this.reasonSelectionFeatureFlags, getFeatureFlagsOutput.reasonSelectionFeatureFlags) && Intrinsics.areEqual(this.attendedDeliveryFeatureFlags, getFeatureFlagsOutput.attendedDeliveryFeatureFlags) && Intrinsics.areEqual(this.pinVerificationFeatureFlags, getFeatureFlagsOutput.pinVerificationFeatureFlags);
    }

    public final AttendedDeliveryFeatureFlags getAttendedDeliveryFeatureFlags() {
        return this.attendedDeliveryFeatureFlags;
    }

    public final GeofenceFeatureFlags getGeofenceFeatureFlags() {
        return this.geofenceFeatureFlags;
    }

    public final PINVerificationFeatureFlags getPinVerificationFeatureFlags() {
        return this.pinVerificationFeatureFlags;
    }

    public final ReasonSelectionFeatureFlags getReasonSelectionFeatureFlags() {
        return this.reasonSelectionFeatureFlags;
    }

    public int hashCode() {
        return this.pinVerificationFeatureFlags.hashCode() + ((this.attendedDeliveryFeatureFlags.hashCode() + ((this.reasonSelectionFeatureFlags.hashCode() + (this.geofenceFeatureFlags.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "GetFeatureFlagsOutput(geofenceFeatureFlags=" + this.geofenceFeatureFlags + ", reasonSelectionFeatureFlags=" + this.reasonSelectionFeatureFlags + ", attendedDeliveryFeatureFlags=" + this.attendedDeliveryFeatureFlags + ", pinVerificationFeatureFlags=" + this.pinVerificationFeatureFlags + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
