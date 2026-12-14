package com.amazon.lastmile.routeassignmentmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeRouteAssignmentModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RouteAssignmentModule";

    public NativeRouteAssignmentModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void addListener(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void assignRoute(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void clearCommingledStages();

    @DoNotStrip
    @ReactMethod
    public abstract void executeRouteAssignmentCompletionTasks(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void getAutoAssignPickupStop(Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getCommingledType();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RouteAssignmentModule";
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getRouteAssignmentTaskState();

    @DoNotStrip
    @ReactMethod
    public abstract void getRouteNumber(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void getStagingLocation(Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean hasRouteData();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean hasStops();

    @DoNotStrip
    @ReactMethod
    public abstract void initializeCommingleGuidanceIfRequired();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isCommingledRouteGatingEnabled();

    @DoNotStrip
    @ReactMethod
    public abstract void removeListeners(double d2);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean routeHasDepartureSetDetails();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean routeIsCommingled();

    @DoNotStrip
    @ReactMethod
    public abstract void setToolbarTitle(String str);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean shouldExecuteAutoAssign();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean shouldExecuteRouteAssignment();

    @DoNotStrip
    @ReactMethod
    public abstract void shouldForceIndividualScan(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void syncItinerary(boolean z2, Promise promise);
}
