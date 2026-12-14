package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public class zzaa extends zzal implements zzbp {
    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzal
    public /* bridge */ /* synthetic */ Collection zza() {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzal
    public final Collection zzb(Object obj, Collection collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new zzag(this, obj, list, null) : new zzak(this, obj, list, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzbp
    public final List zzc(Object obj) {
        Collection collectionZza = (Collection) ((zzal) this).zza.get(obj);
        if (collectionZza == null) {
            collectionZza = zza();
        }
        return (List) zzb(obj, collectionZza);
    }
}
