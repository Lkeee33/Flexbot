package com.amazon.lastmile.rabbitmetricsmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeRabbitMetricsModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RabbitMetricsModule";

    public NativeRabbitMetricsModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void getEmittedHomeScreenCardTRIds(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void getWorkedReservationIds(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void recordEvent(String str, ReadableMap readableMap, ReadableMap readableMap2);

    @DoNotStrip
    @ReactMethod
    public abstract void recordReturnItemHomeScreenCardLoaded(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void setEmittedHomeScreenCardTRIds(ReadableArray readableArray, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void setWorkedReservationIds(ReadableArray readableArray, Promise promise);
}
