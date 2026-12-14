package com.google.android.gms.internal.time;

import a.C0742g$$ExternalSyntheticOutline0;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public class zzdq {
    public final String zza;
    public final Class zzb;
    public final boolean zzc;
    public final boolean zzd;
    public final long zze;

    public zzdq(String str, Class cls, boolean z2, boolean z3) {
        zzhf.zzb(str);
        this.zza = str;
        this.zzb = cls;
        this.zzc = z2;
        this.zzd = z3;
        int iIdentityHashCode = System.identityHashCode(this);
        long j2 = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            j2 |= 1 << (iIdentityHashCode & 63);
            iIdentityHashCode >>>= 6;
        }
        this.zze = j2;
    }

    public static zzdq zzd(String str, Class cls) {
        return new zzdq(str, cls, false, false);
    }

    public final String toString() {
        String name = getClass().getName();
        return C0742g$$ExternalSyntheticOutline0.m(C0742g$$ExternalSyntheticOutline0.m(name, "/"), this.zza, "[", this.zzb.getName(), "]");
    }

    public void zza(Iterator it, zzem zzemVar) {
        while (it.hasNext()) {
            zzb(it.next(), zzemVar);
        }
    }

    public void zzb(Object obj, zzem zzemVar) {
        zzemVar.zza(obj, this.zza);
    }
}
