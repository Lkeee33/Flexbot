package com.google.android.play.core.splitcompat;

import java.io.IOException;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzh implements zzk {
    public final /* synthetic */ zzt zza;
    public final /* synthetic */ HashSet zzb;
    public final /* synthetic */ AtomicBoolean zzc;
    public final /* synthetic */ zzn zzd;

    public zzh(zzn zznVar, zzt zztVar, HashSet hashSet, AtomicBoolean atomicBoolean) {
        this.zzd = zznVar;
        this.zza = zztVar;
        this.zzb = hashSet;
        this.zzc = atomicBoolean;
    }

    @Override // com.google.android.play.core.splitcompat.zzk
    public final void zza(ZipFile zipFile, HashSet hashSet) throws IOException {
        this.zzd.zzf(this.zza, hashSet, new zzg(this));
    }
}
