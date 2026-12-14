package com.facebook.react.runtime;

import com.facebook.react.bridge.NativeMap;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.google.common.io.TempFileCreator;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ReactInstance$$ExternalSyntheticLambda1 implements UIConstantsProviderBinding.DefaultEventTypesProvider, TempFileCreator.JavaNioCreator.PermissionSupplier {
    public static String m(String str, Throwable th) {
        return str + th;
    }

    public static StringBuilder m(int i2, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    @Override // com.google.common.io.TempFileCreator.JavaNioCreator.PermissionSupplier
    /* JADX INFO: renamed from: get */
    public FileAttribute mo10112get() {
        return TempFileCreator.JavaNioCreator.lambda$static$0();
    }

    @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.DefaultEventTypesProvider
    public NativeMap getDefaultEventTypes() {
        return ReactInstance._init_$lambda$0();
    }
}
