package com.amazon.nav.triprequest;

import a.B$$ExternalSyntheticOutline0;
import com.amazon.nav.trip.Trip;
import com.amazon.nav.trip.TripContext;
import com.amazon.nav.trip.TripDetails;
import com.amazon.nav.trip.TripResponseUtilizationStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TripResponse.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\n\u0010'\u001a\u00020(H\u0096\u0080\u0004J\u0006\u0010)\u001a\u00020(J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003JA\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u000204HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0011R \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0011R \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00190\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\"\u001a\u0004\b&\u0010\u0011¨\u00065"}, d2 = {"Lcom/amazon/nav/triprequest/TripResponse;", "", "currentTrip", "Lcom/amazon/nav/trip/Trip;", "allTrips", "", "tripRequest", "Lcom/amazon/nav/triprequest/TripRequestMetadata;", "utilizationStatus", "Lcom/amazon/nav/trip/TripResponseUtilizationStatus;", "reason", "Lcom/amazon/nav/triprequest/TripRequestReason;", "<init>", "(Lcom/amazon/nav/trip/Trip;Ljava/util/List;Lcom/amazon/nav/triprequest/TripRequestMetadata;Lcom/amazon/nav/trip/TripResponseUtilizationStatus;Lcom/amazon/nav/triprequest/TripRequestReason;)V", "getCurrentTrip", "()Lcom/amazon/nav/trip/Trip;", "getAllTrips", "()Ljava/util/List;", "getTripRequest", "()Lcom/amazon/nav/triprequest/TripRequestMetadata;", "getUtilizationStatus", "()Lcom/amazon/nav/trip/TripResponseUtilizationStatus;", "getReason", "()Lcom/amazon/nav/triprequest/TripRequestReason;", "activeTrip", "Lcom/amazon/nav/trip/TripDetails;", "getActiveTrip", "()Lcom/amazon/nav/trip/TripDetails;", "alternateTrips", "getAlternateTrips", "upNextTrips", "getUpNextTrips", "trips", "getTrips$annotations", "()V", "getTrips", "multiStopTrips", "getMultiStopTrips$annotations", "getMultiStopTrips", "toString", "", "toVeryDetailedString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TripResponse {
    private final List<Trip> allTrips;
    private final Trip currentTrip;
    private final TripRequestReason reason;
    private final TripRequestMetadata tripRequest;
    private final TripResponseUtilizationStatus utilizationStatus;

    public TripResponse(Trip currentTrip, List<Trip> allTrips, TripRequestMetadata tripRequest, TripResponseUtilizationStatus utilizationStatus, TripRequestReason reason) {
        Intrinsics.checkNotNullParameter(currentTrip, "currentTrip");
        Intrinsics.checkNotNullParameter(allTrips, "allTrips");
        Intrinsics.checkNotNullParameter(tripRequest, "tripRequest");
        Intrinsics.checkNotNullParameter(utilizationStatus, "utilizationStatus");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.currentTrip = currentTrip;
        this.allTrips = allTrips;
        this.tripRequest = tripRequest;
        this.utilizationStatus = utilizationStatus;
        this.reason = reason;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripResponse copy$default(TripResponse tripResponse, Trip trip, List list, TripRequestMetadata tripRequestMetadata, TripResponseUtilizationStatus tripResponseUtilizationStatus, TripRequestReason tripRequestReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            trip = tripResponse.currentTrip;
        }
        if ((i2 & 2) != 0) {
            list = tripResponse.allTrips;
        }
        if ((i2 & 4) != 0) {
            tripRequestMetadata = tripResponse.tripRequest;
        }
        if ((i2 & 8) != 0) {
            tripResponseUtilizationStatus = tripResponse.utilizationStatus;
        }
        if ((i2 & 16) != 0) {
            tripRequestReason = tripResponse.reason;
        }
        TripRequestReason tripRequestReason2 = tripRequestReason;
        TripRequestMetadata tripRequestMetadata2 = tripRequestMetadata;
        return tripResponse.copy(trip, list, tripRequestMetadata2, tripResponseUtilizationStatus, tripRequestReason2);
    }

    @Deprecated
    public static /* synthetic */ void getMultiStopTrips$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getTrips$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Trip getCurrentTrip() {
        return this.currentTrip;
    }

    public final List<Trip> component2() {
        return this.allTrips;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TripRequestMetadata getTripRequest() {
        return this.tripRequest;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TripResponseUtilizationStatus getUtilizationStatus() {
        return this.utilizationStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TripRequestReason getReason() {
        return this.reason;
    }

    public final TripResponse copy(Trip currentTrip, List<Trip> allTrips, TripRequestMetadata tripRequest, TripResponseUtilizationStatus utilizationStatus, TripRequestReason reason) {
        Intrinsics.checkNotNullParameter(currentTrip, "currentTrip");
        Intrinsics.checkNotNullParameter(allTrips, "allTrips");
        Intrinsics.checkNotNullParameter(tripRequest, "tripRequest");
        Intrinsics.checkNotNullParameter(utilizationStatus, "utilizationStatus");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new TripResponse(currentTrip, allTrips, tripRequest, utilizationStatus, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripResponse)) {
            return false;
        }
        TripResponse tripResponse = (TripResponse) other;
        return Intrinsics.areEqual(this.currentTrip, tripResponse.currentTrip) && Intrinsics.areEqual(this.allTrips, tripResponse.allTrips) && Intrinsics.areEqual(this.tripRequest, tripResponse.tripRequest) && this.utilizationStatus == tripResponse.utilizationStatus && this.reason == tripResponse.reason;
    }

    public final TripDetails getActiveTrip() {
        return (TripDetails) CollectionsKt___CollectionsKt.first((List) this.currentTrip.getLegs());
    }

    public final List<Trip> getAllTrips() {
        return this.allTrips;
    }

    public final List<Trip> getAlternateTrips() {
        List<Trip> list = this.allTrips;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Trip) obj).getTripContext() == TripContext.ALTERNATE) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final Trip getCurrentTrip() {
        return this.currentTrip;
    }

    public final List<TripDetails> getMultiStopTrips() {
        List<Trip> upNextTrips = getUpNextTrips();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = upNextTrips.iterator();
        while (it.hasNext()) {
            TripDetails tripDetails = (TripDetails) CollectionsKt___CollectionsKt.firstOrNull((List) ((Trip) it.next()).getLegs());
            if (tripDetails != null) {
                arrayList.add(tripDetails);
            }
        }
        return arrayList;
    }

    public final TripRequestReason getReason() {
        return this.reason;
    }

    public final TripRequestMetadata getTripRequest() {
        return this.tripRequest;
    }

    public final List<TripDetails> getTrips() {
        List<Trip> list = this.allTrips;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Trip) obj).getTripContext() != TripContext.UP_NEXT) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TripDetails tripDetails = (TripDetails) CollectionsKt___CollectionsKt.firstOrNull((List) ((Trip) it.next()).getLegs());
            if (tripDetails != null) {
                arrayList2.add(tripDetails);
            }
        }
        return arrayList2;
    }

    public final List<Trip> getUpNextTrips() {
        List<Trip> list = this.allTrips;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Trip) obj).getTripContext() == TripContext.UP_NEXT) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final TripResponseUtilizationStatus getUtilizationStatus() {
        return this.utilizationStatus;
    }

    public int hashCode() {
        return this.reason.hashCode() + ((this.utilizationStatus.hashCode() + ((this.tripRequest.hashCode() + B$$ExternalSyntheticOutline0.m(this.currentTrip.hashCode() * 31, 31, this.allTrips)) * 31)) * 31);
    }

    public String toString() {
        int size = this.allTrips.size();
        TripDetails tripDetails = (TripDetails) CollectionsKt___CollectionsKt.firstOrNull((List) this.currentTrip.getLegs());
        String tripId = tripDetails != null ? tripDetails.getTripId() : null;
        TripResponseUtilizationStatus tripResponseUtilizationStatus = this.utilizationStatus;
        TripRequestReason tripRequestReason = this.reason;
        StringBuilder sbM = ReactInstance$$ExternalSyntheticLambda1.m(size, "TripResponse(allTrips=", ", activeTripId=", tripId, ", utilizationStatus=");
        sbM.append(tripResponseUtilizationStatus);
        sbM.append(", reason=");
        sbM.append(tripRequestReason);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    public final String toVeryDetailedString() {
        return "TripResponse(allTrips=" + this.allTrips + ", currentTrip=" + this.currentTrip + ", tripRequest=" + this.tripRequest + ", utilizationStatus=" + this.utilizationStatus + ", reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
