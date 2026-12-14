package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzfu;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class zzfu<M extends zzfu<M>> extends zzfz {
    public zzfw zzrj;

    @Override // com.google.android.gms.internal.clearcut.zzfz
    public void zza(zzfs zzfsVar) throws IOException {
        zzfw zzfwVar = this.zzrj;
        if (zzfwVar == null) {
            return;
        }
        zzfwVar.getClass();
    }

    @Override // com.google.android.gms.internal.clearcut.zzfz
    public int zzen() {
        zzfw zzfwVar = this.zzrj;
        if (zzfwVar != null) {
            zzfwVar.getClass();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfz
    /* JADX INFO: renamed from: zzeo, reason: merged with bridge method [inline-methods] */
    public M clone() throws CloneNotSupportedException {
        M m2 = (M) super.clone();
        zzfy.zza(this, m2);
        return m2;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfz
    /* JADX INFO: renamed from: zzep */
    public /* synthetic */ zzfz clone() throws CloneNotSupportedException {
        return (zzfu) clone();
    }
}
