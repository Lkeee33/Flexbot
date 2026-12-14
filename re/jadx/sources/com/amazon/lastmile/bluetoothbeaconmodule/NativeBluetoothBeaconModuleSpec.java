package com.amazon.lastmile.bluetoothbeaconmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeBluetoothBeaconModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "BluetoothBeaconModule";

    public NativeBluetoothBeaconModuleSpec(ReactApplicationContext reactApplicationContext) {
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
    public abstract void initializeBeacons(String str);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isStarted();

    @DoNotStrip
    @ReactMethod
    public abstract void removeListeners(double d2);

    @DoNotStrip
    @ReactMethod
    public abstract void restoreBeacon();

    @DoNotStrip
    @ReactMethod
    public abstract void startDetection();

    @DoNotStrip
    @ReactMethod
    public abstract void stopDetection();
}
