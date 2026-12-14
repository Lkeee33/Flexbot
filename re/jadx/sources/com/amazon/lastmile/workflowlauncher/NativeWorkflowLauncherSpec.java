package com.amazon.lastmile.workflowlauncher;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeWorkflowLauncherSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "WorkflowLauncher";

    public NativeWorkflowLauncherSpec(ReactApplicationContext reactApplicationContext) {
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
    public abstract void getSupportedWorkflows(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void launch(String str, String str2);

    @DoNotStrip
    @ReactMethod
    public abstract void removeListeners(double d2);
}
