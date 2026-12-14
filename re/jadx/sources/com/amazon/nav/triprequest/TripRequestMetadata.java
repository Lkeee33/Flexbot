package com.amazon.nav.triprequest;

import com.amazon.nav.wayfinding.WayfindingMode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TripRequestMetadata.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003J=\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/amazon/nav/triprequest/TripRequestMetadata;", "", "id", "", "wayfindingMode", "Lcom/amazon/nav/wayfinding/WayfindingMode;", "reason", "Lcom/amazon/nav/triprequest/TripRequestReason;", "destination", "Lcom/amazon/nav/triprequest/TripWaypoint;", "requestOptions", "Lcom/amazon/nav/triprequest/TripRequestOptions;", "<init>", "(Ljava/lang/String;Lcom/amazon/nav/wayfinding/WayfindingMode;Lcom/amazon/nav/triprequest/TripRequestReason;Lcom/amazon/nav/triprequest/TripWaypoint;Lcom/amazon/nav/triprequest/TripRequestOptions;)V", "getId", "()Ljava/lang/String;", "getWayfindingMode", "()Lcom/amazon/nav/wayfinding/WayfindingMode;", "setWayfindingMode", "(Lcom/amazon/nav/wayfinding/WayfindingMode;)V", "getReason", "()Lcom/amazon/nav/triprequest/TripRequestReason;", "getDestination", "()Lcom/amazon/nav/triprequest/TripWaypoint;", "getRequestOptions", "()Lcom/amazon/nav/triprequest/TripRequestOptions;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TripRequestMetadata {
    private final TripWaypoint destination;
    private final String id;
    private final TripRequestReason reason;
    private final TripRequestOptions requestOptions;
    private WayfindingMode wayfindingMode;

    public TripRequestMetadata(String id, WayfindingMode wayfindingMode, TripRequestReason reason, TripWaypoint destination, TripRequestOptions tripRequestOptions) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(wayfindingMode, "wayfindingMode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.id = id;
        this.wayfindingMode = wayfindingMode;
        this.reason = reason;
        this.destination = destination;
        this.requestOptions = tripRequestOptions;
    }

    public static /* synthetic */ TripRequestMetadata copy$default(TripRequestMetadata tripRequestMetadata, String str, WayfindingMode wayfindingMode, TripRequestReason tripRequestReason, TripWaypoint tripWaypoint, TripRequestOptions tripRequestOptions, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tripRequestMetadata.id;
        }
        if ((i2 & 2) != 0) {
            wayfindingMode = tripRequestMetadata.wayfindingMode;
        }
        if ((i2 & 4) != 0) {
            tripRequestReason = tripRequestMetadata.reason;
        }
        if ((i2 & 8) != 0) {
            tripWaypoint = tripRequestMetadata.destination;
        }
        if ((i2 & 16) != 0) {
            tripRequestOptions = tripRequestMetadata.requestOptions;
        }
        TripRequestOptions tripRequestOptions2 = tripRequestOptions;
        TripRequestReason tripRequestReason2 = tripRequestReason;
        return tripRequestMetadata.copy(str, wayfindingMode, tripRequestReason2, tripWaypoint, tripRequestOptions2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WayfindingMode getWayfindingMode() {
        return this.wayfindingMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TripRequestReason getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TripWaypoint getDestination() {
        return this.destination;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TripRequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    public final TripRequestMetadata copy(String id, WayfindingMode wayfindingMode, TripRequestReason reason, TripWaypoint destination, TripRequestOptions requestOptions) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(wayfindingMode, "wayfindingMode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(destination, "destination");
        return new TripRequestMetadata(id, wayfindingMode, reason, destination, requestOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripRequestMetadata)) {
            return false;
        }
        TripRequestMetadata tripRequestMetadata = (TripRequestMetadata) other;
        return Intrinsics.areEqual(this.id, tripRequestMetadata.id) && this.wayfindingMode == tripRequestMetadata.wayfindingMode && this.reason == tripRequestMetadata.reason && Intrinsics.areEqual(this.destination, tripRequestMetadata.destination) && Intrinsics.areEqual(this.requestOptions, tripRequestMetadata.requestOptions);
    }

    public final TripWaypoint getDestination() {
        return this.destination;
    }

    public final String getId() {
        return this.id;
    }

    public final TripRequestReason getReason() {
        return this.reason;
    }

    public final TripRequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    public final WayfindingMode getWayfindingMode() {
        return this.wayfindingMode;
    }

    public int hashCode() {
        int iHashCode = (this.destination.hashCode() + ((this.reason.hashCode() + ((this.wayfindingMode.hashCode() + (this.id.hashCode() * 31)) * 31)) * 31)) * 31;
        TripRequestOptions tripRequestOptions = this.requestOptions;
        return iHashCode + (tripRequestOptions == null ? 0 : tripRequestOptions.hashCode());
    }

    public final void setWayfindingMode(WayfindingMode wayfindingMode) {
        Intrinsics.checkNotNullParameter(wayfindingMode, "<set-?>");
        this.wayfindingMode = wayfindingMode;
    }

    public String toString() {
        return "TripRequestMetadata(id=" + this.id + ", wayfindingMode=" + this.wayfindingMode + ", reason=" + this.reason + ", destination=" + this.destination + ", requestOptions=" + this.requestOptions + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
