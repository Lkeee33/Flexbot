package com.google.android.gms.internal.time;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzgx extends zzgv {
    private static final Map zza;
    public final zzej zzb;

    static {
        EnumMap enumMap = new EnumMap(zzej.class);
        for (zzej zzejVar : zzej.values()) {
            zzgx[] zzgxVarArr = new zzgx[10];
            for (int i2 = 0; i2 < 10; i2++) {
                zzgxVarArr[i2] = new zzgx(i2, zzejVar, zzek.zzf());
            }
            enumMap.put(zzejVar, zzgxVarArr);
        }
        zza = Collections.unmodifiableMap(enumMap);
    }

    public zzgx(int i2, zzej zzejVar, zzek zzekVar) {
        super(zzekVar, i2);
        zzhf.zza(zzejVar, "format char");
        this.zzb = zzejVar;
        if (zzekVar.zzj()) {
            zzejVar.zze();
            return;
        }
        int iZza = zzejVar.zza();
        iZza = zzekVar.zzk() ? iZza & 65503 : iZza;
        StringBuilder sb = new StringBuilder("%");
        zzekVar.zzh(sb);
        sb.append((char) iZza);
    }

    public static zzgx zza(int i2, zzej zzejVar, zzek zzekVar) {
        if (i2 >= 10 || !zzekVar.zzj()) {
            return new zzgx(i2, zzejVar, zzekVar);
        }
        zzgx[] zzgxVarArr = (zzgx[]) zza.get(zzejVar);
        zzhf.zza(zzgxVarArr, "default parameter");
        return zzgxVarArr[i2];
    }

    @Override // com.google.android.gms.internal.time.zzgv
    public final void zzb(zzei zzeiVar, Object obj) {
        zzeiVar.zzd(obj, this.zzb, super.zzb);
    }
}
