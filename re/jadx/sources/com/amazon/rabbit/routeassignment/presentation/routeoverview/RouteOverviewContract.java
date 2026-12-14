package com.amazon.rabbit.routeassignment.presentation.routeoverview;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteOverviewContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routeoverview/RouteOverviewContract;", "", "stagingLocation", "", "routeNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStagingLocation", "()Ljava/lang/String;", "getRouteNumber", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteOverviewContract {
    public static final int $stable = 0;
    private final String routeNumber;
    private final String stagingLocation;

    public RouteOverviewContract(String stagingLocation, String routeNumber) {
        Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
        Intrinsics.checkNotNullParameter(routeNumber, "routeNumber");
        this.stagingLocation = stagingLocation;
        this.routeNumber = routeNumber;
    }

    public static /* synthetic */ RouteOverviewContract copy$default(RouteOverviewContract routeOverviewContract, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = routeOverviewContract.stagingLocation;
        }
        if ((i2 & 2) != 0) {
            str2 = routeOverviewContract.routeNumber;
        }
        return routeOverviewContract.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStagingLocation() {
        return this.stagingLocation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRouteNumber() {
        return this.routeNumber;
    }

    public final RouteOverviewContract copy(String stagingLocation, String routeNumber) {
        Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
        Intrinsics.checkNotNullParameter(routeNumber, "routeNumber");
        return new RouteOverviewContract(stagingLocation, routeNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteOverviewContract)) {
            return false;
        }
        RouteOverviewContract routeOverviewContract = (RouteOverviewContract) other;
        return Intrinsics.areEqual(this.stagingLocation, routeOverviewContract.stagingLocation) && Intrinsics.areEqual(this.routeNumber, routeOverviewContract.routeNumber);
    }

    public final String getRouteNumber() {
        return this.routeNumber;
    }

    public final String getStagingLocation() {
        return this.stagingLocation;
    }

    public int hashCode() {
        return this.routeNumber.hashCode() + (this.stagingLocation.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("RouteOverviewContract(stagingLocation=", this.stagingLocation, ", routeNumber=", this.routeNumber, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
