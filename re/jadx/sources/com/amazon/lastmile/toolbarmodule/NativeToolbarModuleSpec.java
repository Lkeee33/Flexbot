package com.amazon.lastmile.toolbarmodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeToolbarModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "ToolbarModule";

    public NativeToolbarModuleSpec(ReactApplicationContext reactApplicationContext) {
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
    public abstract void launchCallSupport();

    @DoNotStrip
    @ReactMethod
    public abstract void removeListeners(double d2);

    @DoNotStrip
    @ReactMethod
    public abstract void setBackButtonVisible(boolean z2);

    @DoNotStrip
    @ReactMethod
    public abstract void setChatButtonVisible(boolean z2);

    @DoNotStrip
    @ReactMethod
    public abstract void setCloseButtonVisible(boolean z2);

    @DoNotStrip
    @ReactMethod
    public abstract void setHelpOptions(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void setHelpOptionsInstructions(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void setHelpOptionsVisible(boolean z2);

    @DoNotStrip
    @ReactMethod
    public abstract void setRightButton(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void setStatusBarColor(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void setTitle(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void setTitleLogoVisible(boolean z2);

    @DoNotStrip
    @ReactMethod
    public abstract void setToolbarVisible(boolean z2);

    @DoNotStrip
    @ReactMethod
    public abstract void showHelpOptions();
}
