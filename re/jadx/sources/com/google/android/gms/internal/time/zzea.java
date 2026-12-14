package com.google.android.gms.internal.time;

import a.Q$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzea implements zzdi {
    public final zzdi zza;
    public final Object zzb;

    public zzea(zzdi zzdiVar, Object obj) {
        zzhf.zza(zzdiVar, "log site key");
        this.zza = zzdiVar;
        zzhf.zza(obj, "log site qualifier");
        this.zzb = obj;
    }

    public static zzdi zza(zzdi zzdiVar, Object obj) {
        return new zzea(zzdiVar, obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzea)) {
            return false;
        }
        zzea zzeaVar = (zzea) obj;
        return this.zza.equals(zzeaVar.zza) && this.zzb.equals(zzeaVar.zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode() ^ this.zza.hashCode();
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("SpecializedLogSiteKey{ delegate='", this.zza.toString(), "', qualifier='", this.zzb.toString(), "' }");
    }
}
