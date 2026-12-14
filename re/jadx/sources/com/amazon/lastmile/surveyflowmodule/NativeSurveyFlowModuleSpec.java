package com.amazon.lastmile.surveyflowmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeSurveyFlowModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "SurveyFlowModule";

    public NativeSurveyFlowModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void launchNativeSurveyFlow(String str, Promise promise);
}
