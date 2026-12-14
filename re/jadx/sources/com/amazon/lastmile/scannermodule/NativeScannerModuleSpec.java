package com.amazon.lastmile.scannermodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeScannerModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "ScannerModule";

    public NativeScannerModuleSpec(ReactApplicationContext reactApplicationContext) {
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
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isScanning();

    @DoNotStrip
    @ReactMethod
    public abstract void notifyBarcodeScanned(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void openNativeScanditScanner();

    @DoNotStrip
    @ReactMethod
    public abstract void releaseScanner();

    @DoNotStrip
    @ReactMethod
    public abstract void removeListeners(double d2);

    @DoNotStrip
    @ReactMethod
    public abstract void simulateExternalContextDispose();

    @DoNotStrip
    @ReactMethod
    public abstract void startScanning();

    @DoNotStrip
    @ReactMethod
    public abstract void stopScanning();

    @DoNotStrip
    @ReactMethod
    public abstract void toggleFlash();
}
