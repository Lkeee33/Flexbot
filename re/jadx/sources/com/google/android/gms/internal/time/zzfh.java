package com.google.android.gms.internal.time;

import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzfh extends AbstractSet {
    public final /* synthetic */ zzfj zza;

    public zzfh(zzfj zzfjVar) {
        this.zza = zzfjVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzfg(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.zzd;
    }
}
