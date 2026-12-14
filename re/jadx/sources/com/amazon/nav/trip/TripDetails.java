package com.amazon.nav.trip;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.location.model.Distance;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.nav.contextpoints.ContextualPoint;
import com.amazon.nav.maneuver.Maneuver;
import com.amazon.nav.navigation.ApiDataSource;
import com.amazon.nav.navigation.DestinationSideOfStreet;
import com.amazon.nav.safetycues.SafetyCue;
import com.amazon.nav.transporter.Transporter;
import com.amazon.nav.triprequest.TripWaypoint;
import com.amazon.nav.wayfinding.TrafficSegment;
import com.amazon.nav.wayfinding.WayfindingMode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.jayway.jsonpath.internal.function.text.Length;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TripDetails.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B³\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010#J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0007HÆ\u0003J\t\u0010B\u001a\u00020\tHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00100\rHÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00120\rHÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00140\rHÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00160\rHÆ\u0003J\t\u0010I\u001a\u00020\u0018HÆ\u0003J\t\u0010J\u001a\u00020\u001aHÆ\u0003J\t\u0010K\u001a\u00020\u001cHÆ\u0003J\t\u0010L\u001a\u00020\u001eHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010 HÆ\u0003J\t\u0010N\u001a\u00020\u001eHÆ\u0003JÕ\u0001\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\u001eHÆ\u0001J\u0014\u0010P\u001a\u00020\u001e2\b\u0010Q\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010R\u001a\u00020SHÖ\u0081\u0004J\n\u0010T\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\r¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010!\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010;¨\u0006U"}, d2 = {"Lcom/amazon/nav/trip/TripDetails;", "", "tripId", "", "requestId", "responseId", Length.TOKEN_NAME, "Lcom/amazon/location/model/Distance;", "travelTimeSeconds", "", "transporter", "Lcom/amazon/nav/transporter/Transporter;", "segments", "", "Lcom/amazon/location/model/geofence/LatLng;", "contextualPoints", "Lcom/amazon/nav/contextpoints/ContextualPoint;", "safetyCues", "Lcom/amazon/nav/safetycues/SafetyCue;", "maneuvers", "Lcom/amazon/nav/maneuver/Maneuver;", "trafficSegments", "Lcom/amazon/nav/wayfinding/TrafficSegment;", "wayfindingMode", "Lcom/amazon/nav/wayfinding/WayfindingMode;", "destinationSideOfStreet", "Lcom/amazon/nav/navigation/DestinationSideOfStreet;", "destination", "Lcom/amazon/nav/triprequest/TripWaypoint;", "uTurnAtStart", "", "routeSource", "Lcom/amazon/nav/navigation/ApiDataSource;", "isEligiblePlannedParking", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/location/model/Distance;DLcom/amazon/nav/transporter/Transporter;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/amazon/nav/wayfinding/WayfindingMode;Lcom/amazon/nav/navigation/DestinationSideOfStreet;Lcom/amazon/nav/triprequest/TripWaypoint;ZLcom/amazon/nav/navigation/ApiDataSource;Z)V", "getTripId", "()Ljava/lang/String;", "getRequestId", "getResponseId", "getLength", "()Lcom/amazon/location/model/Distance;", "getTravelTimeSeconds", "()D", "getTransporter", "()Lcom/amazon/nav/transporter/Transporter;", "getSegments", "()Ljava/util/List;", "getContextualPoints", "getSafetyCues", "getManeuvers", "getTrafficSegments", "getWayfindingMode", "()Lcom/amazon/nav/wayfinding/WayfindingMode;", "getDestinationSideOfStreet", "()Lcom/amazon/nav/navigation/DestinationSideOfStreet;", "getDestination", "()Lcom/amazon/nav/triprequest/TripWaypoint;", "getUTurnAtStart", "()Z", "getRouteSource", "()Lcom/amazon/nav/navigation/ApiDataSource;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "", "toString", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TripDetails {
    private final List<ContextualPoint> contextualPoints;
    private final TripWaypoint destination;
    private final DestinationSideOfStreet destinationSideOfStreet;
    private final boolean isEligiblePlannedParking;
    private final Distance length;
    private final List<Maneuver> maneuvers;
    private final String requestId;
    private final String responseId;
    private final ApiDataSource routeSource;
    private final List<SafetyCue> safetyCues;
    private final List<LatLng> segments;
    private final List<TrafficSegment> trafficSegments;
    private final Transporter transporter;
    private final double travelTimeSeconds;
    private final String tripId;
    private final boolean uTurnAtStart;
    private final WayfindingMode wayfindingMode;

    public TripDetails(String tripId, String requestId, String responseId, Distance length, double d2, Transporter transporter, List<LatLng> segments, List<ContextualPoint> contextualPoints, List<SafetyCue> safetyCues, List<Maneuver> maneuvers, List<TrafficSegment> trafficSegments, WayfindingMode wayfindingMode, DestinationSideOfStreet destinationSideOfStreet, TripWaypoint destination, boolean z2, ApiDataSource apiDataSource, boolean z3) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(responseId, "responseId");
        Intrinsics.checkNotNullParameter(length, "length");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(contextualPoints, "contextualPoints");
        Intrinsics.checkNotNullParameter(safetyCues, "safetyCues");
        Intrinsics.checkNotNullParameter(maneuvers, "maneuvers");
        Intrinsics.checkNotNullParameter(trafficSegments, "trafficSegments");
        Intrinsics.checkNotNullParameter(wayfindingMode, "wayfindingMode");
        Intrinsics.checkNotNullParameter(destinationSideOfStreet, "destinationSideOfStreet");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.tripId = tripId;
        this.requestId = requestId;
        this.responseId = responseId;
        this.length = length;
        this.travelTimeSeconds = d2;
        this.transporter = transporter;
        this.segments = segments;
        this.contextualPoints = contextualPoints;
        this.safetyCues = safetyCues;
        this.maneuvers = maneuvers;
        this.trafficSegments = trafficSegments;
        this.wayfindingMode = wayfindingMode;
        this.destinationSideOfStreet = destinationSideOfStreet;
        this.destination = destination;
        this.uTurnAtStart = z2;
        this.routeSource = apiDataSource;
        this.isEligiblePlannedParking = z3;
    }

    public /* synthetic */ TripDetails(String str, String str2, String str3, Distance distance, double d2, Transporter transporter, List list, List list2, List list3, List list4, List list5, WayfindingMode wayfindingMode, DestinationSideOfStreet destinationSideOfStreet, TripWaypoint tripWaypoint, boolean z2, ApiDataSource apiDataSource, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, distance, d2, transporter, list, list2, (i2 & 256) != 0 ? new ArrayList() : list3, list4, list5, wayfindingMode, destinationSideOfStreet, tripWaypoint, z2, apiDataSource, z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripDetails copy$default(TripDetails tripDetails, String str, String str2, String str3, Distance distance, double d2, Transporter transporter, List list, List list2, List list3, List list4, List list5, WayfindingMode wayfindingMode, DestinationSideOfStreet destinationSideOfStreet, TripWaypoint tripWaypoint, boolean z2, ApiDataSource apiDataSource, boolean z3, int i2, Object obj) {
        boolean z4;
        ApiDataSource apiDataSource2;
        String str4 = (i2 & 1) != 0 ? tripDetails.tripId : str;
        String str5 = (i2 & 2) != 0 ? tripDetails.requestId : str2;
        String str6 = (i2 & 4) != 0 ? tripDetails.responseId : str3;
        Distance distance2 = (i2 & 8) != 0 ? tripDetails.length : distance;
        double d3 = (i2 & 16) != 0 ? tripDetails.travelTimeSeconds : d2;
        Transporter transporter2 = (i2 & 32) != 0 ? tripDetails.transporter : transporter;
        List list6 = (i2 & 64) != 0 ? tripDetails.segments : list;
        List list7 = (i2 & 128) != 0 ? tripDetails.contextualPoints : list2;
        List list8 = (i2 & 256) != 0 ? tripDetails.safetyCues : list3;
        List list9 = (i2 & 512) != 0 ? tripDetails.maneuvers : list4;
        List list10 = (i2 & 1024) != 0 ? tripDetails.trafficSegments : list5;
        WayfindingMode wayfindingMode2 = (i2 & 2048) != 0 ? tripDetails.wayfindingMode : wayfindingMode;
        DestinationSideOfStreet destinationSideOfStreet2 = (i2 & 4096) != 0 ? tripDetails.destinationSideOfStreet : destinationSideOfStreet;
        String str7 = str4;
        TripWaypoint tripWaypoint2 = (i2 & 8192) != 0 ? tripDetails.destination : tripWaypoint;
        boolean z5 = (i2 & 16384) != 0 ? tripDetails.uTurnAtStart : z2;
        ApiDataSource apiDataSource3 = (i2 & 32768) != 0 ? tripDetails.routeSource : apiDataSource;
        if ((i2 & 65536) != 0) {
            apiDataSource2 = apiDataSource3;
            z4 = tripDetails.isEligiblePlannedParking;
        } else {
            z4 = z3;
            apiDataSource2 = apiDataSource3;
        }
        return tripDetails.copy(str7, str5, str6, distance2, d3, transporter2, list6, list7, list8, list9, list10, wayfindingMode2, destinationSideOfStreet2, tripWaypoint2, z5, apiDataSource2, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public final List<Maneuver> component10() {
        return this.maneuvers;
    }

    public final List<TrafficSegment> component11() {
        return this.trafficSegments;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final WayfindingMode getWayfindingMode() {
        return this.wayfindingMode;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final DestinationSideOfStreet getDestinationSideOfStreet() {
        return this.destinationSideOfStreet;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TripWaypoint getDestination() {
        return this.destination;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getUTurnAtStart() {
        return this.uTurnAtStart;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final ApiDataSource getRouteSource() {
        return this.routeSource;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsEligiblePlannedParking() {
        return this.isEligiblePlannedParking;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResponseId() {
        return this.responseId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Distance getLength() {
        return this.length;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getTravelTimeSeconds() {
        return this.travelTimeSeconds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Transporter getTransporter() {
        return this.transporter;
    }

    public final List<LatLng> component7() {
        return this.segments;
    }

    public final List<ContextualPoint> component8() {
        return this.contextualPoints;
    }

    public final List<SafetyCue> component9() {
        return this.safetyCues;
    }

    public final TripDetails copy(String tripId, String requestId, String responseId, Distance length, double travelTimeSeconds, Transporter transporter, List<LatLng> segments, List<ContextualPoint> contextualPoints, List<SafetyCue> safetyCues, List<Maneuver> maneuvers, List<TrafficSegment> trafficSegments, WayfindingMode wayfindingMode, DestinationSideOfStreet destinationSideOfStreet, TripWaypoint destination, boolean uTurnAtStart, ApiDataSource routeSource, boolean isEligiblePlannedParking) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(responseId, "responseId");
        Intrinsics.checkNotNullParameter(length, "length");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(contextualPoints, "contextualPoints");
        Intrinsics.checkNotNullParameter(safetyCues, "safetyCues");
        Intrinsics.checkNotNullParameter(maneuvers, "maneuvers");
        Intrinsics.checkNotNullParameter(trafficSegments, "trafficSegments");
        Intrinsics.checkNotNullParameter(wayfindingMode, "wayfindingMode");
        Intrinsics.checkNotNullParameter(destinationSideOfStreet, "destinationSideOfStreet");
        Intrinsics.checkNotNullParameter(destination, "destination");
        return new TripDetails(tripId, requestId, responseId, length, travelTimeSeconds, transporter, segments, contextualPoints, safetyCues, maneuvers, trafficSegments, wayfindingMode, destinationSideOfStreet, destination, uTurnAtStart, routeSource, isEligiblePlannedParking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripDetails)) {
            return false;
        }
        TripDetails tripDetails = (TripDetails) other;
        return Intrinsics.areEqual(this.tripId, tripDetails.tripId) && Intrinsics.areEqual(this.requestId, tripDetails.requestId) && Intrinsics.areEqual(this.responseId, tripDetails.responseId) && Intrinsics.areEqual(this.length, tripDetails.length) && Double.compare(this.travelTimeSeconds, tripDetails.travelTimeSeconds) == 0 && Intrinsics.areEqual(this.transporter, tripDetails.transporter) && Intrinsics.areEqual(this.segments, tripDetails.segments) && Intrinsics.areEqual(this.contextualPoints, tripDetails.contextualPoints) && Intrinsics.areEqual(this.safetyCues, tripDetails.safetyCues) && Intrinsics.areEqual(this.maneuvers, tripDetails.maneuvers) && Intrinsics.areEqual(this.trafficSegments, tripDetails.trafficSegments) && this.wayfindingMode == tripDetails.wayfindingMode && this.destinationSideOfStreet == tripDetails.destinationSideOfStreet && Intrinsics.areEqual(this.destination, tripDetails.destination) && this.uTurnAtStart == tripDetails.uTurnAtStart && this.routeSource == tripDetails.routeSource && this.isEligiblePlannedParking == tripDetails.isEligiblePlannedParking;
    }

    public final List<ContextualPoint> getContextualPoints() {
        return this.contextualPoints;
    }

    public final TripWaypoint getDestination() {
        return this.destination;
    }

    public final DestinationSideOfStreet getDestinationSideOfStreet() {
        return this.destinationSideOfStreet;
    }

    public final Distance getLength() {
        return this.length;
    }

    public final List<Maneuver> getManeuvers() {
        return this.maneuvers;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getResponseId() {
        return this.responseId;
    }

    public final ApiDataSource getRouteSource() {
        return this.routeSource;
    }

    public final List<SafetyCue> getSafetyCues() {
        return this.safetyCues;
    }

    public final List<LatLng> getSegments() {
        return this.segments;
    }

    public final List<TrafficSegment> getTrafficSegments() {
        return this.trafficSegments;
    }

    public final Transporter getTransporter() {
        return this.transporter;
    }

    public final double getTravelTimeSeconds() {
        return this.travelTimeSeconds;
    }

    public final String getTripId() {
        return this.tripId;
    }

    public final boolean getUTurnAtStart() {
        return this.uTurnAtStart;
    }

    public final WayfindingMode getWayfindingMode() {
        return this.wayfindingMode;
    }

    public int hashCode() {
        int iM = ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.travelTimeSeconds, (this.length.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.tripId.hashCode() * 31, 31, this.requestId), 31, this.responseId)) * 31, 31);
        Transporter transporter = this.transporter;
        int iM2 = J$$ExternalSyntheticOutline0.m((this.destination.hashCode() + ((this.destinationSideOfStreet.hashCode() + ((this.wayfindingMode.hashCode() + B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iM + (transporter == null ? 0 : transporter.hashCode())) * 31, 31, this.segments), 31, this.contextualPoints), 31, this.safetyCues), 31, this.maneuvers), 31, this.trafficSegments)) * 31)) * 31)) * 31, 31, this.uTurnAtStart);
        ApiDataSource apiDataSource = this.routeSource;
        return Boolean.hashCode(this.isEligiblePlannedParking) + ((iM2 + (apiDataSource != null ? apiDataSource.hashCode() : 0)) * 31);
    }

    public final boolean isEligiblePlannedParking() {
        return this.isEligiblePlannedParking;
    }

    public String toString() {
        String str = this.tripId;
        String str2 = this.requestId;
        String str3 = this.responseId;
        Distance distance = this.length;
        double d2 = this.travelTimeSeconds;
        Transporter transporter = this.transporter;
        List<LatLng> list = this.segments;
        List<ContextualPoint> list2 = this.contextualPoints;
        List<SafetyCue> list3 = this.safetyCues;
        List<Maneuver> list4 = this.maneuvers;
        List<TrafficSegment> list5 = this.trafficSegments;
        WayfindingMode wayfindingMode = this.wayfindingMode;
        DestinationSideOfStreet destinationSideOfStreet = this.destinationSideOfStreet;
        TripWaypoint tripWaypoint = this.destination;
        boolean z2 = this.uTurnAtStart;
        ApiDataSource apiDataSource = this.routeSource;
        boolean z3 = this.isEligiblePlannedParking;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("TripDetails(tripId=", str, ", requestId=", str2, ", responseId=");
        sbM.append(str3);
        sbM.append(", length=");
        sbM.append(distance);
        sbM.append(", travelTimeSeconds=");
        sbM.append(d2);
        sbM.append(", transporter=");
        sbM.append(transporter);
        sbM.append(", segments=");
        sbM.append(list);
        sbM.append(", contextualPoints=");
        sbM.append(list2);
        sbM.append(", safetyCues=");
        sbM.append(list3);
        sbM.append(", maneuvers=");
        sbM.append(list4);
        sbM.append(", trafficSegments=");
        sbM.append(list5);
        sbM.append(", wayfindingMode=");
        sbM.append(wayfindingMode);
        sbM.append(", destinationSideOfStreet=");
        sbM.append(destinationSideOfStreet);
        sbM.append(", destination=");
        sbM.append(tripWaypoint);
        sbM.append(", uTurnAtStart=");
        sbM.append(z2);
        sbM.append(", routeSource=");
        sbM.append(apiDataSource);
        sbM.append(", isEligiblePlannedParking=");
        sbM.append(z3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
