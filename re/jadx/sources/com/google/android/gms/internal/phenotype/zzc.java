package com.google.android.gms.internal.phenotype;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes10.dex */
public final class zzc implements zzb, IInterface {
    public final IBinder zza;

    public zzc(IBinder iBinder) {
        this.zza = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zza;
    }
}
