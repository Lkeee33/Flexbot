package com.russhwolf.settings;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoArg.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class NoArgKt {
    private static Context appContext;

    public static final Settings Settings() {
        Context context = appContext;
        Intrinsics.checkNotNull(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        Intrinsics.checkNotNull(sharedPreferences);
        return new SharedPreferencesSettings(sharedPreferences);
    }
}
