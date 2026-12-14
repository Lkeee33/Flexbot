package com.google.android.gms.internal.mlkit_vision_face;

import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.business.localrushretail.LocalRushRetailHelper;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zznq extends zznt {
    public final String zza;
    public final boolean zzb;
    public final int zzc;

    public /* synthetic */ zznq(String str, boolean z2, int i2) {
        this.zza = str;
        this.zzb = z2;
        this.zzc = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zznt)) {
            return false;
        }
        zznt zzntVar = (zznt) obj;
        return this.zza.equals(zzntVar.zzb()) && this.zzb == zzntVar.zzc() && this.zzc == zzntVar.zza();
    }

    public final int hashCode() {
        return this.zzc ^ ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ (true != this.zzb ? 1237 : LocalRushRetailHelper.INTENT_BROADCAST_REQ_CODE)) * 1000003);
    }

    public final String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.zzc, AppLaunchChecker$$ExternalSyntheticOutline0.m("MLKitLoggingOptions{libraryName=", this.zza, ", enableFirelog=", ", firelogEventType=", this.zzb));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zznt
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zznt
    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zznt
    public final boolean zzc() {
        return this.zzb;
    }
}
