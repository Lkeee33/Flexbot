package com.swmansion.gesturehandler;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes19.dex */
public abstract class NativeRNGestureHandlerModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNGestureHandlerModule";

    public NativeRNGestureHandlerModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void attachGestureHandler(double d2, double d3, double d4);

    @DoNotStrip
    @ReactMethod
    public abstract void configureRelations(double d2, ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void createGestureHandler(String str, double d2, ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void dropGestureHandler(double d2);

    @DoNotStrip
    @ReactMethod
    public abstract void flushOperations();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNGestureHandlerModule";
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean installUIRuntimeBindings();

    @DoNotStrip
    @ReactMethod
    public abstract void setGestureHandlerConfig(double d2, ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void updateGestureHandlerConfig(double d2, ReadableMap readableMap);
}
