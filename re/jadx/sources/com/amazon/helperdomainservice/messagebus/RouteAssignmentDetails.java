package com.amazon.helperdomainservice.messagebus;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteAssignmentDetails.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/RouteAssignmentDetails;", "", "routeOwner", "Lcom/amazon/helperdomainservice/messagebus/ProviderDetails;", "routePartners", "", "(Lcom/amazon/helperdomainservice/messagebus/ProviderDetails;Ljava/util/List;)V", "getRouteOwner", "()Lcom/amazon/helperdomainservice/messagebus/ProviderDetails;", "getRoutePartners", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class RouteAssignmentDetails {
    private final ProviderDetails routeOwner;
    private final List<ProviderDetails> routePartners;

    /* JADX WARN: Multi-variable type inference failed */
    public RouteAssignmentDetails() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RouteAssignmentDetails(ProviderDetails providerDetails) {
        this(providerDetails, null, 2, 0 == true ? 1 : 0);
    }

    public RouteAssignmentDetails(ProviderDetails providerDetails, List<ProviderDetails> list) {
        this.routeOwner = providerDetails;
        this.routePartners = list;
    }

    public /* synthetic */ RouteAssignmentDetails(ProviderDetails providerDetails, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : providerDetails, (i2 & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RouteAssignmentDetails copy$default(RouteAssignmentDetails routeAssignmentDetails, ProviderDetails providerDetails, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            providerDetails = routeAssignmentDetails.routeOwner;
        }
        if ((i2 & 2) != 0) {
            list = routeAssignmentDetails.routePartners;
        }
        return routeAssignmentDetails.copy(providerDetails, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProviderDetails getRouteOwner() {
        return this.routeOwner;
    }

    public final List<ProviderDetails> component2() {
        return this.routePartners;
    }

    public final RouteAssignmentDetails copy(ProviderDetails routeOwner, List<ProviderDetails> routePartners) {
        return new RouteAssignmentDetails(routeOwner, routePartners);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteAssignmentDetails)) {
            return false;
        }
        RouteAssignmentDetails routeAssignmentDetails = (RouteAssignmentDetails) other;
        return Intrinsics.areEqual(this.routeOwner, routeAssignmentDetails.routeOwner) && Intrinsics.areEqual(this.routePartners, routeAssignmentDetails.routePartners);
    }

    public final ProviderDetails getRouteOwner() {
        return this.routeOwner;
    }

    public final List<ProviderDetails> getRoutePartners() {
        return this.routePartners;
    }

    public int hashCode() {
        ProviderDetails providerDetails = this.routeOwner;
        int iHashCode = (providerDetails != null ? providerDetails.hashCode() : 0) * 31;
        List<ProviderDetails> list = this.routePartners;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RouteAssignmentDetails(routeOwner=");
        sb.append(this.routeOwner);
        sb.append(", routePartners=");
        return D$$ExternalSyntheticOutline0.m(sb, this.routePartners, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
