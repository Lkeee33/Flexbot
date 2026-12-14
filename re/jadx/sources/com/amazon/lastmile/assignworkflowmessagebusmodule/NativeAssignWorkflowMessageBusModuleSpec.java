package com.amazon.lastmile.assignworkflowmessagebusmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeAssignWorkflowMessageBusModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "AssignWorkflowMessageBusModule";

    public NativeAssignWorkflowMessageBusModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void addListener(String str);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void getOfferExpirationEpochSeconds(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void launchBlockExtensionOfferDetails();

    @DoNotStrip
    @ReactMethod
    public abstract void rejectExtensionOffer(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void removeListeners(double d2);

    @DoNotStrip
    @ReactMethod
    public abstract void startExtensionOfferQuerying();

    @DoNotStrip
    @ReactMethod
    public abstract void startQuerying(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void stopExtensionOfferQuerying();

    @DoNotStrip
    @ReactMethod
    public abstract void stopQuerying();
}
