package com.amazon.rabbit.android.react;

import android.view.inputmethod.RemoveSpaceGesture;
import com.amazon.lastmile.minervametricsmodule.NativeMinervaMetricsModulePackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class NativeModuleInitializer$$ExternalSyntheticLambda21 implements NativeMinervaMetricsModulePackage.ModuleFactory {
    public static /* bridge */ /* synthetic */ RemoveSpaceGesture m(Object obj) {
        return (RemoveSpaceGesture) obj;
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, ConfigurableProvider configurableProvider) {
        configurableProvider.addAlgorithm(str3, str + str2);
        return new StringBuilder(str4);
    }

    @Override // com.amazon.lastmile.minervametricsmodule.NativeMinervaMetricsModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCoreModules$lambda$3(reactApplicationContext);
    }
}
