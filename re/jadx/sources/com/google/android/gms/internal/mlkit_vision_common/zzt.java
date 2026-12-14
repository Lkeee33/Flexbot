package com.google.android.gms.internal.mlkit_vision_common;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzt {
    public static Object[] zza(Object[] objArr, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                throw new NullPointerException(j$a$$ExternalSyntheticOutline1.m(i3, "at index "));
            }
        }
        return objArr;
    }
}
