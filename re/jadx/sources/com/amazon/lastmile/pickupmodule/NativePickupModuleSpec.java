package com.amazon.lastmile.pickupmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativePickupModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "PickupModule";

    public NativePickupModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean areAllCartsScanned();

    @DoNotStrip
    @ReactMethod
    public abstract void cacheHasInternalLeg();

    @DoNotStrip
    @ReactMethod
    public abstract void clearIsDockDoorScanned();

    @DoNotStrip
    @ReactMethod
    public abstract void clearSkippedBarcodes();

    @DoNotStrip
    @ReactMethod
    public abstract void completePostPickupFlow(boolean z2, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void endSessionForUTRCancel(Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean enforcesOTRUpdatesUponPickupComplete();

    @DoNotStrip
    @ReactMethod
    public abstract void evaluateDispatchRouteMap(ReadableArray readableArray, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void finishPickupLoading(String str, boolean z2);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getDirectedId();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getNaviGuidanceType(String str, String str2);

    @DoNotStrip
    @ReactMethod
    public abstract void getOrderId(String str, Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getPickupScanConfig();

    @DoNotStrip
    @ReactMethod
    public abstract void getRelatedTrsByBarcode(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void getScanContextTrAndItems(Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableArray getScannedCarts(ReadableArray readableArray);

    @DoNotStrip
    @ReactMethod
    public abstract void getSeachangeRouteOverviewData(String str, Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getSoWInfoContract();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getStationPickupRouteId();

    @DoNotStrip
    @ReactMethod
    public abstract void getStopTimeWindowString(String str, Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract double getTotalCartsCount();

    @DoNotStrip
    @ReactMethod
    public abstract void getTrIDStopMap(Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean hasInternalLegItinerary();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean hasPickupNoteIndividualScanConstraint();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean hasTippableTags();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isAbovePickupThreshold(double d2);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isAnchorPointExperienceEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isAutoAssignForGroceryEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isAutoAssignForGroceryGatingOn();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isCartScanEnabledForAmzl();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isCartScanEnabledForPubr();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isCartScanFeatureEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isCartScanLoadingGuidanceEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isCommingleGroceryGuidanceActive();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isCommingleGuidanceActive();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isDP();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isDispatchStop(String str);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isDynamicItineraryRefreshEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isExchangeStopConvertedToRegular(String str);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isHandleWithCareExperienceEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isHierarchyConfiguredToScanContainer();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isOrderIdEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isPSSDGateEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isPackageOverviewEnhancementsEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isPickupExceptionsEnabledForTransporter();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isQCForceItineraryRefreshEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isRabbitFeatureEnabled(String str);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isReadyForPickup(String str);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isReadyForRepickup(String str, boolean z2);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isScanAllBarcodeGatingEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isSeachangeEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isSwitchVehicleEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isUnifiedOrchestratorEnabled();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isValidPackageFormat(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void launchColoredSSDSortAssistGuidance(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void launchReturnsStateMachine(String str, String str2);

    @DoNotStrip
    @ReactMethod
    public abstract void markBarcodesAsSkipped(ReadableArray readableArray);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean markCommingleStageAsCompleted(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void markTrIdsAsScanned(ReadableArray readableArray);

    @DoNotStrip
    @ReactMethod
    public abstract void onRouteAccepted(String str, ReadableArray readableArray, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void removeNotification(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void removeScannableIds(ReadableArray readableArray);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean routeAssignmentExists();

    @DoNotStrip
    @ReactMethod
    public abstract void sendPickupScanSignal(String str, String str2);

    @DoNotStrip
    @ReactMethod
    public abstract void setBottomNavVisible(boolean z2);

    @DoNotStrip
    @ReactMethod
    public abstract void setNodeSoWInfoCompleted(boolean z2);

    @DoNotStrip
    @ReactMethod
    public abstract void setScannableTrs(ReadableArray readableArray);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean shouldCheckVehicleStatusAfterPickup(String str, String str2);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean shouldLaunchSoWInfo();

    @DoNotStrip
    @ReactMethod
    public abstract void shouldShowFullOverview(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void shouldShowRVPSuppressedMessage(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void shouldTakeSelfie(Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean shouldUseFIFOForLoadingGuidance();

    @DoNotStrip
    @ReactMethod
    public abstract void submitBeginTrExecutionRequest(ReadableArray readableArray, String str, boolean z2, String str2, Promise promise);
}
