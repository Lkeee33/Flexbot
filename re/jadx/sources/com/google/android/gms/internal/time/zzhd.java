package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzhd extends zzhb {
    private static final String zza;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
            if (!property.matches("\\n|\\r(?:\\n)?")) {
                property = "\n";
            }
        } catch (SecurityException unused) {
        }
        zza = property;
    }

    public static int zze(String str, int i2) throws zzhc {
        while (i2 < str.length()) {
            int i3 = i2 + 1;
            if (str.charAt(i2) != '%') {
                i2 = i3;
            } else {
                if (i3 >= str.length()) {
                    throw zzhc.zzd("trailing unquoted '%' character", str, i2);
                }
                char cCharAt = str.charAt(i3);
                if (cCharAt != '%' && cCharAt != 'n') {
                    return i2;
                }
                i2 += 2;
            }
        }
        return -1;
    }

    public abstract int zza(zzei zzeiVar, int i2, String str, int i3, int i4, int i5) throws zzhc;

    @Override // com.google.android.gms.internal.time.zzhb
    public final void zzc(zzei zzeiVar) throws zzhc {
        int i2;
        char cCharAt;
        int i3;
        int i4;
        int i5;
        int i6;
        String str = ((zzha) zzeiVar).zza.zzb;
        int iZze = zze(str, 0);
        int i7 = -1;
        int i8 = 0;
        while (iZze >= 0) {
            int i9 = iZze + 1;
            int i10 = 0;
            int i11 = i9;
            while (true) {
                if (i11 >= str.length()) {
                    throw zzhc.zzd("unterminated parameter", str, iZze);
                }
                i2 = i11 + 1;
                cCharAt = str.charAt(i11);
                char c2 = (char) (cCharAt - '0');
                if (c2 < '\n') {
                    i10 = (i10 * 10) + c2;
                    if (i10 >= 1000000) {
                        throw zzhc.zzc("index too large", str, iZze, i2);
                    }
                    i11 = i2;
                }
            }
            if (cCharAt == '$') {
                if (i11 - i9 == 0) {
                    throw zzhc.zzc("missing index", str, iZze, i2);
                }
                if (str.charAt(i9) == '0') {
                    throw zzhc.zzc("index has leading zero", str, iZze, i2);
                }
                int i12 = i10 - 1;
                if (i2 == str.length()) {
                    throw zzhc.zzd("unterminated parameter", str, iZze);
                }
                str.charAt(i2);
                i6 = i8;
                i5 = i11 + 2;
                i3 = i2;
                i4 = i12;
            } else if (cCharAt != '<') {
                int i13 = i8 + 1;
                i3 = i9;
                i4 = i8;
                i5 = i2;
                i6 = i13;
            } else {
                if (i7 == -1) {
                    throw zzhc.zzc("invalid relative parameter", str, iZze, i2);
                }
                if (i2 == str.length()) {
                    throw zzhc.zzd("unterminated parameter", str, iZze);
                }
                str.charAt(i2);
                i6 = i8;
                i5 = i11 + 2;
                i3 = i2;
                i4 = i7;
            }
            int i14 = i5 - 1;
            while (true) {
                if (i14 >= str.length()) {
                    throw zzhc.zzd("unterminated parameter", str, iZze);
                }
                if (((char) ((str.charAt(i14) & (-33)) - 65)) < 26) {
                    break;
                } else {
                    i14++;
                }
            }
            zzhd zzhdVar = this;
            iZze = zze(str, zzhdVar.zza(zzeiVar, i4, str, iZze, i3, i14));
            this = zzhdVar;
            i7 = i4;
            i8 = i6;
        }
    }

    @Override // com.google.android.gms.internal.time.zzhb
    public final void zzd(String str, int i2, int i3, StringBuilder sb) {
        int i4 = i2;
        while (i2 < i3) {
            int i5 = i2 + 1;
            if (str.charAt(i2) == '%') {
                if (i5 == i3) {
                    break;
                }
                char cCharAt = str.charAt(i5);
                if (cCharAt == '%') {
                    sb.append((CharSequence) str, i4, i5);
                } else if (cCharAt == 'n') {
                    sb.append((CharSequence) str, i4, i2);
                    sb.append(zza);
                }
                i4 = i2 + 2;
                i2 = i4;
            }
            i2 = i5;
        }
        if (i4 < i3) {
            sb.append((CharSequence) str, i4, i3);
        }
    }
}
