package com.facebook.fbreact.specs;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes27.dex */
public abstract class NativeScriptManagerSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "ScriptManager";

    public NativeScriptManagerSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "ScriptManager";
    }

    @DoNotStrip
    @ReactMethod
    public abstract void invalidateScripts(ReadableArray readableArray, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void loadScript(String str, ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void prefetchScript(String str, ReadableMap readableMap, Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean unstable_evaluateScript(String str, String str2);
}
