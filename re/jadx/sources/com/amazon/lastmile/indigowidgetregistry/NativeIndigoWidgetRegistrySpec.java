package com.amazon.lastmile.indigowidgetregistry;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeIndigoWidgetRegistrySpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "IndigoWidgetRegistry";

    public NativeIndigoWidgetRegistrySpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void addListener(String str);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean evaluateVisibility(String str);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void getRegisteredWidgets(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void registerWidget(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void registerWidgets(ReadableArray readableArray);

    @DoNotStrip
    @ReactMethod
    public abstract void removeListeners(double d2);

    @DoNotStrip
    @ReactMethod
    public abstract void unregisterWidget(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void updateWidgetData(String str, String str2);

    @DoNotStrip
    @ReactMethod
    public abstract void updateWidgetVisibility(String str, boolean z2);
}
