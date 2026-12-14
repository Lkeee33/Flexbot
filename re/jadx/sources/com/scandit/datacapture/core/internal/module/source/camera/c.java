package com.scandit.datacapture.core.internal.module.source.camera;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f6653a;

    public c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6653a = context.getSharedPreferences("com.scandit.datacapture.camera_store", 0);
    }
}
