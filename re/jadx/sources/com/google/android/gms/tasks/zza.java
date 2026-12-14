package com.google.android.gms.tasks;

import android.graphics.Matrix;
import com.google.android.gms.internal.mlkit_vision_text_common.zzvb;
import com.google.mlkit.vision.text.Text;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.2 */
/* JADX INFO: loaded from: classes10.dex */
public final class zza implements OnSuccessListener, com.google.android.gms.internal.mlkit_vision_text_common.zzu {
    public final /* synthetic */ Object zza;

    public /* synthetic */ zza(Object obj) {
        this.zza = obj;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((zzs) this.zza).zza.zza.zzc();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzu
    public Object zza(Object obj) {
        return new Text.Element((zzvb) obj, (Matrix) this.zza);
    }
}
