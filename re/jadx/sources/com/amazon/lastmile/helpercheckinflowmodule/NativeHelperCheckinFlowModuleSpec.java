package com.amazon.lastmile.helpercheckinflowmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeHelperCheckinFlowModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "HelperCheckinFlowModule";

    public NativeHelperCheckinFlowModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void launchNativeHelperCheckinFlow(boolean z2, boolean z3, Promise promise);
}
