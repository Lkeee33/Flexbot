package com.amazon.lastmile.sentinelmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeSentinelModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "SentinelModule";

    public NativeSentinelModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void callDispatcher();

    @DoNotStrip
    @ReactMethod
    public abstract void fetchSelfieInstructions(String str, Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getLaunchSource();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getSessionId();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean hasFrontFacingCamera();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean hasNetworkConnectivity();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isGooglePlayServicesAvailable();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isGsfUser();

    @DoNotStrip
    @ReactMethod
    public abstract void isSentinelCompleted(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void launchNativeSentinelFlow(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void markSentinelCompleted();

    @DoNotStrip
    @ReactMethod
    public abstract void performFaceSanityCheck(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void pollVerificationResult(double d2, double d3, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void updateWorkflowStatus(String str, ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void uploadSelfie(String str, String str2, Promise promise);
}
