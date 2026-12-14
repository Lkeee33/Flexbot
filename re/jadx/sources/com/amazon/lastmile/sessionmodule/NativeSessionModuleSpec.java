package com.amazon.lastmile.sessionmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeSessionModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "SessionModule";

    public NativeSessionModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void addListener(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void consumePendingBlockPlusDeepLink(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void forceSyncSession(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void getCachedTransporterSession(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void getIsNFCScanRequired(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void getIsQrScanRequired(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void getTransporterSession(Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isLinkedCheckinRequired();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isPairWithDriverSessionConfigSet();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isPairWithHelperSessionConfigSet();

    @DoNotStrip
    @ReactMethod
    public abstract void removeListeners(double d2);

    @DoNotStrip
    @ReactMethod
    public abstract void shouldLaunchIronhideCheckinWorkflow(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void shouldLaunchRobotCheckinWorkflow(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void updateSessionWithQrScan(String str, boolean z2, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void validateNFCScan(String str, Promise promise);
}
