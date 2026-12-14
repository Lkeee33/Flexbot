package com.google.android.gms.internal.time;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzgd extends zzfs {
    public final String zza;
    public final Level zzb;
    public final Set zzc;
    public final zzfb zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgd(String str) {
        super(str);
        Level level = Level.ALL;
        Set set = zzgf.zza;
        zzfb zzfbVar = zzgf.zzb;
        this.zza = "";
        this.zzb = level;
        this.zzc = set;
        this.zzd = zzfbVar;
    }

    @Override // com.google.android.gms.internal.time.zzep
    public final void zzb(zzdf zzdfVar) {
        String str = (String) zzdfVar.zzg().zzc(zzeg.zza);
        if (str == null) {
            str = super.zza;
        }
        if (str == null) {
            if (zzdfVar.zze == null) {
                throw new IllegalStateException("cannot request log site information prior to postProcess()");
            }
            str = "<unknown class>";
        }
        zzgf.zzi(zzdfVar, zzfx.zza(this.zza, str, true), 2, this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.time.zzep
    public final boolean zzc(Level level) {
        return true;
    }
}
