package com.amazon.rabbit.routeassignment.presentation.routereadywithcart;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoAssignRouteReadyWithCartContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartContract;", "", "carts", "", "shouldTravelForPickup", "", "<init>", "(Ljava/lang/String;Z)V", "getCarts$RabbitRouteAssignment_Kotlin_release", "()Ljava/lang/String;", "getShouldTravelForPickup$RabbitRouteAssignment_Kotlin_release", "()Z", "component1", "component1$RabbitRouteAssignment_Kotlin_release", "component2", "component2$RabbitRouteAssignment_Kotlin_release", "copy", "equals", "other", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AutoAssignRouteReadyWithCartContract {
    public static final int $stable = 0;
    private final String carts;
    private final boolean shouldTravelForPickup;

    /* JADX WARN: Multi-variable type inference failed */
    public AutoAssignRouteReadyWithCartContract() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public AutoAssignRouteReadyWithCartContract(String carts, boolean z2) {
        Intrinsics.checkNotNullParameter(carts, "carts");
        this.carts = carts;
        this.shouldTravelForPickup = z2;
    }

    public /* synthetic */ AutoAssignRouteReadyWithCartContract(String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z2);
    }

    public static /* synthetic */ AutoAssignRouteReadyWithCartContract copy$default(AutoAssignRouteReadyWithCartContract autoAssignRouteReadyWithCartContract, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = autoAssignRouteReadyWithCartContract.carts;
        }
        if ((i2 & 2) != 0) {
            z2 = autoAssignRouteReadyWithCartContract.shouldTravelForPickup;
        }
        return autoAssignRouteReadyWithCartContract.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1$RabbitRouteAssignment_Kotlin_release, reason: from getter */
    public final String getCarts() {
        return this.carts;
    }

    /* JADX INFO: renamed from: component2$RabbitRouteAssignment_Kotlin_release, reason: from getter */
    public final boolean getShouldTravelForPickup() {
        return this.shouldTravelForPickup;
    }

    public final AutoAssignRouteReadyWithCartContract copy(String carts, boolean shouldTravelForPickup) {
        Intrinsics.checkNotNullParameter(carts, "carts");
        return new AutoAssignRouteReadyWithCartContract(carts, shouldTravelForPickup);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoAssignRouteReadyWithCartContract)) {
            return false;
        }
        AutoAssignRouteReadyWithCartContract autoAssignRouteReadyWithCartContract = (AutoAssignRouteReadyWithCartContract) other;
        return Intrinsics.areEqual(this.carts, autoAssignRouteReadyWithCartContract.carts) && this.shouldTravelForPickup == autoAssignRouteReadyWithCartContract.shouldTravelForPickup;
    }

    public final String getCarts$RabbitRouteAssignment_Kotlin_release() {
        return this.carts;
    }

    public final boolean getShouldTravelForPickup$RabbitRouteAssignment_Kotlin_release() {
        return this.shouldTravelForPickup;
    }

    public int hashCode() {
        return Boolean.hashCode(this.shouldTravelForPickup) + (this.carts.hashCode() * 31);
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("AutoAssignRouteReadyWithCartContract(carts=", this.carts, ", shouldTravelForPickup=", CrashDetailKeys.CLOSED_PARENTHESIS, this.shouldTravelForPickup);
    }
}
