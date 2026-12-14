package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzek {
    private static final long zza;
    private static final zzek zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;

    static {
        long jCharAt = 0;
        for (int i2 = 0; i2 < 7; i2++) {
            jCharAt |= (((long) i2) + 1) << ((int) (((long) (" #(+,-0".charAt(i2) - ' ')) * 3));
        }
        zza = jCharAt;
        zzb = new zzek(0, -1, -1);
    }

    public zzek(int i2, int i3, int i4) {
        this.zzc = i2;
        this.zzd = i3;
        this.zze = i4;
    }

    public static int zzd(String str, boolean z2) {
        int i2 = true != z2 ? 0 : 128;
        for (int i3 = 0; i3 < str.length(); i3++) {
            int iZzm = zzm(str.charAt(i3));
            if (iZzm < 0) {
                throw new IllegalArgumentException("invalid flags: ".concat(str));
            }
            i2 |= 1 << iZzm;
        }
        return i2;
    }

    public static zzek zzf() {
        return zzb;
    }

    public static zzek zzg(String str, int i2, int i3, boolean z2) throws zzhc {
        if (i2 == i3 && !z2) {
            return zzb;
        }
        int i4 = true != z2 ? 0 : 128;
        while (i2 != i3) {
            int i5 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt < ' ' || cCharAt > '0') {
                if (cCharAt > '9') {
                    throw zzhc.zza("invalid flag", str, i2);
                }
                int i6 = cCharAt - '0';
                while (i5 != i3) {
                    int i7 = i5 + 1;
                    char cCharAt2 = str.charAt(i5);
                    if (cCharAt2 == '.') {
                        return new zzek(i4, i6, zzn(str, i7, i3));
                    }
                    char c2 = (char) (cCharAt2 - '0');
                    if (c2 >= '\n') {
                        throw zzhc.zza("invalid width character", str, i5);
                    }
                    i6 = (i6 * 10) + c2;
                    if (i6 > 999999) {
                        throw zzhc.zzc("width too large", str, i2, i3);
                    }
                    i5 = i7;
                }
                return new zzek(i4, i6, -1);
            }
            int iZzm = zzm(cCharAt);
            if (iZzm < 0) {
                if (cCharAt == '.') {
                    return new zzek(i4, -1, zzn(str, i5, i3));
                }
                throw zzhc.zza("invalid flag", str, i2);
            }
            int i8 = 1 << iZzm;
            if ((i4 & i8) != 0) {
                throw zzhc.zza("repeated flag", str, i2);
            }
            i4 |= i8;
            i2 = i5;
        }
        return new zzek(i4, -1, -1);
    }

    private static int zzm(char c2) {
        return ((int) ((zza >>> ((c2 - ' ') * 3)) & 7)) - 1;
    }

    private static int zzn(String str, int i2, int i3) throws zzhc {
        if (i2 == i3) {
            throw zzhc.zza("missing precision", str, i2 - 1);
        }
        int i4 = 0;
        for (int i5 = i2; i5 < i3; i5++) {
            char cCharAt = (char) (str.charAt(i5) - '0');
            if (cCharAt >= '\n') {
                throw zzhc.zza("invalid precision character", str, i5);
            }
            i4 = (i4 * 10) + cCharAt;
            if (i4 > 999999) {
                throw zzhc.zzc("precision too large", str, i2, i3);
            }
        }
        if (i4 != 0) {
            return i4;
        }
        if (i3 == i2 + 1) {
            return 0;
        }
        throw zzhc.zzc("invalid precision", str, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzek) {
            zzek zzekVar = (zzek) obj;
            if (zzekVar.zzc == this.zzc && zzekVar.zzd == this.zzd && zzekVar.zze == this.zze) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.zzc * 31) + this.zzd) * 31) + this.zze;
    }

    public final zzek zze() {
        if (!zzj()) {
            int i2 = this.zzc;
            int i3 = i2 & 128;
            if (i3 == 0) {
                return zzb;
            }
            if (i3 != i2 || this.zzd != -1 || this.zze != -1) {
                return new zzek(i3, -1, -1);
            }
        }
        return this;
    }

    public final void zzh(StringBuilder sb) {
        if (zzj()) {
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = this.zzc & (-129);
            int i4 = 1 << i2;
            if (i4 > i3) {
                break;
            }
            if ((i3 & i4) != 0) {
                sb.append(" #(+,-0".charAt(i2));
            }
            i2++;
        }
        int i5 = this.zzd;
        if (i5 != -1) {
            sb.append(i5);
        }
        int i6 = this.zze;
        if (i6 != -1) {
            sb.append('.');
            sb.append(i6);
        }
    }

    public final boolean zzj() {
        return this == zzb;
    }

    public final boolean zzk() {
        return (this.zzc & 128) != 0;
    }

    public final boolean zzl(int i2, boolean z2) {
        int i3;
        if (zzj()) {
            return true;
        }
        int i4 = ~i2;
        int i5 = this.zzc;
        if ((i4 & i5) != 0) {
            return false;
        }
        if ((!z2 && this.zze != -1) || (i5 & 9) == 9 || (i3 = i5 & 96) == 96) {
            return false;
        }
        return i3 == 0 || this.zzd != -1;
    }
}
