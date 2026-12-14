package com.amazon.lastmile.pioneermanifestsignaturemodule;

import com.facebook.react.BaseReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes25.dex */
public class NativePioneerManifestSignatureModulePackage extends BaseReactPackage {
    private static final String MODULE_NAME = "PioneerManifestSignatureModule";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$getReactModuleInfoProvider$0() {
        HashMap map = new HashMap();
        map.put("PioneerManifestSignatureModule", new ReactModuleInfo("PioneerManifestSignatureModule", "PioneerManifestSignatureModule", false, false, false, true));
        return map;
    }

    @Override // com.facebook.react.BaseReactPackage, com.facebook.react.ReactPackage
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if ("PioneerManifestSignatureModule".equals(str)) {
            return new NativePioneerManifestSignatureModule(reactApplicationContext);
        }
        return null;
    }

    @Override // com.facebook.react.BaseReactPackage
    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new NativePioneerManifestSignatureModulePackage$$ExternalSyntheticLambda0();
    }
}
