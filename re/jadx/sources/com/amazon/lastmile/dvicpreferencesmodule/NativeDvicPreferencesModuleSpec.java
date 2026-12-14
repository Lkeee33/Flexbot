package com.amazon.lastmile.dvicpreferencesmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeDvicPreferencesModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "DvicPreferencesModule";

    public NativeDvicPreferencesModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getFeatureGateConfig();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean getPreTripDVICCompletedFlag();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getTransporterCountry();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getVIN();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isFirstTimeFor(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void setFirstTimeShown(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void setPreTripDVICCompletedFlag(boolean z2);

    @DoNotStrip
    @ReactMethod
    public abstract void setPreTripDVICEndedFlag(boolean z2);

    @DoNotStrip
    @ReactMethod
    public abstract void setRawInputVin(String str);
}
