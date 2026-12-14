package com.google.common.io;

import android.content.IntentFilter;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class TempFileCreator$JavaNioCreator$$ExternalSyntheticLambda1 implements TempFileCreator.JavaNioCreator.PermissionSupplier {
    public static IntentFilter m(String str, String str2) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(str);
        intentFilter.addAction(str2);
        return intentFilter;
    }

    @Override // com.google.common.io.TempFileCreator.JavaNioCreator.PermissionSupplier
    /* JADX INFO: renamed from: get */
    public FileAttribute mo10112get() {
        return TempFileCreator.JavaNioCreator.lambda$static$1();
    }
}
