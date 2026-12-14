package com.google.android.gms.internal.time;

import androidx.annotation.VisibleForTesting;
import java.util.Objects;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzbi {
    public final /* synthetic */ zzbj zza;
    public final zzax zzb;
    public final zzau zzc;

    @VisibleForTesting
    public zzbi(zzbj zzbjVar, zzax zzaxVar, final zzau zzauVar) {
        this.zza = zzbjVar;
        Objects.requireNonNull(zzaxVar);
        this.zzb = zzaxVar;
        this.zzc = zzauVar;
        zzaxVar.zzd(new zzbc() { // from class: com.google.android.gms.internal.time.zzbh
            @Override // com.google.android.gms.internal.time.zzbc
            public final void zza(zzaw zzawVar) {
                zzauVar.zzf(zzawVar);
            }
        });
    }

    public final String toString() {
        String str;
        synchronized (this.zza.zzc) {
            str = "ShareableTimeSignalSupplierAdapter{ShareableTimeSignalSupplierManager.this=" + this.zza.toString() + ",delegate=" + String.valueOf(this.zzb) + ", internalListenersManager=" + String.valueOf(this.zzc) + VectorFormat.DEFAULT_SUFFIX;
        }
        return str;
    }
}
