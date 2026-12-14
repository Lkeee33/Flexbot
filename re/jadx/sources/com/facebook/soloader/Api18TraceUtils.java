package com.facebook.soloader;

import android.annotation.TargetApi;

/* JADX INFO: loaded from: classes5.dex */
@DoNotOptimize
@TargetApi(18)
class Api18TraceUtils {
    private static final int MAX_SECTION_NAME_LENGTH = 127;

    public static void beginTraceSection(String str, String str2, String str3) {
        if ((str + str2 + str3).length() <= 127 || str2 == null) {
            return;
        }
        str2.substring(0, (127 - str.length()) - str3.length());
    }

    public static void endSection() {
    }
}
