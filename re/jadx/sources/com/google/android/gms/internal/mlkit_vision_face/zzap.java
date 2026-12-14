package com.google.android.gms.internal.mlkit_vision_face;

import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzap extends zzar implements Serializable {
    public transient zzbd zza;
    public transient int zzb;

    public static /* synthetic */ int zzd(zzap zzapVar) {
        int i2 = zzapVar.zzb;
        zzapVar.zzb = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int zze(zzap zzapVar) {
        int i2 = zzapVar.zzb;
        zzapVar.zzb = i2 - 1;
        return i2;
    }

    public static /* synthetic */ int zzf(zzap zzapVar, int i2) {
        int i3 = zzapVar.zzb + i2;
        zzapVar.zzb = i3;
        return i3;
    }

    public static /* synthetic */ int zzg(zzap zzapVar, int i2) {
        int i3 = zzapVar.zzb - i2;
        zzapVar.zzb = i3;
        return i3;
    }

    public static /* synthetic */ void zzm(zzap zzapVar, Object obj) {
        Object objRemove;
        zzbd zzbdVar = zzapVar.zza;
        zzbdVar.getClass();
        try {
            objRemove = zzbdVar.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            zzapVar.zzb -= size;
        }
    }

    public abstract Collection zza();

    public Collection zzb(Object obj, Collection collection) {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzar
    public final zzah zzk() {
        return new zzah(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzar
    public final zzaj zzl() {
        return new zzaj(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzca
    public final boolean zzo(zzdn zzdnVar, Long l2) {
        zzbd zzbdVar = this.zza;
        Collection collection = (Collection) zzbdVar.get(zzdnVar);
        if (collection != null) {
            if (!collection.add(l2)) {
                return false;
            }
            this.zzb++;
            return true;
        }
        Collection collectionZza = zza();
        if (!collectionZza.add(l2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.zzb++;
        zzbdVar.put(zzdnVar, collectionZza);
        return true;
    }
}
