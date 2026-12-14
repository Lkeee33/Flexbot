package com.amazon.rabbit.android.react;

import com.amazon.identity.auth.device.o7;
import com.amazon.lastmile.returnsmodule.NativeReturnsModulePackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class NativeModuleInitializer$$ExternalSyntheticLambda42 implements NativeReturnsModulePackage.ModuleFactory {
    public static TypeToken m(Gson gson, String str, TypeToken typeToken, String str2, Class cls) {
        Intrinsics.checkNotNullParameter(gson, str);
        Intrinsics.checkNotNullParameter(typeToken, str2);
        return TypeToken.get(cls);
    }

    public static void m(String str, String str2, String str3) {
        o7.a(str3, str + str2);
    }

    @Override // com.amazon.lastmile.returnsmodule.NativeReturnsModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$17(reactApplicationContext);
    }
}
