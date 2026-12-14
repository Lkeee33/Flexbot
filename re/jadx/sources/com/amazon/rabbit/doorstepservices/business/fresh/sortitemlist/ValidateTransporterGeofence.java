package com.amazon.rabbit.doorstepservices.business.fresh.sortitemlist;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SortItemListTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0004\b\u0010\u0010\u000bJ$\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/fresh/sortitemlist/ValidateTransporterGeofence;", "", "isInsideGeofence", "", "distanceFromCenter", "", "<init>", "(ZLjava/lang/Float;)V", "isInsideGeofence$RabbitAndroidDoorStepServices_release", "()Z", "getDistanceFromCenter$RabbitAndroidDoorStepServices_release", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component1$RabbitAndroidDoorStepServices_release", "component2", "component2$RabbitAndroidDoorStepServices_release", "copy", "(ZLjava/lang/Float;)Lcom/amazon/rabbit/doorstepservices/business/fresh/sortitemlist/ValidateTransporterGeofence;", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidateTransporterGeofence {
    private final Float distanceFromCenter;
    private final boolean isInsideGeofence;

    public ValidateTransporterGeofence(boolean z2, Float f2) {
        this.isInsideGeofence = z2;
        this.distanceFromCenter = f2;
    }

    public /* synthetic */ ValidateTransporterGeofence(boolean z2, Float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? null : f2);
    }

    public static /* synthetic */ ValidateTransporterGeofence copy$default(ValidateTransporterGeofence validateTransporterGeofence, boolean z2, Float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = validateTransporterGeofence.isInsideGeofence;
        }
        if ((i2 & 2) != 0) {
            f2 = validateTransporterGeofence.distanceFromCenter;
        }
        return validateTransporterGeofence.copy(z2, f2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final boolean getIsInsideGeofence() {
        return this.isInsideGeofence;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final Float getDistanceFromCenter() {
        return this.distanceFromCenter;
    }

    public final ValidateTransporterGeofence copy(boolean isInsideGeofence, Float distanceFromCenter) {
        return new ValidateTransporterGeofence(isInsideGeofence, distanceFromCenter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateTransporterGeofence)) {
            return false;
        }
        ValidateTransporterGeofence validateTransporterGeofence = (ValidateTransporterGeofence) other;
        return this.isInsideGeofence == validateTransporterGeofence.isInsideGeofence && Intrinsics.areEqual((Object) this.distanceFromCenter, (Object) validateTransporterGeofence.distanceFromCenter);
    }

    public final Float getDistanceFromCenter$RabbitAndroidDoorStepServices_release() {
        return this.distanceFromCenter;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isInsideGeofence) * 31;
        Float f2 = this.distanceFromCenter;
        return iHashCode + (f2 == null ? 0 : f2.hashCode());
    }

    public final boolean isInsideGeofence$RabbitAndroidDoorStepServices_release() {
        return this.isInsideGeofence;
    }

    public String toString() {
        return "ValidateTransporterGeofence(isInsideGeofence=" + this.isInsideGeofence + ", distanceFromCenter=" + this.distanceFromCenter + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
