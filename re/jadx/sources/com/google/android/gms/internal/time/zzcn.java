package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzcn extends zzco {
    public final transient int zza;
    public final transient int zzb;
    public final /* synthetic */ zzco zzc;

    public zzcn(zzco zzcoVar, int i2, int i3) {
        this.zzc = zzcoVar;
        this.zza = i2;
        this.zzb = i3;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        zzci.zza(i2, this.zzb, "index");
        return this.zzc.get(i2 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.time.zzcl
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.time.zzcl
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.time.zzcl
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.time.zzcl
    public final Object[] zzg() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.gms.internal.time.zzco, java.util.List
    /* JADX INFO: renamed from: zzh */
    public final zzco subList(int i2, int i3) {
        zzci.zzc(i2, i3, this.zzb);
        int i4 = this.zza;
        return this.zzc.subList(i2 + i4, i3 + i4);
    }
}
