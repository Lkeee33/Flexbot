package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public class zzbe extends zzbr implements zzcy {
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbr
    public /* bridge */ /* synthetic */ Collection zza() {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbr
    public final Collection zzd(Object obj, Collection collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new zzbm(this, obj, list, null) : new zzbq(this, obj, list, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcy
    public final List zze(Object obj) {
        Collection collectionZza = (Collection) this.zza.get(obj);
        if (collectionZza == null) {
            collectionZza = zza();
        }
        return (List) zzd(obj, collectionZza);
    }
}
