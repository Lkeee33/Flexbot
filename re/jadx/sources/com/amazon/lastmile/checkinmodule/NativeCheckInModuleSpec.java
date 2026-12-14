package com.amazon.lastmile.checkinmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeCheckInModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "CheckInModule";

    public NativeCheckInModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void changeStopProgressStatus(String str, String str2, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void changeTransporterOnDutyStatus(boolean z2, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void deleteAllStops(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void finishArrivalScanFlow();

    @DoNotStrip
    @ReactMethod
    public abstract void finishCheckInFlow();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getBusinessType();

    @DoNotStrip
    @ReactMethod
    public abstract void getCheckInSyncState(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void getStartWorkStop(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void maybeLaunchAddStationWifiSSIDDialog();

    @DoNotStrip
    @ReactMethod
    public abstract void playBeepAndVibrate(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void postErrorWithCode(double d2);

    @DoNotStrip
    @ReactMethod
    public abstract void postNetworkError();

    @DoNotStrip
    @ReactMethod
    public abstract void recordCheckInMetric(String str, String str2, String str3);

    @DoNotStrip
    @ReactMethod
    public abstract void recordLocationScanEvent(String str, String str2);

    @DoNotStrip
    @ReactMethod
    public abstract void shouldExecuteIdVerification(Promise promise);
}
