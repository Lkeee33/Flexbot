package com.amazon.rabbit.android.securedelivery.validategeofence;

import com.amazon.rabbit.android.adaptiveguardrails.context.GeofenceHardblockGuardrailContext;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidateGeofenceTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0004\b\u0010\u0010\u000bJ$\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/validategeofence/ValidateGeofenceResult;", "", "isInsideGeofence", "", GeofenceHardblockGuardrailContext.DISTANCE_TO_CENTER, "", "<init>", "(ZLjava/lang/Float;)V", "isInsideGeofence$RabbitAndroidSecureDelivery_release", "()Z", "getDistanceToCenter$RabbitAndroidSecureDelivery_release", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "(ZLjava/lang/Float;)Lcom/amazon/rabbit/android/securedelivery/validategeofence/ValidateGeofenceResult;", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidateGeofenceResult {
    private final Float distanceToCenter;
    private final boolean isInsideGeofence;

    public ValidateGeofenceResult(boolean z2, Float f2) {
        this.isInsideGeofence = z2;
        this.distanceToCenter = f2;
    }

    public /* synthetic */ ValidateGeofenceResult(boolean z2, Float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? null : f2);
    }

    public static /* synthetic */ ValidateGeofenceResult copy$default(ValidateGeofenceResult validateGeofenceResult, boolean z2, Float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = validateGeofenceResult.isInsideGeofence;
        }
        if ((i2 & 2) != 0) {
            f2 = validateGeofenceResult.distanceToCenter;
        }
        return validateGeofenceResult.copy(z2, f2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final boolean getIsInsideGeofence() {
        return this.isInsideGeofence;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final Float getDistanceToCenter() {
        return this.distanceToCenter;
    }

    public final ValidateGeofenceResult copy(boolean isInsideGeofence, Float distanceToCenter) {
        return new ValidateGeofenceResult(isInsideGeofence, distanceToCenter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateGeofenceResult)) {
            return false;
        }
        ValidateGeofenceResult validateGeofenceResult = (ValidateGeofenceResult) other;
        return this.isInsideGeofence == validateGeofenceResult.isInsideGeofence && Intrinsics.areEqual((Object) this.distanceToCenter, (Object) validateGeofenceResult.distanceToCenter);
    }

    public final Float getDistanceToCenter$RabbitAndroidSecureDelivery_release() {
        return this.distanceToCenter;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isInsideGeofence) * 31;
        Float f2 = this.distanceToCenter;
        return iHashCode + (f2 == null ? 0 : f2.hashCode());
    }

    public final boolean isInsideGeofence$RabbitAndroidSecureDelivery_release() {
        return this.isInsideGeofence;
    }

    public String toString() {
        return "ValidateGeofenceResult(isInsideGeofence=" + this.isInsideGeofence + ", distanceToCenter=" + this.distanceToCenter + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
