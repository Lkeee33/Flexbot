package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzaj extends zzah implements ListIterator {
    public final /* synthetic */ zzak zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaj(zzak zzakVar) {
        super(zzakVar);
        this.zzd = zzakVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaj(zzak zzakVar, int i2) {
        super(zzakVar, ((List) zzakVar.zzb).listIterator(i2));
        this.zzd = zzakVar;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        zzak zzakVar = this.zzd;
        boolean zIsEmpty = zzakVar.isEmpty();
        zza();
        ((ListIterator) this.zza).add(obj);
        zzakVar.zzf.zzb++;
        if (zIsEmpty) {
            zzakVar.zza();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        zza();
        return ((ListIterator) this.zza).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        zza();
        return ((ListIterator) this.zza).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        zza();
        return ((ListIterator) this.zza).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        zza();
        return ((ListIterator) this.zza).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        zza();
        ((ListIterator) this.zza).set(obj);
    }
}
