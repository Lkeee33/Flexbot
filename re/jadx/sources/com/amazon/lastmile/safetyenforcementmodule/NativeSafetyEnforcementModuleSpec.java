package com.amazon.lastmile.safetyenforcementmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeSafetyEnforcementModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "SafetyEnforcementModule";

    public NativeSafetyEnforcementModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean canBlockTransporterExperience();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getEnforcementData();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void setIsInNavigationAction(boolean z2);

    @DoNotStrip
    @ReactMethod
    public abstract void setIsInStopExecution(boolean z2);
}
