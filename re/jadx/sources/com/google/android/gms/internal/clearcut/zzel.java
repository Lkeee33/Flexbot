package com.google.android.gms.internal.clearcut;

import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class zzel extends zzer {
    public final /* synthetic */ zzei zzos;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzel(zzei zzeiVar) {
        super(zzeiVar);
        this.zzos = zzeiVar;
    }

    @Override // com.google.android.gms.internal.clearcut.zzer, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzek(this.zzos);
    }
}
