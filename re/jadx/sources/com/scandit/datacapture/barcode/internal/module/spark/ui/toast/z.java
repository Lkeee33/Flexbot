package com.scandit.datacapture.barcode.internal.module.spark.ui.toast;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f5479a = new Handler(Looper.getMainLooper());

    public static final void a(Function0 onTimeout) {
        Intrinsics.checkNotNullParameter(onTimeout, "$onTimeout");
        onTimeout.invoke();
    }
}
