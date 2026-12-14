package com.amazon.lastmile.dvicphotomodule;

import android.util.Log;
import com.facebook.react.BaseReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes25.dex */
public class NativeDvicPhotoModulePackage extends BaseReactPackage {
    private static final String MODULE_NAME = "DvicPhotoModule";
    private static final String TAG = "DvicPhotoModule";
    private static volatile ModuleFactory sFactory;

    public interface ModuleFactory {
        NativeModule create(ReactApplicationContext reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$getReactModuleInfoProvider$0() {
        HashMap map = new HashMap();
        map.put(NativeDvicPhotoModuleSpec.NAME, new ReactModuleInfo(NativeDvicPhotoModuleSpec.NAME, NativeDvicPhotoModuleSpec.NAME, false, false, false, true));
        return map;
    }

    public static void setModuleFactory(ModuleFactory moduleFactory) {
        sFactory = moduleFactory;
    }

    @Override // com.facebook.react.BaseReactPackage, com.facebook.react.ReactPackage
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (NativeDvicPhotoModuleSpec.NAME.equals(str) && sFactory != null) {
            return sFactory.create(reactApplicationContext);
        }
        if (!NativeDvicPhotoModuleSpec.NAME.equals(str)) {
            return null;
        }
        Log.e(NativeDvicPhotoModuleSpec.NAME, "getModule — factory not set, module will be null");
        return null;
    }

    @Override // com.facebook.react.BaseReactPackage
    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new NativeDvicPhotoModulePackage$$ExternalSyntheticLambda0();
    }
}
