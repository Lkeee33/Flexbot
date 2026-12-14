package com.amazon.lastmile.dvicmetricsmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeDvicMetricsModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "DvicMetricsModule";

    public NativeDvicMetricsModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void inspectionCompleted(ReadableMap readableMap, String str);

    @DoNotStrip
    @ReactMethod
    public abstract void inspectionCompleting(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void inspectionStarted(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void recordInspectionCompleted(String str, String str2, String str3, String str4);

    @DoNotStrip
    @ReactMethod
    public abstract void recordInspectionCompleting(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void recordInspectionStarted(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void recordUserScannedVINCode(String str, boolean z2, ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void recordUserScannedVINCodeV2(String str, boolean z2, boolean z3, boolean z4, String str2, String str3);

    @DoNotStrip
    @ReactMethod
    public abstract void recordUserTappedUIElement(String str, ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void recordUserTappedUIElementV2(String str, ReadableMap readableMap);
}
