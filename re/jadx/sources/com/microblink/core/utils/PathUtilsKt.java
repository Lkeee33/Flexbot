package com.microblink.core.utils;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class PathUtilsKt {
    public static final String localFilesPath(Context context, String subDir) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(subDir, "subDir");
        return context.getFilesDir().getAbsolutePath() + '/' + subDir;
    }
}
