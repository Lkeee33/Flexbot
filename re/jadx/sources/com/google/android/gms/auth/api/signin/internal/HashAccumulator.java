package com.google.android.gms.auth.api.signin.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes6.dex */
public class HashAccumulator {

    @VisibleForTesting
    static int zaa = 31;
    public int zab = 1;

    @NonNull
    public final void addObject(@Nullable Object obj) {
        this.zab = (zaa * this.zab) + (obj == null ? 0 : obj.hashCode());
    }

    @NonNull
    public final void zaa(boolean z2) {
        this.zab = (zaa * this.zab) + (z2 ? 1 : 0);
    }
}
