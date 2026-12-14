package com.google.mlkit.common.sdkinternal;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes15.dex */
public final class zzd extends PhantomReference {
    public final Set zza;
    public final zza zzb;

    public /* synthetic */ zzd(Cleaner cleaner, ReferenceQueue referenceQueue, Set set, zza zzaVar) {
        super(cleaner, referenceQueue);
        this.zza = set;
        this.zzb = zzaVar;
    }
}
