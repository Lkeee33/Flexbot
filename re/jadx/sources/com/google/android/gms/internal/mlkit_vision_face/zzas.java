package com.google.android.gms.internal.mlkit_vision_face;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzas extends zzat {
    private zzas() {
        zzbd zzbdVar = new zzbd(0);
        if (!zzbdVar.isEmpty()) {
            throw new IllegalArgumentException();
        }
        ((zzap) this).zza = zzbdVar;
    }

    public static zzas zzr() {
        return new zzas();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzae, com.google.android.gms.internal.mlkit_vision_face.zzap
    public final /* bridge */ /* synthetic */ Collection zza() {
        return new ArrayList(3);
    }
}
