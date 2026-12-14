package com.amazon.lastmile.navigationmodule;

import com.facebook.react.BaseReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import com.facebook.react.uimanager.ViewManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes25.dex */
public class NativeNavigationModulePackage extends BaseReactPackage {
    private static final String MODULE_NAME = "NavigationModule";
    private static volatile ModuleFactory sFactory;
    private static volatile ViewManagerFactory sViewManagerFactory;

    public interface ModuleFactory {
        NativeModule create(ReactApplicationContext reactApplicationContext);
    }

    public interface ViewManagerFactory {
        List<ViewManager> create(ReactApplicationContext reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$getReactModuleInfoProvider$0() {
        HashMap map = new HashMap();
        map.put("NavigationModule", new ReactModuleInfo("NavigationModule", "NavigationModule", false, false, false, true));
        return map;
    }

    public static void setModuleFactory(ModuleFactory moduleFactory) {
        sFactory = moduleFactory;
    }

    public static void setViewManagerFactory(ViewManagerFactory viewManagerFactory) {
        sViewManagerFactory = viewManagerFactory;
    }

    @Override // com.facebook.react.BaseReactPackage, com.facebook.react.ReactPackage
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        ViewManagerFactory viewManagerFactory = sViewManagerFactory;
        return viewManagerFactory != null ? viewManagerFactory.create(reactApplicationContext) : Collections.EMPTY_LIST;
    }

    @Override // com.facebook.react.BaseReactPackage, com.facebook.react.ReactPackage
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (!"NavigationModule".equals(str) || sFactory == null) {
            return null;
        }
        return sFactory.create(reactApplicationContext);
    }

    @Override // com.facebook.react.BaseReactPackage
    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new NativeNavigationModulePackage$$ExternalSyntheticLambda0();
    }
}
