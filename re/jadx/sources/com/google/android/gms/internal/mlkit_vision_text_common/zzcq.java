package com.google.android.gms.internal.mlkit_vision_text_common;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzcq {
    public static int zza(int i2, int i3, int i4) {
        return Math.min(Math.max(i2, i3), LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    }
}
