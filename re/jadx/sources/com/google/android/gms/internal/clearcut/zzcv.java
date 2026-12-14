package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes8.dex */
public class zzcv {
    private static final zzbt zzez = zzbt.zzan();
    public volatile zzdo zzlo;
    public volatile zzbb zzlp;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcv)) {
            return false;
        }
        zzcv zzcvVar = (zzcv) obj;
        zzdo zzdoVar = this.zzlo;
        zzdo zzdoVar2 = zzcvVar.zzlo;
        if (zzdoVar == null && zzdoVar2 == null) {
            return zzr().equals(zzcvVar.zzr());
        }
        if (zzdoVar == null || zzdoVar2 == null) {
            return zzdoVar != null ? zzdoVar.equals(zzcvVar.zzh(zzdoVar.zzbe())) : zzh(zzdoVar2.zzbe()).equals(zzdoVar2);
        }
        return zzdoVar.equals(zzdoVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final zzdo zzh(zzdo zzdoVar) {
        if (this.zzlo == null) {
            synchronized (this) {
                if (this.zzlo == null) {
                    try {
                        this.zzlo = zzdoVar;
                        this.zzlp = zzbb.zzfi;
                    } catch (zzco unused) {
                        this.zzlo = zzdoVar;
                        this.zzlp = zzbb.zzfi;
                    }
                }
            }
        }
        return this.zzlo;
    }

    public final zzbb zzr() {
        zzbb zzbbVar;
        if (this.zzlp != null) {
            return this.zzlp;
        }
        synchronized (this) {
            try {
                if (this.zzlp == null) {
                    this.zzlp = this.zzlo == null ? zzbb.zzfi : this.zzlo.zzr();
                }
                zzbbVar = this.zzlp;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbbVar;
    }
}
