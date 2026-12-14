package com.amazon.lastmile.journeyidentitymodule;

import com.facebook.react.BaseReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes25.dex */
public class NativeJourneyIdentityModulePackage extends BaseReactPackage {
    private static final String MODULE_NAME = "JourneyIdentityModule";
    private static volatile ModuleFactory sFactory;

    public interface ModuleFactory {
        NativeModule create(ReactApplicationContext reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$getReactModuleInfoProvider$0() {
        HashMap map = new HashMap();
        map.put("JourneyIdentityModule", new ReactModuleInfo("JourneyIdentityModule", "JourneyIdentityModule", false, false, false, true));
        return map;
    }

    public static void setModuleFactory(ModuleFactory moduleFactory) {
        sFactory = moduleFactory;
    }

    @Override // com.facebook.react.BaseReactPackage, com.facebook.react.ReactPackage
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (!"JourneyIdentityModule".equals(str) || sFactory == null) {
            return null;
        }
        return sFactory.create(reactApplicationContext);
    }

    @Override // com.facebook.react.BaseReactPackage
    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new NativeJourneyIdentityModulePackage$$ExternalSyntheticLambda0();
    }
}
