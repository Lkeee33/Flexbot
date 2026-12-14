package com.amazon.lastmile.transportationmodeflowmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeTransportationModeFlowModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "TransportationModeFlowModule";

    public NativeTransportationModeFlowModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void launchNativeTransportationModeFlow(String str, Promise promise);
}
