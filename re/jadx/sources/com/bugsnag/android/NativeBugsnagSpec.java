package com.bugsnag.android;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes27.dex */
public abstract class NativeBugsnagSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "BugsnagReactNative";

    public NativeBugsnagSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void addFeatureFlag(String str, String str2);

    @DoNotStrip
    @ReactMethod
    public abstract void addFeatureFlags(ReadableArray readableArray);

    @DoNotStrip
    @ReactMethod
    public abstract void addMetadata(String str, ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void clearFeatureFlag(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void clearFeatureFlags();

    @DoNotStrip
    @ReactMethod
    public abstract void clearMetadata(String str, String str2);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap configure(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void configureAsync(ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean dispatch(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void dispatchAsync(ReadableMap readableMap, Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getPayloadInfo(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void getPayloadInfoAsync(ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void leaveBreadcrumb(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void pauseSession();

    @DoNotStrip
    @ReactMethod
    public abstract void resumeSession();

    @DoNotStrip
    @ReactMethod
    public abstract void resumeSessionOnStartup();

    @DoNotStrip
    @ReactMethod
    public abstract void startSession();

    @DoNotStrip
    @ReactMethod
    public abstract void updateCodeBundleId(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void updateContext(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void updateGroupingDiscriminator(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void updateUser(String str, String str2, String str3);
}
