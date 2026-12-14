package com.google.android.play.core.splitcompat;

import java.io.IOException;
import java.util.HashSet;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzi implements zzk {
    public final /* synthetic */ HashSet zza;
    public final /* synthetic */ zzt zzb;
    public final /* synthetic */ zzn zzc;

    public zzi(zzn zznVar, HashSet hashSet, zzt zztVar) {
        this.zzc = zznVar;
        this.zza = hashSet;
        this.zzb = zztVar;
    }

    @Override // com.google.android.play.core.splitcompat.zzk
    public final void zza(ZipFile zipFile, HashSet hashSet) throws IOException {
        this.zza.addAll(zzn.zza(this.zzc, hashSet, this.zzb, zipFile));
    }
}
