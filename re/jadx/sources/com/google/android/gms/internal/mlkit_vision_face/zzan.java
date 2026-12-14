package com.google.android.gms.internal.mlkit_vision_face;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzan extends zzal implements ListIterator {
    public final /* synthetic */ zzao zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzan(zzao zzaoVar) {
        super(zzaoVar);
        this.zzd = zzaoVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzan(zzao zzaoVar, int i2) {
        super(zzaoVar, ((List) zzaoVar.zzb).listIterator(i2));
        this.zzd = zzaoVar;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        zzao zzaoVar = this.zzd;
        boolean zIsEmpty = zzaoVar.isEmpty();
        zza();
        ((ListIterator) this.zza).add(obj);
        zzap.zzd(zzaoVar.zzf);
        if (zIsEmpty) {
            zzaoVar.zza();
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
