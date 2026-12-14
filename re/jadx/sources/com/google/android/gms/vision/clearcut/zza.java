package com.google.android.gms.vision.clearcut;

import com.google.android.gms.internal.vision.zzdu;

/* JADX INFO: loaded from: classes10.dex */
public final class zza implements Runnable {
    public final /* synthetic */ int zzbr;
    public final /* synthetic */ zzdu zzbs;
    public final /* synthetic */ DynamiteClearcutLogger zzbt;

    public zza(DynamiteClearcutLogger dynamiteClearcutLogger, int i2, zzdu zzduVar) {
        this.zzbt = dynamiteClearcutLogger;
        this.zzbr = i2;
        this.zzbs = zzduVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzbt.zzbq.zzb(this.zzbr, this.zzbs);
    }
}
