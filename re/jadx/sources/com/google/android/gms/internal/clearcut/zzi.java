package com.google.android.gms.internal.clearcut;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes8.dex */
public final class zzi extends zzg {
    public final /* synthetic */ zzh zzap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzi(zzh zzhVar) {
        super(0);
        this.zzap = zzhVar;
    }

    @Override // com.google.android.gms.internal.clearcut.zzg, com.google.android.gms.internal.clearcut.zzl
    public final void zza(Status status) {
        this.zzap.setResult(status);
    }
}
