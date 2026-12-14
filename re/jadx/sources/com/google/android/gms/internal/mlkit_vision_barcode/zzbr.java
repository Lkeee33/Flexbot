package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class zzbr extends zzbv implements Serializable {
    public final transient zzci zza;
    public transient int zzb;

    public zzbr(zzci zzciVar) {
        zzaz.zzd(zzciVar.isEmpty());
        this.zza = zzciVar;
    }

    public static /* bridge */ /* synthetic */ void zzr(zzbr zzbrVar, Object obj) {
        Object objRemove;
        try {
            objRemove = zzbrVar.zza.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            zzbrVar.zzb -= size;
        }
    }

    public abstract Collection zza();

    public Collection zzd(Object obj, Collection collection) {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbv
    public final zzbi zzo() {
        return new zzbi(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbv
    public final zzbl zzp() {
        return new zzbl(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzdg
    public final boolean zzt(Object obj, Long l2) {
        zzci zzciVar = this.zza;
        Collection collection = (Collection) zzciVar.get(obj);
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
        zzciVar.put(obj, collectionZza);
        return true;
    }
}
