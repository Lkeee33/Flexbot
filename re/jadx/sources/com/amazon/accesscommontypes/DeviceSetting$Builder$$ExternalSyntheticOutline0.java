package com.amazon.accesscommontypes;

import androidx.compose.runtime.CancellationHandle;
import com.amazon.lastmile.linkedcheckinflowmodule.NativeLinkedCheckinFlowModulePackage;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class DeviceSetting$Builder$$ExternalSyntheticOutline0 implements CancellationHandle, NativeLinkedCheckinFlowModulePackage.ModuleFactory {
    public static String m(String str, char c2, String str2, String str3) {
        return str + str2 + c2 + str3;
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, List list) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(list);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    @Override // androidx.compose.runtime.CancellationHandle
    public void cancel() {
        CancellationHandle.Companion.Empty$lambda$0();
    }

    @Override // com.amazon.lastmile.linkedcheckinflowmodule.NativeLinkedCheckinFlowModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$5(reactApplicationContext);
    }
}
