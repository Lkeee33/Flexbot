package com.amazon.lastmile.indigotabbar;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeIndigoTabBarSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "IndigoTabBar";

    public NativeIndigoTabBarSpec(ReactApplicationContext reactApplicationContext) {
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
    public abstract void removeListeners(double d2);

    @DoNotStrip
    @ReactMethod
    public abstract void setBadge(String str, double d2);

    @DoNotStrip
    @ReactMethod
    public abstract void setSelectedTab(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void setTabBarVisible(boolean z2);
}
