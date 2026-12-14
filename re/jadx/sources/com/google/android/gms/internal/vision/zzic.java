package com.google.android.gms.internal.vision;

import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public final class zzic extends zzii {
    public final /* synthetic */ zzhz zzaal;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzic(zzhz zzhzVar) {
        super(zzhzVar);
        this.zzaal = zzhzVar;
    }

    @Override // com.google.android.gms.internal.vision.zzii, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzib(this.zzaal);
    }
}
