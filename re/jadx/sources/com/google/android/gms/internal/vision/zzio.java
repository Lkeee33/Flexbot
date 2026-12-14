package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzio<T, B> {
    public abstract void zza(int i2, long j2, Object obj);

    public abstract void zza(int i2, Object obj, Object obj2);

    public abstract void zza(B b2, int i2, zzeo zzeoVar);

    public abstract void zza(T t2, zzjj zzjjVar) throws IOException;

    public final boolean zza(B b2, zzhv zzhvVar) throws IOException {
        int tag = zzhvVar.getTag();
        int i2 = tag >>> 3;
        int i3 = tag & 7;
        if (i3 == 0) {
            zza(i2, zzhvVar.zzcq(), b2);
            return true;
        }
        if (i3 == 1) {
            zzb(i2, zzhvVar.zzcs(), b2);
            return true;
        }
        if (i3 == 2) {
            zza(b2, i2, zzhvVar.zzcw());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw zzgf.zzfm();
            }
            zzc(i2, zzhvVar.zzct(), b2);
            return true;
        }
        zzip zzipVarZzhd = zzhd();
        int i4 = 4 | (i2 << 3);
        while (zzhvVar.zzcn() != Integer.MAX_VALUE && zza(zzipVarZzhd, zzhvVar)) {
        }
        if (i4 != zzhvVar.getTag()) {
            throw zzgf.zzfl();
        }
        zza(i2, b2, zzm(zzipVarZzhd));
        return true;
    }

    public abstract void zzb(int i2, long j2, Object obj);

    public abstract void zzc(int i2, int i3, Object obj);

    public abstract void zzc(T t2, zzjj zzjjVar) throws IOException;

    public abstract void zze(Object obj);

    public abstract void zze(Object obj, T t2);

    public abstract void zzf(Object obj, B b2);

    public abstract zzip zzg(Object obj, Object obj2);

    public abstract zzip zzhd();

    public abstract zzip zzm(Object obj);

    public abstract int zzp(T t2);

    public abstract zzip zzt(Object obj);

    public abstract zzip zzu(Object obj);

    public abstract int zzv(T t2);
}
