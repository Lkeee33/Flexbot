package com.bugsnag.reactnative.performance;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes27.dex */
public abstract class NativeBugsnagPerformanceSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "BugsnagReactNativePerformance";

    public NativeBugsnagPerformanceSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap attachToNativeSDK();

    @DoNotStrip
    @ReactMethod
    public abstract void discardNativeSpan(String str, String str2, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void endNativeAppStart(double d2, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void endNativeSpan(String str, String str2, double d2, ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void exists(String str, Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getDeviceInfo();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getNativeConstants();

    @DoNotStrip
    @ReactMethod
    public abstract void isDir(String str, Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isNativePerformanceAvailable();

    @DoNotStrip
    @ReactMethod
    public abstract void ls(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void markNativeSpanEndTime(String str, String str2, double d2);

    @DoNotStrip
    @ReactMethod
    public abstract void mkdir(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void readFile(String str, String str2, Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String requestEntropy();

    @DoNotStrip
    @ReactMethod
    public abstract void requestEntropyAsync(Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap startNativeSpan(String str, ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void unlink(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void writeFile(String str, String str2, String str3, Promise promise);
}
