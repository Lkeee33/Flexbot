package com.google.android.gms.internal.clearcut;

import android.content.SharedPreferences;
import com.withpersona.sdk2.commonmark.internal.util.Escaping;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class zzaz$$ExternalSyntheticOutline0 implements Escaping.Replacer {
    public static String m(String str, int i2, int i3, int i4, String str2) {
        StringBuilder sb = new StringBuilder(i2);
        sb.append(str);
        sb.append(i3);
        sb.append(str2);
        sb.append(i4);
        return sb.toString();
    }

    public static void m(SharedPreferences sharedPreferences) {
        sharedPreferences.edit().clear().apply();
    }

    @Override // com.withpersona.sdk2.commonmark.internal.util.Escaping.Replacer
    public void replace(String str, StringBuilder sb) {
        Escaping.lambda$static$1(str, sb);
    }
}
