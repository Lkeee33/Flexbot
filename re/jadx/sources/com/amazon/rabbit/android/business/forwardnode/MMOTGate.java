package com.amazon.rabbit.android.business.forwardnode;

import com.amazon.omwbuseyservice.ScheduledAssignment;
import com.amazon.omwbuseyservice.ServiceTypeMetadata;
import com.amazon.rabbit.android.data.stops.model.Stop;
import kotlin.Metadata;

/* JADX INFO: compiled from: MMOTGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u000bH&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\u0012\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010#H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\u0012\u0010%\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010#H&J\u0012\u0010&\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010#H&J\b\u0010'\u001a\u00020\u0003H&¨\u0006(À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/forwardnode/MMOTGate;", "", "isWalkerModeEnabled", "", "isDynamicRouteUpdatesEnabled", "isLoadingGuidanceOffRouteMetricEnabled", "isAnchorPointExperienceEnabled", "isOnRoadSupplyRunExperienceEnabled", "isParallelLoadingPickupExperienceEnabled", "isItineraryRefreshRateOverrideOnNavigationForMilkRunEnabled", "getItineraryRefreshRateOverrideOnNavigationIntervalInMilliseconds", "", "isItineraryRefreshRateOverrideOnPickupForMilkRunEnabled", "getItineraryRefreshRateOverrideOnPickupIntervalInMilliseconds", "isTransporterWalker", "isWalker", "isServiceTypeSetToWalkersMOT", "serviceTypeMetadata", "Lcom/amazon/omwbuseyservice/ServiceTypeMetadata;", "isEBikerModeEnabled", "isTransporterEBiker", "isEBiker", "isTwoWheeler", "isInternalLegStop", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "isStopExecutionV6EnhancedEnabled", "isRefreshItineraryV4Enabled", "isBagLevelFulfillmentEnabled", "isPickupExceptionsEnabledForTransporter", "isCubeOutExceptionsEnabledForTransporter", "isStateMachinePerformanceImprovementsEnabled", "isPerformanceMetricsDisabledForPerformanceImprovements", "isSecondLegTransporter", "scheduledAssignment", "Lcom/amazon/omwbuseyservice/ScheduledAssignment;", "isForwardNodeAnyMOTEnabled", "isForwardNodeTransporter", "isRelayRouteOrServiceTypeWalker", "isTimeWindowForHubDeliveryEnabled", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MMOTGate {
    int getItineraryRefreshRateOverrideOnNavigationIntervalInMilliseconds();

    int getItineraryRefreshRateOverrideOnPickupIntervalInMilliseconds();

    boolean isAnchorPointExperienceEnabled();

    boolean isBagLevelFulfillmentEnabled();

    boolean isCubeOutExceptionsEnabledForTransporter();

    boolean isDynamicRouteUpdatesEnabled();

    boolean isEBiker();

    boolean isEBikerModeEnabled();

    boolean isForwardNodeAnyMOTEnabled();

    boolean isForwardNodeTransporter();

    boolean isForwardNodeTransporter(ScheduledAssignment scheduledAssignment);

    boolean isInternalLegStop(Stop stop);

    boolean isItineraryRefreshRateOverrideOnNavigationForMilkRunEnabled();

    boolean isItineraryRefreshRateOverrideOnPickupForMilkRunEnabled();

    boolean isLoadingGuidanceOffRouteMetricEnabled();

    boolean isOnRoadSupplyRunExperienceEnabled();

    boolean isParallelLoadingPickupExperienceEnabled();

    boolean isPerformanceMetricsDisabledForPerformanceImprovements();

    boolean isPickupExceptionsEnabledForTransporter();

    boolean isRefreshItineraryV4Enabled();

    boolean isRelayRouteOrServiceTypeWalker(ScheduledAssignment scheduledAssignment);

    boolean isSecondLegTransporter();

    boolean isSecondLegTransporter(ScheduledAssignment scheduledAssignment);

    boolean isServiceTypeSetToWalkersMOT(ServiceTypeMetadata serviceTypeMetadata);

    boolean isStateMachinePerformanceImprovementsEnabled();

    boolean isStopExecutionV6EnhancedEnabled();

    boolean isTimeWindowForHubDeliveryEnabled();

    boolean isTransporterEBiker();

    boolean isTransporterWalker();

    boolean isTwoWheeler();

    boolean isWalker();

    boolean isWalkerModeEnabled();
}
