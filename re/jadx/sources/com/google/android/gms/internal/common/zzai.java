package com.google.android.gms.internal.common;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzai {
    public static Object[] zza(Object[] objArr, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                throw new NullPointerException(Util$$ExternalSyntheticOutline0.m("at index ", i3, new StringBuilder(String.valueOf(i3).length() + 9)));
            }
        }
        return objArr;
    }
}
