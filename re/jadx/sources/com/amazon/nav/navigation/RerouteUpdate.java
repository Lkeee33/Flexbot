package com.amazon.nav.navigation;

import com.amazon.nav.trip.TripResponseUtilizationStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RerouteUpdate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/nav/navigation/RerouteUpdate;", "", "rerouteUpdateType", "Lcom/amazon/nav/navigation/RerouteUpdateType;", "routeResponseUtilization", "Lcom/amazon/nav/trip/TripResponseUtilizationStatus;", "apiDataSource", "Lcom/amazon/nav/navigation/ApiDataSource;", "<init>", "(Lcom/amazon/nav/navigation/RerouteUpdateType;Lcom/amazon/nav/trip/TripResponseUtilizationStatus;Lcom/amazon/nav/navigation/ApiDataSource;)V", "getRerouteUpdateType", "()Lcom/amazon/nav/navigation/RerouteUpdateType;", "getRouteResponseUtilization", "()Lcom/amazon/nav/trip/TripResponseUtilizationStatus;", "getApiDataSource", "()Lcom/amazon/nav/navigation/ApiDataSource;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RerouteUpdate {
    private final ApiDataSource apiDataSource;
    private final RerouteUpdateType rerouteUpdateType;
    private final TripResponseUtilizationStatus routeResponseUtilization;

    public RerouteUpdate(RerouteUpdateType rerouteUpdateType, TripResponseUtilizationStatus tripResponseUtilizationStatus, ApiDataSource apiDataSource) {
        Intrinsics.checkNotNullParameter(rerouteUpdateType, "rerouteUpdateType");
        this.rerouteUpdateType = rerouteUpdateType;
        this.routeResponseUtilization = tripResponseUtilizationStatus;
        this.apiDataSource = apiDataSource;
    }

    public static /* synthetic */ RerouteUpdate copy$default(RerouteUpdate rerouteUpdate, RerouteUpdateType rerouteUpdateType, TripResponseUtilizationStatus tripResponseUtilizationStatus, ApiDataSource apiDataSource, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rerouteUpdateType = rerouteUpdate.rerouteUpdateType;
        }
        if ((i2 & 2) != 0) {
            tripResponseUtilizationStatus = rerouteUpdate.routeResponseUtilization;
        }
        if ((i2 & 4) != 0) {
            apiDataSource = rerouteUpdate.apiDataSource;
        }
        return rerouteUpdate.copy(rerouteUpdateType, tripResponseUtilizationStatus, apiDataSource);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RerouteUpdateType getRerouteUpdateType() {
        return this.rerouteUpdateType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TripResponseUtilizationStatus getRouteResponseUtilization() {
        return this.routeResponseUtilization;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ApiDataSource getApiDataSource() {
        return this.apiDataSource;
    }

    public final RerouteUpdate copy(RerouteUpdateType rerouteUpdateType, TripResponseUtilizationStatus routeResponseUtilization, ApiDataSource apiDataSource) {
        Intrinsics.checkNotNullParameter(rerouteUpdateType, "rerouteUpdateType");
        return new RerouteUpdate(rerouteUpdateType, routeResponseUtilization, apiDataSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RerouteUpdate)) {
            return false;
        }
        RerouteUpdate rerouteUpdate = (RerouteUpdate) other;
        return this.rerouteUpdateType == rerouteUpdate.rerouteUpdateType && this.routeResponseUtilization == rerouteUpdate.routeResponseUtilization && this.apiDataSource == rerouteUpdate.apiDataSource;
    }

    public final ApiDataSource getApiDataSource() {
        return this.apiDataSource;
    }

    public final RerouteUpdateType getRerouteUpdateType() {
        return this.rerouteUpdateType;
    }

    public final TripResponseUtilizationStatus getRouteResponseUtilization() {
        return this.routeResponseUtilization;
    }

    public int hashCode() {
        int iHashCode = this.rerouteUpdateType.hashCode() * 31;
        TripResponseUtilizationStatus tripResponseUtilizationStatus = this.routeResponseUtilization;
        int iHashCode2 = (iHashCode + (tripResponseUtilizationStatus == null ? 0 : tripResponseUtilizationStatus.hashCode())) * 31;
        ApiDataSource apiDataSource = this.apiDataSource;
        return iHashCode2 + (apiDataSource != null ? apiDataSource.hashCode() : 0);
    }

    public String toString() {
        return "RerouteUpdate(rerouteUpdateType=" + this.rerouteUpdateType + ", routeResponseUtilization=" + this.routeResponseUtilization + ", apiDataSource=" + this.apiDataSource + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
