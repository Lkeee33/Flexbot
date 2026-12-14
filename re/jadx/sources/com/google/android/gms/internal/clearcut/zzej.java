package com.google.android.gms.internal.clearcut;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class zzej extends zzei {
    @Override // com.google.android.gms.internal.clearcut.zzei
    public final void zzv() {
        if (!this.zzgu) {
            for (int i2 = 0; i2 < this.zzom.size(); i2++) {
                ((zzca) zzak(i2).getKey()).getClass();
            }
            Iterator it = zzds().iterator();
            while (it.hasNext()) {
                ((zzca) ((Map.Entry) it.next()).getKey()).getClass();
            }
        }
        super.zzv();
    }
}
