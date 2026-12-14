package com.amazon.lastmile.routestagingmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeRouteStagingModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RouteStagingModule";

    public NativeRouteStagingModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isPickupStopBlocked();

    @DoNotStrip
    @ReactMethod
    public abstract void isPickupStopBlockedWithParallelLoading(String str, Promise promise);
}
