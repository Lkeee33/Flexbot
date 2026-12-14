package com.amazon.lastmile.rabbit.routeassignment.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryStatus.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/ItineraryStatusUpdate;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/BaseProviderModel;", "status", "Lcom/amazon/lastmile/rabbit/routeassignment/models/ItineraryStatus;", "routeDetails", "Lcom/amazon/lastmile/rabbit/routeassignment/models/RouteDetails;", "firstDeliveryAddress", "", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/SyncProviderEvent;", "", "<init>", "(Lcom/amazon/lastmile/rabbit/routeassignment/models/ItineraryStatus;Lcom/amazon/lastmile/rabbit/routeassignment/models/RouteDetails;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getStatus", "()Lcom/amazon/lastmile/rabbit/routeassignment/models/ItineraryStatus;", "getRouteDetails", "()Lcom/amazon/lastmile/rabbit/routeassignment/models/RouteDetails;", "getFirstDeliveryAddress", "()Ljava/lang/String;", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItineraryStatusUpdate implements BaseProviderModel {
    public static final int $stable = 8;
    private final String firstDeliveryAddress;
    private final Function1<SyncProviderEvent, Unit> onEvent;
    private final RouteDetails routeDetails;
    private final ItineraryStatus status;

    /* JADX WARN: Multi-variable type inference failed */
    public ItineraryStatusUpdate(ItineraryStatus itineraryStatus, RouteDetails routeDetails, String str, Function1<? super SyncProviderEvent, Unit> onEvent) {
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        this.status = itineraryStatus;
        this.routeDetails = routeDetails;
        this.firstDeliveryAddress = str;
        this.onEvent = onEvent;
    }

    public /* synthetic */ ItineraryStatusUpdate(ItineraryStatus itineraryStatus, RouteDetails routeDetails, String str, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : itineraryStatus, (i2 & 2) != 0 ? null : routeDetails, (i2 & 4) != 0 ? null : str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItineraryStatusUpdate copy$default(ItineraryStatusUpdate itineraryStatusUpdate, ItineraryStatus itineraryStatus, RouteDetails routeDetails, String str, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            itineraryStatus = itineraryStatusUpdate.status;
        }
        if ((i2 & 2) != 0) {
            routeDetails = itineraryStatusUpdate.routeDetails;
        }
        if ((i2 & 4) != 0) {
            str = itineraryStatusUpdate.firstDeliveryAddress;
        }
        if ((i2 & 8) != 0) {
            function1 = itineraryStatusUpdate.onEvent;
        }
        return itineraryStatusUpdate.copy(itineraryStatus, routeDetails, str, function1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItineraryStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RouteDetails getRouteDetails() {
        return this.routeDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFirstDeliveryAddress() {
        return this.firstDeliveryAddress;
    }

    public final Function1<SyncProviderEvent, Unit> component4() {
        return this.onEvent;
    }

    public final ItineraryStatusUpdate copy(ItineraryStatus status, RouteDetails routeDetails, String firstDeliveryAddress, Function1<? super SyncProviderEvent, Unit> onEvent) {
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        return new ItineraryStatusUpdate(status, routeDetails, firstDeliveryAddress, onEvent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryStatusUpdate)) {
            return false;
        }
        ItineraryStatusUpdate itineraryStatusUpdate = (ItineraryStatusUpdate) other;
        return this.status == itineraryStatusUpdate.status && Intrinsics.areEqual(this.routeDetails, itineraryStatusUpdate.routeDetails) && Intrinsics.areEqual(this.firstDeliveryAddress, itineraryStatusUpdate.firstDeliveryAddress) && Intrinsics.areEqual(this.onEvent, itineraryStatusUpdate.onEvent);
    }

    public final String getFirstDeliveryAddress() {
        return this.firstDeliveryAddress;
    }

    public final Function1<SyncProviderEvent, Unit> getOnEvent() {
        return this.onEvent;
    }

    public final RouteDetails getRouteDetails() {
        return this.routeDetails;
    }

    public final ItineraryStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        ItineraryStatus itineraryStatus = this.status;
        int iHashCode = (itineraryStatus == null ? 0 : itineraryStatus.hashCode()) * 31;
        RouteDetails routeDetails = this.routeDetails;
        int iHashCode2 = (iHashCode + (routeDetails == null ? 0 : routeDetails.hashCode())) * 31;
        String str = this.firstDeliveryAddress;
        return this.onEvent.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "ItineraryStatusUpdate(status=" + this.status + ", routeDetails=" + this.routeDetails + ", firstDeliveryAddress=" + this.firstDeliveryAddress + ", onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
