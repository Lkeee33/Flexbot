package com.amazon.rabbit.android.geofence.bric.checkgeofenceenforcement.taskhandler;

import com.amazon.rabbit.android.geofence.experiments.GeofenceBlockType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckGeofenceEnforcementTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/geofence/bric/checkgeofenceenforcement/taskhandler/CheckGeofenceEnforcementTaskOutput;", "", "shouldEnforceGeofence", "", "geofenceBlockType", "Lcom/amazon/rabbit/android/geofence/experiments/GeofenceBlockType;", "<init>", "(ZLcom/amazon/rabbit/android/geofence/experiments/GeofenceBlockType;)V", "getShouldEnforceGeofence$RabbitAndroidGeofence_Kotlin_release", "()Z", "getGeofenceBlockType$RabbitAndroidGeofence_Kotlin_release", "()Lcom/amazon/rabbit/android/geofence/experiments/GeofenceBlockType;", "component1", "component1$RabbitAndroidGeofence_Kotlin_release", "component2", "component2$RabbitAndroidGeofence_Kotlin_release", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckGeofenceEnforcementTaskOutput {
    private final GeofenceBlockType geofenceBlockType;
    private final boolean shouldEnforceGeofence;

    public CheckGeofenceEnforcementTaskOutput(boolean z2, GeofenceBlockType geofenceBlockType) {
        Intrinsics.checkNotNullParameter(geofenceBlockType, "geofenceBlockType");
        this.shouldEnforceGeofence = z2;
        this.geofenceBlockType = geofenceBlockType;
    }

    public static /* synthetic */ CheckGeofenceEnforcementTaskOutput copy$default(CheckGeofenceEnforcementTaskOutput checkGeofenceEnforcementTaskOutput, boolean z2, GeofenceBlockType geofenceBlockType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = checkGeofenceEnforcementTaskOutput.shouldEnforceGeofence;
        }
        if ((i2 & 2) != 0) {
            geofenceBlockType = checkGeofenceEnforcementTaskOutput.geofenceBlockType;
        }
        return checkGeofenceEnforcementTaskOutput.copy(z2, geofenceBlockType);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidGeofence_Kotlin_release, reason: from getter */
    public final boolean getShouldEnforceGeofence() {
        return this.shouldEnforceGeofence;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidGeofence_Kotlin_release, reason: from getter */
    public final GeofenceBlockType getGeofenceBlockType() {
        return this.geofenceBlockType;
    }

    public final CheckGeofenceEnforcementTaskOutput copy(boolean shouldEnforceGeofence, GeofenceBlockType geofenceBlockType) {
        Intrinsics.checkNotNullParameter(geofenceBlockType, "geofenceBlockType");
        return new CheckGeofenceEnforcementTaskOutput(shouldEnforceGeofence, geofenceBlockType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckGeofenceEnforcementTaskOutput)) {
            return false;
        }
        CheckGeofenceEnforcementTaskOutput checkGeofenceEnforcementTaskOutput = (CheckGeofenceEnforcementTaskOutput) other;
        return this.shouldEnforceGeofence == checkGeofenceEnforcementTaskOutput.shouldEnforceGeofence && this.geofenceBlockType == checkGeofenceEnforcementTaskOutput.geofenceBlockType;
    }

    public final GeofenceBlockType getGeofenceBlockType$RabbitAndroidGeofence_Kotlin_release() {
        return this.geofenceBlockType;
    }

    public final boolean getShouldEnforceGeofence$RabbitAndroidGeofence_Kotlin_release() {
        return this.shouldEnforceGeofence;
    }

    public int hashCode() {
        return this.geofenceBlockType.hashCode() + (Boolean.hashCode(this.shouldEnforceGeofence) * 31);
    }

    public String toString() {
        return "CheckGeofenceEnforcementTaskOutput(shouldEnforceGeofence=" + this.shouldEnforceGeofence + ", geofenceBlockType=" + this.geofenceBlockType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
