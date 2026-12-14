package androidx.fragment.app;

import android.os.Bundle;
import com.amazon.lastmile.routestagingmodule.NativeRouteStagingModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.datatransport.runtime.retries.RetryStrategy;
import com.google.firebase.inject.Deferred$DeferredHandler;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class BackStackRecord$$ExternalSyntheticOutline0 implements NativeRouteStagingModulePackage.ModuleFactory, RetryStrategy, Deferred$DeferredHandler {
    public static Bundle m(String str, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z2);
        return bundle;
    }

    public static StringBuilder m(double d2, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(d2);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder m(int i2, String str) {
        StringBuilder sb = new StringBuilder(i2);
        sb.append(str);
        return sb;
    }

    @Override // com.amazon.lastmile.routestagingmodule.NativeRouteStagingModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$16(reactApplicationContext);
    }
}
