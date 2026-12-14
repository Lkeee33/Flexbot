package com.amazon.lastmile.schedulingmodule;

import com.facebook.react.BaseReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes25.dex */
public class NativeSchedulingModulePackage extends BaseReactPackage {
    private static final String MODULE_NAME = "SchedulingModule";
    private static volatile ModuleFactory sFactory;

    public interface ModuleFactory {
        NativeModule create(ReactApplicationContext reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$getReactModuleInfoProvider$0() {
        HashMap map = new HashMap();
        map.put("SchedulingModule", new ReactModuleInfo("SchedulingModule", "SchedulingModule", false, false, false, true));
        return map;
    }

    public static void setModuleFactory(ModuleFactory moduleFactory) {
        sFactory = moduleFactory;
    }

    @Override // com.facebook.react.BaseReactPackage, com.facebook.react.ReactPackage
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (!"SchedulingModule".equals(str) || sFactory == null) {
            return null;
        }
        return sFactory.create(reactApplicationContext);
    }

    @Override // com.facebook.react.BaseReactPackage
    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new NativeSchedulingModulePackage$$ExternalSyntheticLambda0();
    }
}
