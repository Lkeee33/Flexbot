package com.amazon.lastmile.minervametricsmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeMinervaMetricsModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "MinervaMetricsModule";

    public NativeMinervaMetricsModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getAppLifecycleId();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void recordMinervaEvent(String str, String str2, ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void reportPerceivedRenderContentAppeared();

    @DoNotStrip
    @ReactMethod
    public abstract void setJourneyContext(String str, String str2, String str3, String str4);

    @DoNotStrip
    @ReactMethod
    public abstract void setJourneyCoordinates(String str, String str2);
}
