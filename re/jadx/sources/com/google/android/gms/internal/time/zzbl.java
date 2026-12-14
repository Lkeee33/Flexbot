package com.google.android.gms.internal.time;

import androidx.annotation.Nullable;
import com.google.android.gms.time.trustedtime.OnNewTimeSignalAvailableListener;
import com.google.android.gms.time.trustedtime.TimeSignal;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzbl implements OnNewTimeSignalAvailableListener {
    public final /* synthetic */ zzbm zza;
    public final OnNewTimeSignalAvailableListener zzb;

    public zzbl(zzbm zzbmVar, OnNewTimeSignalAvailableListener onNewTimeSignalAvailableListener) {
        this.zza = zzbmVar;
        this.zzb = onNewTimeSignalAvailableListener;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbl) {
            return Objects.equals(this.zzb, ((zzbl) obj).zzb);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zzb);
    }

    @Override // com.google.android.gms.time.trustedtime.OnNewTimeSignalAvailableListener
    public final void onNewTimeSignalAvailable(TimeSignal timeSignal) {
        this.zzb.onNewTimeSignalAvailable(zzbm.zza(this.zza, timeSignal));
    }
}
