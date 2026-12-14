package com.google.android.gms.vision;

import android.util.SparseArray;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes10.dex */
@VisibleForTesting
public final class zzc {
    private static final Object lock = new Object();
    private static int zzau;
    public final SparseArray<Integer> zzav = new SparseArray<>();
    public final SparseArray<Integer> zzaw = new SparseArray<>();

    public final int zzb(int i2) {
        synchronized (lock) {
            try {
                Integer num = this.zzav.get(i2);
                if (num != null) {
                    return num.intValue();
                }
                int i3 = zzau;
                zzau = i3 + 1;
                this.zzav.append(i2, Integer.valueOf(i3));
                this.zzaw.append(i3, Integer.valueOf(i2));
                return i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
