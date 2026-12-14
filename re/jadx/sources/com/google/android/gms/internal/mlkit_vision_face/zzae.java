package com.google.android.gms.internal.mlkit_vision_face;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public class zzae extends zzap implements zzbs {
    @Override // com.google.android.gms.internal.mlkit_vision_face.zzap
    public /* bridge */ /* synthetic */ Collection zza() {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzap
    public final Collection zzb(Object obj, Collection collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new zzak(this, obj, list, null) : new zzao(this, obj, list, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzbs
    public final zzao zzc(Object obj) {
        Collection collectionZza = (Collection) ((zzap) this).zza.get(obj);
        if (collectionZza == null) {
            collectionZza = zza();
        }
        return (zzao) zzb(obj, collectionZza);
    }
}
