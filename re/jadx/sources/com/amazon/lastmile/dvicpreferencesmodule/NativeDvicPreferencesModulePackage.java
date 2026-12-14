package com.amazon.lastmile.dvicpreferencesmodule;

import com.facebook.react.BaseReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import com.swmansion.gesturehandler.RNGestureHandlerPackage$$ExternalSyntheticLambda4;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes25.dex */
public class NativeDvicPreferencesModulePackage extends BaseReactPackage {
    private static final String MODULE_NAME = "DvicPreferencesModule";
    private static volatile ModuleFactory sFactory;

    public interface ModuleFactory {
        NativeModule create(ReactApplicationContext reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$getReactModuleInfoProvider$0() {
        HashMap map = new HashMap();
        map.put("DvicPreferencesModule", new ReactModuleInfo("DvicPreferencesModule", "DvicPreferencesModule", false, false, false, true));
        return map;
    }

    public static void setModuleFactory(ModuleFactory moduleFactory) {
        sFactory = moduleFactory;
    }

    @Override // com.facebook.react.BaseReactPackage, com.facebook.react.ReactPackage
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (!"DvicPreferencesModule".equals(str) || sFactory == null) {
            return null;
        }
        return sFactory.create(reactApplicationContext);
    }

    @Override // com.facebook.react.BaseReactPackage
    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new RNGestureHandlerPackage$$ExternalSyntheticLambda4(1);
    }
}
