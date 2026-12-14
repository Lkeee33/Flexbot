package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzal extends zzan implements Serializable {
    public transient zzba zza;
    public transient int zzb;

    public static /* bridge */ /* synthetic */ void zzk(zzal zzalVar, Object obj) {
        Object objRemove;
        zzba zzbaVar = zzalVar.zza;
        zzbaVar.getClass();
        try {
            objRemove = zzbaVar.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            zzalVar.zzb -= size;
        }
    }

    public abstract Collection zza();

    public Collection zzb(Object obj, Collection collection) {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzan
    public final zzad zzh() {
        return new zzad(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzan
    public final zzaf zzi() {
        return new zzaf(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzcc
    public final boolean zzm(zzes zzesVar, Long l2) {
        zzba zzbaVar = this.zza;
        Collection collection = (Collection) zzbaVar.get(zzesVar);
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
        zzbaVar.put(zzesVar, collectionZza);
        return true;
    }
}
