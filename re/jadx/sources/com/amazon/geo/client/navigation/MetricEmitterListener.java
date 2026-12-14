package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: loaded from: classes24.dex */
public abstract class MetricEmitterListener {
    public abstract void batchRoutesFetched(boolean z2, long j2, int i2, int i3, int i4, int i5, int i6, String str, Integer num, Integer num2);

    public abstract void navigationErrorOccurred(int i2, String str, GPSLocation gPSLocation, RoutingState routingState, String str2);

    public abstract void navigationIsNearDestination(int i2, int i3, double d2, double d3, GPSLocation gPSLocation, RoutingState routingState);

    public abstract void onRoadSafetyErrorOccurred(OnRoadEventsError onRoadEventsError);

    public abstract void onRoadSafetyStatusChanged(OnRoadSafetyStatus onRoadSafetyStatus);

    public abstract void onRoadSpeedLimitErrorOccurred(OnRoadEventsError onRoadEventsError);

    public abstract void onRoadSpeedLimitStatusUpdated(OnRoadSpeedLimitStatus onRoadSpeedLimitStatus);

    public abstract void recalculatedRoutes(String str, double d2, double d3, String str2, long j2, double d4, String str3, double d5, String str4, double d6, int i2, String str5, GPSLocation gPSLocation, RoutingState routingState, int i3, double d7, double d8, boolean z2, int i4);

    public abstract void recordAggregateSnapSegmentMetrics(String str, String str2, String str3);

    public abstract void recordCourseComparisonMetrics(CourseComparisonMetrics courseComparisonMetrics);

    public abstract void recordDeviationTriggeredWithPrefetch(String str, int i2);

    public abstract void recordParallelDeviationPrefetches(int i2);

    public abstract void recordPathDeviationPrediction(long j2, double d2, float f2, boolean z2, long j3, Boolean bool);

    public abstract void recordRerouteThresholdNotMet(int i2);

    public abstract void recordSuppressedRerouteAtDeparture(String str, boolean z2, boolean z3, int i2, GPSLocation gPSLocation, GPSLocation gPSLocation2, RoutingState routingState);

    public abstract void recordTripHistoryMessageBusMetrics(boolean z2, MessageBusErrorType messageBusErrorType);

    public abstract void routeReceivedError(String str, long j2, double d2, String str2, String str3, String str4, String str5, int i2, int i3, GPSLocation gPSLocation, RoutingState routingState, String str6, String str7, String str8, String str9, String str10, boolean z2, String str11, String str12, String str13);

    public abstract void routeReceivedSuccess(String str, long j2, int i2, float f2, float f3, double d2, String str2, String str3, String str4, String str5, GPSLocation gPSLocation, RoutingState routingState, String str6, String str7, String str8, Long l2, Long l3, Long l4, String str9, String str10, boolean z2, String str11, String str12, int i3, String str13, int i4, String str14, String str15, int i5, Double d3, double d4, boolean z3, String str16, String str17, boolean z4, boolean z5);

    public abstract void safetyCuesObserved(String str, String str2, String str3, String str4, ArrayList<ECSafetyCue> arrayList);

    public abstract void sdkDetectedGpsStateChanged(boolean z2, long j2, GPSLocation gPSLocation, RoutingState routingState);

    public abstract void sdkIssuedNavigationInstruction(String str, long j2, long j3, GPSLocation gPSLocation, RoutingState routingState);

    public abstract void sdkIssuedSpeedLimitChange(Long l2, Long l3, long j2, long j3, GPSLocation gPSLocation, RoutingState routingState);

    public abstract void sdkOfflineRegionStateChanged(String str, String str2, String str3, long j2, String str4, String str5, String str6, Integer num, String str7);

    public abstract void sdkReceivedEnhancement(String str, String str2, String str3, String str4, String str5);

    public abstract void sdkSetParkingLocation(ParkingLocation parkingLocation);

    public abstract void sdkSetTransporterActivity(String str, String str2, String str3, long j2, GPSLocation gPSLocation, RoutingState routingState, TransporterActivityTransitionType transporterActivityTransitionType, TransporterActivityConflationStatus transporterActivityConflationStatus);

    public abstract void sdkStoppedNavigation(long j2, int i2, int i3, float f2, long j3, long j4, long j5, long j6, double d2, double d3, int i4, int i5, GPSLocation gPSLocation, RoutingState routingState, int i6, int i7);

    public abstract void sdkStoppingNavigation(long j2, int i2, int i3, float f2, long j3, long j4, long j5, long j6, double d2, double d3, int i4, int i5, GPSLocation gPSLocation, RoutingState routingState);

    public abstract void sdkTelemetryMetrics(String str, String str2, String str3, String str4, String str5, RoutingState routingState);

    public abstract void sdkTrackerMetrics(long j2, double d2, double d3, double d4, double d5, double d6, long j3, double d7, double d8, double d9, double d10, double d11, long j4, double d12, double d13, double d14, double d15, double d16, long j5, double d17, double d18, double d19, double d20, double d21, long j6, double d22, double d23, double d24, double d25, double d26, long j7, long j8, long j9, double d27, double d28, double d29, double d30, double d31, long j10);

    public abstract void sensorDerivedEventOccurred(String str, String str2, String str3, int i2, GPSLocation gPSLocation, RoutingState routingState);

    public abstract void snapResponseReceived(String str, String str2, String str3, String str4, GPSLocation gPSLocation, Integer num, boolean z2, String str5, String str6);

    public abstract void snapperDistanceMetrics(String str, Date date, Date date2, Long l2, Long l3, int i2, int i3, AggregatedValues aggregatedValues);

    public abstract void snapperDurationMetrics(String str, Date date, Date date2, Long l2, Long l3, int i2, int i3, AggregatedValues aggregatedValues);

    public abstract void userBackgroundedApp(long j2, boolean z2, GPSLocation gPSLocation, RoutingState routingState);

    public abstract void userDeletedOfflineRegion(String str, String str2, long j2, String str3, boolean z2, String str4);

    public abstract void userDownloadedOfflineRegion(String str, String str2, long j2, String str3, long j3, String str4, boolean z2, String str5, Integer num, String str6);

    public abstract void userForegroundedApp(long j2, boolean z2, boolean z3, GPSLocation gPSLocation, RoutingState routingState);

    public abstract void userStartedNavigation(double d2, GPSLocation gPSLocation, Coordinate coordinate, Double d3, String str, RoutingState routingState);

    public abstract void userStoppedNavigation(long j2, int i2, int i3, float f2, long j3, long j4, long j5, long j6, double d2, double d3, int i4, int i5, GPSLocation gPSLocation, RoutingState routingState, int i6, int i7);

    public abstract void userSubmittedFeedback(String str, String str2, GPSLocation gPSLocation, String str3, String str4, int i2, int i3);

    public abstract void utteranceFiltered(String str, String str2, GPSLocation gPSLocation, RoutingState routingState);

    public abstract void utteranceIssued(UtteranceLifecycleMetric utteranceLifecycleMetric);
}
