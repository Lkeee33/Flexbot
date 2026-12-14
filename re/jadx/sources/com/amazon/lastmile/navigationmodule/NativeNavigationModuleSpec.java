package com.amazon.lastmile.navigationmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeNavigationModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NavigationModule";

    public NativeNavigationModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void addGeofences(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void clearGeofences(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void createGeofences(ReadableMap readableMap, String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void getArrivalGeofence(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void manualOverrideDisabled(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void recordGeofenceEntryMetric(String str, String str2, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void removeGeofences(Promise promise);
}
