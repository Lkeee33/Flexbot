package com.google.android.gms.internal.clearcut;

import android.database.ContentObserver;

/* JADX INFO: loaded from: classes8.dex */
public final class zzac extends ContentObserver {
    public final /* synthetic */ zzab zzdm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzac(zzab zzabVar) {
        super(null);
        this.zzdm = zzabVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2) {
        zzab zzabVar = this.zzdm;
        synchronized (zzabVar.zzdh) {
            zzabVar.zzdi = null;
        }
        zzab.zza(this.zzdm);
    }
}
