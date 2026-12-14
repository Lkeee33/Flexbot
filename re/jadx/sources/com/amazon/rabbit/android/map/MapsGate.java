package com.amazon.rabbit.android.map;

import android.content.Context;
import com.amazon.nav.trip.TripDetails;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0016\u0010\u000f\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H\u0016J\b\u0010\u001e\u001a\u00020\u0003H\u0016J\b\u0010\u001f\u001a\u00020\u0003H\u0016J\b\u0010 \u001a\u00020\u0005H&J\b\u0010!\u001a\u00020\u0003H&J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H&J*\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003H&R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/map/MapsGate;", "", "isNavigationEnabled", "", "countryCode", "", "isMapsOfflineEnabled", "()Z", "isExternalMapsIntentEnabled", "initializeMaps", "", "applicationContext", "Landroid/content/Context;", "isFollowMeNavigationEnabled", "isWalkerpathNavigationEnabled", "isMapsLibraryReady", "onReady", "Lkotlin/Function0;", "isMapsBuildingOutlinesEnabled", "isRenderBuildingHighlightOnLastHundredYardsEnabled", "shouldAttachFragmentOnMainThread", "isRenderBuildingHighlightOnNavBRIC", "isHolodeckPhase1Enabled", "isBuildingEntrancesEnabled", "isParcelAccessesEnabled", "isAlternativeParkingGuidanceEnabled", "isMajixPlannedParkingLocationEnabled", "isGraduatedNavigationAvailable", "isGradNavigationForLowConfidenceGeocodeEnabled", "isVisualNavigationCrashFixDisabled", "isCrossDevicePoiSyncEnabled", "isFuelStopOptimizationEnabled", "getFuelStopScenario", "isHolodeckEnabledForLegacyDrawer", "getEligibleScopeListForGraduatedNavigation", "", "", "shouldRequestFuelStop", "isDA", "tripDetails", "Lcom/amazon/nav/trip/TripDetails;", "isStemInTrip", "isStemOutTrip", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapsGate {

    /* JADX INFO: compiled from: MapsGate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isAlternativeParkingGuidanceEnabled(MapsGate mapsGate) {
            return MapsGate.super.isAlternativeParkingGuidanceEnabled();
        }

        @Deprecated
        public static boolean isBuildingEntrancesEnabled(MapsGate mapsGate) {
            return MapsGate.super.isBuildingEntrancesEnabled();
        }

        @Deprecated
        public static boolean isCrossDevicePoiSyncEnabled(MapsGate mapsGate) {
            return MapsGate.super.isCrossDevicePoiSyncEnabled();
        }

        @Deprecated
        public static boolean isFuelStopOptimizationEnabled(MapsGate mapsGate) {
            return MapsGate.super.isFuelStopOptimizationEnabled();
        }

        @Deprecated
        public static boolean isHolodeckPhase1Enabled(MapsGate mapsGate) {
            return MapsGate.super.isHolodeckPhase1Enabled();
        }

        @Deprecated
        public static boolean isMajixPlannedParkingLocationEnabled(MapsGate mapsGate) {
            return MapsGate.super.isMajixPlannedParkingLocationEnabled();
        }

        @Deprecated
        public static void isMapsLibraryReady(MapsGate mapsGate, Function0<Unit> onReady) {
            Intrinsics.checkNotNullParameter(onReady, "onReady");
            MapsGate.super.isMapsLibraryReady(onReady);
        }

        @Deprecated
        public static boolean isParcelAccessesEnabled(MapsGate mapsGate) {
            return MapsGate.super.isParcelAccessesEnabled();
        }

        @Deprecated
        public static boolean isRenderBuildingHighlightOnNavBRIC(MapsGate mapsGate) {
            return MapsGate.super.isRenderBuildingHighlightOnNavBRIC();
        }

        @Deprecated
        public static boolean isVisualNavigationCrashFixDisabled(MapsGate mapsGate) {
            return MapsGate.super.isVisualNavigationCrashFixDisabled();
        }
    }

    List<Integer> getEligibleScopeListForGraduatedNavigation();

    String getFuelStopScenario();

    void initializeMaps(Context applicationContext);

    default boolean isAlternativeParkingGuidanceEnabled() {
        return false;
    }

    default boolean isBuildingEntrancesEnabled() {
        return false;
    }

    default boolean isCrossDevicePoiSyncEnabled() {
        return false;
    }

    boolean isExternalMapsIntentEnabled();

    boolean isFollowMeNavigationEnabled();

    default boolean isFuelStopOptimizationEnabled() {
        return false;
    }

    boolean isGradNavigationForLowConfidenceGeocodeEnabled();

    boolean isGraduatedNavigationAvailable();

    boolean isHolodeckEnabledForLegacyDrawer();

    default boolean isHolodeckPhase1Enabled() {
        return false;
    }

    default boolean isMajixPlannedParkingLocationEnabled() {
        return false;
    }

    boolean isMapsBuildingOutlinesEnabled();

    default void isMapsLibraryReady(Function0<Unit> onReady) {
        Intrinsics.checkNotNullParameter(onReady, "onReady");
    }

    boolean isMapsOfflineEnabled();

    boolean isNavigationEnabled();

    boolean isNavigationEnabled(String countryCode);

    default boolean isParcelAccessesEnabled() {
        return false;
    }

    boolean isRenderBuildingHighlightOnLastHundredYardsEnabled();

    default boolean isRenderBuildingHighlightOnNavBRIC() {
        return false;
    }

    default boolean isVisualNavigationCrashFixDisabled() {
        return false;
    }

    boolean isWalkerpathNavigationEnabled();

    boolean shouldAttachFragmentOnMainThread();

    boolean shouldRequestFuelStop(boolean isDA, TripDetails tripDetails, boolean isStemInTrip, boolean isStemOutTrip);
}
