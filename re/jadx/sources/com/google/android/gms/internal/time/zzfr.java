package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzfr {
    public final zzhb zza;
    public final String zzb;

    public zzfr(zzhb zzhbVar, String str) {
        zzhf.zza(zzhbVar, "parser");
        this.zza = zzhbVar;
        zzhf.zza(str, "message");
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzfr) {
            zzfr zzfrVar = (zzfr) obj;
            if (this.zza.equals(zzfrVar.zza) && this.zzb.equals(zzfrVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode() ^ this.zza.hashCode();
    }
}
