package com.amazon.rabbit.android.forwardnode.presentation.routeassignment;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchRouteAssignmentContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentContract;", "", "routeId", "", "inputType", "resources", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentResources;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentResources;)V", "getRouteId", "()Ljava/lang/String;", "getInputType", "getResources", "()Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentResources;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchRouteAssignmentContract {
    private final String inputType;
    private final FetchRouteAssignmentResources resources;
    private final String routeId;

    public FetchRouteAssignmentContract(String routeId, String str, FetchRouteAssignmentResources resources) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.routeId = routeId;
        this.inputType = str;
        this.resources = resources;
    }

    public /* synthetic */ FetchRouteAssignmentContract(String str, String str2, FetchRouteAssignmentResources fetchRouteAssignmentResources, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, fetchRouteAssignmentResources);
    }

    public static /* synthetic */ FetchRouteAssignmentContract copy$default(FetchRouteAssignmentContract fetchRouteAssignmentContract, String str, String str2, FetchRouteAssignmentResources fetchRouteAssignmentResources, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fetchRouteAssignmentContract.routeId;
        }
        if ((i2 & 2) != 0) {
            str2 = fetchRouteAssignmentContract.inputType;
        }
        if ((i2 & 4) != 0) {
            fetchRouteAssignmentResources = fetchRouteAssignmentContract.resources;
        }
        return fetchRouteAssignmentContract.copy(str, str2, fetchRouteAssignmentResources);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInputType() {
        return this.inputType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FetchRouteAssignmentResources getResources() {
        return this.resources;
    }

    public final FetchRouteAssignmentContract copy(String routeId, String inputType, FetchRouteAssignmentResources resources) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new FetchRouteAssignmentContract(routeId, inputType, resources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchRouteAssignmentContract)) {
            return false;
        }
        FetchRouteAssignmentContract fetchRouteAssignmentContract = (FetchRouteAssignmentContract) other;
        return Intrinsics.areEqual(this.routeId, fetchRouteAssignmentContract.routeId) && Intrinsics.areEqual(this.inputType, fetchRouteAssignmentContract.inputType) && Intrinsics.areEqual(this.resources, fetchRouteAssignmentContract.resources);
    }

    public final String getInputType() {
        return this.inputType;
    }

    public final FetchRouteAssignmentResources getResources() {
        return this.resources;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public int hashCode() {
        int iHashCode = this.routeId.hashCode() * 31;
        String str = this.inputType;
        return this.resources.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.routeId;
        String str2 = this.inputType;
        FetchRouteAssignmentResources fetchRouteAssignmentResources = this.resources;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("FetchRouteAssignmentContract(routeId=", str, ", inputType=", str2, ", resources=");
        sbM.append(fetchRouteAssignmentResources);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
