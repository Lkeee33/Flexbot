package com.scandit.datacapture.core.internal.module.utils;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes19.dex */
public abstract class k {
    public static final void a(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.i("sdc-core", new Regex("[\u0000-\u001f\u007f]").replace(new Regex("[\r\n]").replace(message, " "), ""));
    }

    public static final void a(String message, Exception e2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(e2, "e");
        Log.e("sdc-core", new Regex("[\u0000-\u001f\u007f]").replace(new Regex("[\r\n]").replace(message, " "), ""));
        e2.printStackTrace();
    }
}
