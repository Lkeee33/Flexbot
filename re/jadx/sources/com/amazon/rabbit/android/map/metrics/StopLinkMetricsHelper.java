package com.amazon.rabbit.android.map.metrics;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.nav.triprequest.CompositeGraphLocation;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopLinkMetricsHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 !2\u00020\u0001:\u0001!B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005Ji\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J(\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0002J(\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u000e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\tJ \u0010\u001c\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\tJ\u0018\u0010 \u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/map/metrics/StopLinkMetricsHelper;", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "recordStopLinkMetrics", "", "stopId", "", "stopGeocodeLat", "", "stopGeocodeLng", "stopGeocodeType", "roadEntryGeocodeLat", "roadEntryGeocodeLng", "roadEntryGeocodeType", "plannedParkingLocation", "Lcom/amazon/nav/triprequest/CompositeGraphLocation;", "workflowType", "isPrimaryWaypoint", "", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/amazon/nav/triprequest/CompositeGraphLocation;Ljava/lang/String;Z)V", "recordStopLinkDataPresent", MetricsConstants.DESCRIPTION, "dataType", "recordStopLinkDataNotPresent", "recordStopNotPresent", "recordStopIdWithItineraryStopId", "plannedStopId", "recordRouteIdNotPresentInEditItinerary", "sourceItineraryType", "recordItineraryStopIdNotPresentInEditItinerary", "Companion", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StopLinkMetricsHelper {
    public static final String BRIC_WORKFLOW_TYPE = "NavigationBric";
    public static final String EDIT_ITINERARY_SERVICE_NAME = "EditItinerarySequenceExternal";
    public static final String ITINERARY_STOP_ID_NULL = "ItineraryStopId is null";
    public static final String LEGACY_WORKFLOW_TYPE = "NavigationLegacy";
    public static final String NULL_SIDE_OF_STREET = "SideOfStreet is null";
    public static final String NULL_STOP_DATA = "Stop is null";
    public static final String PRIMARY_WAYPOINT = "PrimaryWaypoint";
    public static final String REMAINING_DESTINATION_WAYPOINT = "RemainingDestinationWaypoint";
    public static final String ROAD_ENTRY_GEOCODE = "RoadEntryGeocode";
    public static final String ROAD_ENTRY_GEOCODE_NULL = "RoadEntryGeocode is null";
    public static final String ROUTE_ID_NULL = "routeId is null";
    public static final String SIDE_OF_STREET = "SideOfStreet";
    public static final String STOP_GEOCODE = "StopGeocode";
    public static final String STOP_GEOCODE_NULL = "StopGeocode is null";
    public static final String STOP_ID_WITH_ITINERARY_STOP_ID = "StopIdWithItineraryStopId";
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    @Inject
    public StopLinkMetricsHelper(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    private final void recordStopLinkDataNotPresent(String stopId, String workflowType, String description, String dataType) {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RECEIVED_UNKNOWN_DATA);
        rabbitMetric.addAttribute(EventAttributes.STOP_ID, stopId);
        rabbitMetric.addAttribute(EventAttributes.DATA_TYPE, dataType);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, workflowType);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, description);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    private final void recordStopLinkDataPresent(String stopId, String workflowType, String description, String dataType) {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_CONSUMED_DATA);
        rabbitMetric.addAttribute(EventAttributes.STOP_ID, stopId);
        rabbitMetric.addAttribute(EventAttributes.DATA_TYPE, dataType);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, workflowType);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, description);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordItineraryStopIdNotPresentInEditItinerary(String stopId, String workflowType) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RECEIVED_UNKNOWN_DATA);
        rabbitMetric.addAttribute(EventAttributes.STOP_ID, stopId);
        rabbitMetric.addAttribute(EventAttributes.NETWORK_CALL_METHOD_NAME, "EditItinerarySequenceExternal");
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, workflowType);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, ITINERARY_STOP_ID_NULL);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordRouteIdNotPresentInEditItinerary(String sourceItineraryType) {
        Intrinsics.checkNotNullParameter(sourceItineraryType, "sourceItineraryType");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RECEIVED_UNKNOWN_DATA);
        rabbitMetric.addAttribute(EventAttributes.NETWORK_CALL_METHOD_NAME, "EditItinerarySequenceExternal");
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, sourceItineraryType);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, ROUTE_ID_NULL);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordStopIdWithItineraryStopId(String stopId, String plannedStopId, String workflowType) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_CONSUMED_DATA);
        rabbitMetric.addAttribute(EventAttributes.STOP_ID, stopId);
        rabbitMetric.addAttribute(EventAttributes.DATA_TYPE, STOP_ID_WITH_ITINERARY_STOP_ID);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, workflowType);
        rabbitMetric.addAttribute(EventAttributes.CORRELATION_ID, String.valueOf(plannedStopId));
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordStopLinkMetrics(String stopId, Double stopGeocodeLat, Double stopGeocodeLng, String stopGeocodeType, Double roadEntryGeocodeLat, Double roadEntryGeocodeLng, String roadEntryGeocodeType, CompositeGraphLocation plannedParkingLocation, String workflowType, boolean isPrimaryWaypoint) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        String str = isPrimaryWaypoint ? PRIMARY_WAYPOINT : REMAINING_DESTINATION_WAYPOINT;
        if (stopGeocodeLat == null) {
            recordStopLinkDataNotPresent(stopId, workflowType, GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", str, "] StopGeocode is null"), STOP_GEOCODE);
        } else if (isPrimaryWaypoint) {
            recordStopLinkDataPresent(stopId, workflowType, "[" + str + "] StopGeocode values: lat: " + stopGeocodeLat + ", long: " + stopGeocodeLng + ", type: " + stopGeocodeType, STOP_GEOCODE);
        }
        if (isPrimaryWaypoint && plannedParkingLocation == null) {
            recordStopLinkDataNotPresent(stopId, workflowType, GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", str, "] SideOfStreet is null"), SIDE_OF_STREET);
        }
        if (roadEntryGeocodeLat == null) {
            recordStopLinkDataNotPresent(stopId, workflowType, GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("[", str, "] RoadEntryGeocode is null"), ROAD_ENTRY_GEOCODE);
        } else if (isPrimaryWaypoint) {
            recordStopLinkDataPresent(stopId, workflowType, "[" + str + "] RoadEntryGeocode values: lat: " + roadEntryGeocodeLat + ", long: " + roadEntryGeocodeLng + ", type: " + roadEntryGeocodeType, ROAD_ENTRY_GEOCODE);
        }
        if (!isPrimaryWaypoint || plannedParkingLocation == null) {
            return;
        }
        recordStopLinkDataPresent(stopId, workflowType, "[" + str + "] CompositeGraphLocation value: " + plannedParkingLocation, SIDE_OF_STREET);
    }

    public final void recordStopNotPresent(String workflowType) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RECEIVED_UNKNOWN_DATA);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, workflowType);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, NULL_STOP_DATA);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }
}
