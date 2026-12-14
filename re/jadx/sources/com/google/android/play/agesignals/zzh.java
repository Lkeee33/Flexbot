package com.google.android.play.agesignals;

import androidx.annotation.Nullable;
import java.util.Date;

/* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzh extends AgeSignalsResult.Builder {
    public Integer zza;
    public Integer zzb;
    public Integer zzc;
    public Date zzd;
    public String zze;

    @Override // com.google.android.play.agesignals.AgeSignalsResult.Builder
    public final zzj build() {
        return new zzj(this.zza, this.zze, this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.play.agesignals.AgeSignalsResult.Builder
    public final zzh setUserStatus(@Nullable Integer num) {
        this.zza = num;
        return this;
    }
}
