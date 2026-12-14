package com.amazon.lastmile.dvicpersistencemodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeDvicPersistenceModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "DvicPersistenceModule";

    public NativeDvicPersistenceModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void clearDriverToVehicleLink();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getDriverToVehicleLink();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isD2VRequired();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isPostTripDVICRequired();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isPreTripDVICRequired();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isSwitchVehicleRequired();

    @DoNotStrip
    @ReactMethod
    public abstract void linkDriverToVehicle(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void persistDriverToVehicleLinkFromPreTripResults(String str, String str2, String str3);

    @DoNotStrip
    @ReactMethod
    public abstract void persistScannedEncodedKey(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void submitInspectionReport(ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean validateInputVINFormat(String str);
}
