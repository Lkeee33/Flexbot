package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzao extends zzap {
    private zzao() {
        zzba zzbaVar = new zzba(0);
        if (!zzbaVar.isEmpty()) {
            throw new IllegalArgumentException();
        }
        ((zzal) this).zza = zzbaVar;
    }

    public static zzao zzp() {
        return new zzao();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzaa, com.google.android.gms.internal.mlkit_vision_text_common.zzal
    public final /* bridge */ /* synthetic */ Collection zza() {
        return new ArrayList(3);
    }
}
