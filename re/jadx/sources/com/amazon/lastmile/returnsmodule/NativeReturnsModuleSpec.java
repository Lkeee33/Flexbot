package com.amazon.lastmile.returnsmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeReturnsModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "ReturnsModule";

    public NativeReturnsModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void getRTSHomeScreenTasks(String str, Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getReturnsConfig();

    @DoNotStrip
    @ReactMethod
    public abstract void recordItineraryAction(String str, ReadableArray readableArray, double d2, double d3, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void setStartOfWorkReturnFlowCompleted();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean shouldLaunchStartOfWork();
}
