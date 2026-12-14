package com.google.android.gms.internal.time;

import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzdf implements zzdn, zzen {
    private static final String zza = new String();
    public final Level zzb;
    public final long zzc;
    public zzde zzd = null;
    public zzdh zze = null;
    public zzdw zzf = null;
    public zzfr zzg = null;
    public Object[] zzh = null;

    public zzdf(Level level, long j2) {
        zzhf.zza(level, "level");
        this.zzb = level;
        this.zzc = j2;
    }

    public abstract zze zza();

    public final void zzb(String str, Object... objArr) {
        this.zzh = objArr;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj instanceof zzda) {
                objArr[i2] = ((zzda) obj).zza();
            }
        }
        if (str != zza) {
            this.zzg = new zzfr(zzc(), str);
        }
        zzgs zzgsVarZzk = zzfp.zzk();
        if (!zzgsVarZzk.zzc.isEmpty()) {
            zzet zzetVarZzg = zzg();
            zzdq zzdqVar = zzdd.zzh;
            zzgs zzgsVar = (zzgs) zzetVarZzg.zzc(zzdqVar);
            if (zzgsVar != null) {
                zzgq zzgqVar = zzgsVar.zzc;
                zzgq zzgqVar2 = zzgsVarZzk.zzc;
                if (!zzgqVar.isEmpty()) {
                    zzgsVarZzk = zzgqVar2.isEmpty() ? zzgsVar : new zzgs(new zzgq(zzgqVar2, zzgqVar));
                }
            }
            zzk(zzdqVar, zzgsVarZzk);
        }
        zza().zzd(this);
    }

    public abstract zzhd zzc();

    public boolean zzd(zzdi zzdiVar) {
        int iZzh;
        int i2;
        zzde zzdeVar = this.zzd;
        if (zzdeVar != null) {
            if (zzdiVar != null) {
                zzdw zzdwVarZzc = zzdw.zzc(zzdw.zzc(zzcx.zza(zzdeVar, zzdiVar, this.zzc), zzcu.zza(this.zzd, zzdiVar)), zzdz.zza(this.zzd, zzdiVar));
                this.zzf = zzdwVarZzc;
                if (zzdwVarZzc == zzdw.zzc) {
                    return false;
                }
            }
            zzde zzdeVar2 = this.zzd;
            zzdq zzdqVar = zzdd.zzi;
            zzeb zzebVar = (zzeb) zzdeVar2.zzc(zzdqVar);
            if (zzebVar != null) {
                zzde zzdeVar3 = this.zzd;
                if (zzdeVar3 != null && (iZzh = zzdeVar3.zzh(zzdqVar)) >= 0) {
                    int i3 = iZzh + iZzh;
                    int i4 = i3 + 2;
                    while (true) {
                        i2 = zzdeVar3.zzb;
                        if (i4 >= i2 + i2) {
                            break;
                        }
                        Object obj = zzdeVar3.zza[i4];
                        if (!obj.equals(zzdqVar)) {
                            Object[] objArr = zzdeVar3.zza;
                            objArr[i3] = obj;
                            objArr[i3 + 1] = objArr[i4 + 1];
                            i3 += 2;
                        }
                        i4 += 2;
                    }
                    zzdeVar3.zzb = i2 - ((i4 - i3) >> 1);
                    while (i3 < i4) {
                        zzdeVar3.zza[i3] = null;
                        i3++;
                    }
                }
                zzet zzetVarZzg = zzg();
                zzdq zzdqVar2 = zzdd.zza;
                Throwable th = (Throwable) zzetVarZzg.zzc(zzdqVar2);
                StackTraceElement[] stackTraceElementArrZzb = zzhe.zzb(zzdf.class, zzebVar.zza(), 1);
                zzdl zzdlVar = new zzdl(zzebVar.toString(), th);
                zzdlVar.setStackTrace(stackTraceElementArrZzb);
                zzk(zzdqVar2, zzdlVar);
            }
        }
        return true;
    }

    public final zzet zzg() {
        zzde zzdeVar = this.zzd;
        return zzdeVar != null ? zzdeVar : zzet.zzg();
    }

    public final void zzk(zzdq zzdqVar, Object obj) {
        if (this.zzd == null) {
            this.zzd = new zzde();
        }
        this.zzd.zze(zzdqVar, obj);
    }

    @Override // com.google.android.gms.internal.time.zzdn
    public final void zzl(String str) {
        if (zzr()) {
            zzb(zza, str);
        }
    }

    @Override // com.google.android.gms.internal.time.zzdn
    public final void zzm(Object obj, String str) {
        if (zzr()) {
            zzb(str, obj);
        }
    }

    @Override // com.google.android.gms.internal.time.zzdn
    public final void zzn(Object obj, Object obj2, String str) {
        if (zzr()) {
            zzb(str, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.time.zzdn
    public final void zzo(Object obj, Integer num, Object obj2) {
        if (zzr()) {
            zzb("[ListenersManager(%s)] Notifying %s registered listeners of new value=%s", obj, num, obj2);
        }
    }

    public final boolean zzr() {
        zzde zzdeVar;
        if (this.zze == null) {
            this.zze = zzfp.zzg().zza();
        }
        zzdi zzdiVarZzb = this.zze;
        if (zzdiVarZzb != zzdh.zza) {
            zzde zzdeVar2 = this.zzd;
            if (zzdeVar2 != null && zzdeVar2.zzb > 0) {
                zzhf.zza(zzdiVarZzb, "logSiteKey");
                int i2 = zzdeVar2.zzb;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (zzdd.zzf.equals(zzdeVar2.zzb(i3))) {
                        Object objZzd = zzdeVar2.zzd(i3);
                        zzdiVarZzb = objZzd instanceof zzdo ? ((zzdo) objZzd).zzb() : zzea.zza(zzdiVarZzb, objZzd);
                    }
                }
            }
        } else {
            zzdiVarZzb = null;
        }
        boolean zZzd = zzd(zzdiVarZzb);
        zzdw zzdwVar = this.zzf;
        if (zzdwVar == null) {
            return zZzd;
        }
        int iZza = zzdu.zza(zzdwVar, zzdiVarZzb, this.zzd);
        if (zZzd && iZza > 0 && (zzdeVar = this.zzd) != null) {
            zzdeVar.zze(zzdd.zze, Integer.valueOf(iZza));
        }
        return zZzd & (iZza >= 0);
    }
}
