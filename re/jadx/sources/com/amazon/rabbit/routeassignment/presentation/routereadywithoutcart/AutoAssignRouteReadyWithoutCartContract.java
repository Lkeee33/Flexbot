package com.amazon.rabbit.routeassignment.presentation.routereadywithoutcart;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoAssignRouteReadyWithoutCartContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithoutcart/AutoAssignRouteReadyWithoutCartContract;", "", "stagingLocation", "", "shouldTravelForPickup", "", "<init>", "(Ljava/lang/String;Z)V", "getStagingLocation", "()Ljava/lang/String;", "getShouldTravelForPickup", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AutoAssignRouteReadyWithoutCartContract {
    public static final int $stable = 0;
    private final boolean shouldTravelForPickup;
    private final String stagingLocation;

    /* JADX WARN: Multi-variable type inference failed */
    public AutoAssignRouteReadyWithoutCartContract() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public AutoAssignRouteReadyWithoutCartContract(String str, boolean z2) {
        this.stagingLocation = str;
        this.shouldTravelForPickup = z2;
    }

    public /* synthetic */ AutoAssignRouteReadyWithoutCartContract(String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? false : z2);
    }

    public static /* synthetic */ AutoAssignRouteReadyWithoutCartContract copy$default(AutoAssignRouteReadyWithoutCartContract autoAssignRouteReadyWithoutCartContract, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = autoAssignRouteReadyWithoutCartContract.stagingLocation;
        }
        if ((i2 & 2) != 0) {
            z2 = autoAssignRouteReadyWithoutCartContract.shouldTravelForPickup;
        }
        return autoAssignRouteReadyWithoutCartContract.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStagingLocation() {
        return this.stagingLocation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShouldTravelForPickup() {
        return this.shouldTravelForPickup;
    }

    public final AutoAssignRouteReadyWithoutCartContract copy(String stagingLocation, boolean shouldTravelForPickup) {
        return new AutoAssignRouteReadyWithoutCartContract(stagingLocation, shouldTravelForPickup);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoAssignRouteReadyWithoutCartContract)) {
            return false;
        }
        AutoAssignRouteReadyWithoutCartContract autoAssignRouteReadyWithoutCartContract = (AutoAssignRouteReadyWithoutCartContract) other;
        return Intrinsics.areEqual(this.stagingLocation, autoAssignRouteReadyWithoutCartContract.stagingLocation) && this.shouldTravelForPickup == autoAssignRouteReadyWithoutCartContract.shouldTravelForPickup;
    }

    public final boolean getShouldTravelForPickup() {
        return this.shouldTravelForPickup;
    }

    public final String getStagingLocation() {
        return this.stagingLocation;
    }

    public int hashCode() {
        String str = this.stagingLocation;
        return Boolean.hashCode(this.shouldTravelForPickup) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("AutoAssignRouteReadyWithoutCartContract(stagingLocation=", this.stagingLocation, ", shouldTravelForPickup=", CrashDetailKeys.CLOSED_PARENTHESIS, this.shouldTravelForPickup);
    }
}
