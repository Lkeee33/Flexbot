package com.google.android.gms.internal.time;

import androidx.compose.foundation.MarqueeAnimationMode$$ExternalSyntheticOutline0;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.Formattable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzei extends zzha {
    public final Object[] zza;
    public final StringBuilder zzb;
    public int zzc;

    public zzei(zzfr zzfrVar, Object[] objArr, StringBuilder sb) {
        super(zzfrVar);
        this.zzc = 0;
        this.zza = objArr;
        this.zzb = sb;
    }

    public static StringBuilder zzb(zzen zzenVar, StringBuilder sb) {
        zzdf zzdfVar = (zzdf) zzenVar;
        zzfr zzfrVar = zzdfVar.zzg;
        if (zzfrVar == null) {
            zzhf.zzd(zzfrVar == null, "cannot get literal argument if a template context exists");
            Object[] objArr = zzdfVar.zzh;
            if (objArr == null) {
                throw new IllegalStateException("cannot get literal argument before calling log()");
            }
            sb.append(zzer.zza(objArr[0]));
            return sb;
        }
        zzhf.zzd(zzfrVar != null, "cannot get arguments unless a template context exists");
        Object[] objArr2 = zzdfVar.zzh;
        if (objArr2 == null) {
            throw new IllegalStateException("cannot get arguments before calling log()");
        }
        zzei zzeiVar = new zzei(zzfrVar, objArr2, sb);
        zzfr zzfrVar2 = ((zzha) zzeiVar).zza;
        zzhb zzhbVar = zzfrVar2.zza;
        String str = zzfrVar2.zzb;
        zzhbVar.zzc(zzeiVar);
        int i2 = ((zzha) zzeiVar).zzb;
        if (((i2 + 1) & i2) != 0 || (((zzha) zzeiVar).zzc > 31 && i2 != -1)) {
            throw zzhc.zzb(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i2))), str);
        }
        zzhb zzhbVar2 = zzfrVar2.zza;
        int i3 = zzeiVar.zzc;
        int length = str.length();
        StringBuilder sb2 = zzeiVar.zzb;
        zzhbVar2.zzd(str, i3, length, sb2);
        zzhf.zzd(zzdfVar.zzg != null, "cannot get arguments unless a template context exists");
        Object[] objArr3 = zzdfVar.zzh;
        if (objArr3 == null) {
            throw new IllegalStateException("cannot get arguments before calling log()");
        }
        if (objArr3.length > ((zzha) zzeiVar).zzc + 1) {
            sb2.append(" [ERROR: UNUSED LOG ARGUMENTS]");
        }
        return sb2;
    }

    private static void zzm(StringBuilder sb, Object obj, String str) {
        sb.append("[INVALID: format=");
        sb.append(str);
        sb.append(", type=");
        sb.append(obj.getClass().getCanonicalName());
        sb.append(", value=");
        sb.append(zzer.zza(obj));
        sb.append("]");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0025  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b3  */
    public final void zzd(Object obj, zzej zzejVar, zzek zzekVar) {
        boolean zIsValidCodePoint;
        int iOrdinal = zzejVar.zzd().ordinal();
        StringBuilder sb = this.zzb;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                zIsValidCodePoint = false;
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            throw null;
                        }
                        if ((obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal)) {
                            zIsValidCodePoint = true;
                        }
                    } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof BigInteger)) {
                        zIsValidCodePoint = true;
                    }
                } else if (obj instanceof Character) {
                    zIsValidCodePoint = true;
                } else if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                    zIsValidCodePoint = Character.isValidCodePoint(((Number) obj).intValue());
                }
            } else {
                zIsValidCodePoint = obj instanceof Boolean;
            }
            if (!zIsValidCodePoint) {
                zzm(sb, obj, zzejVar.zze());
                return;
            }
        }
        int iOrdinal2 = zzejVar.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                if (zzekVar.zzj()) {
                    sb.append(obj);
                    return;
                }
            } else if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3) {
                    if (iOrdinal2 == 5 && zzekVar.zze().equals(zzekVar)) {
                        zzer.zzb(sb, (Number) obj, zzekVar);
                        return;
                    }
                } else if (zzekVar.zzj()) {
                    sb.append(obj);
                    return;
                }
            } else if (zzekVar.zzj()) {
                if (obj instanceof Character) {
                    sb.append(obj);
                    return;
                }
                int iIntValue = ((Number) obj).intValue();
                if ((iIntValue >>> 16) == 0) {
                    sb.append((char) iIntValue);
                    return;
                } else {
                    sb.append(Character.toChars(iIntValue));
                    return;
                }
            }
        } else if (obj instanceof Formattable) {
            zzer.zzc((Formattable) obj, sb, zzekVar);
            return;
        } else if (zzekVar.zzj()) {
            sb.append(zzer.zza(obj));
            return;
        }
        String strZze = zzejVar.zze();
        if (!zzekVar.zzj()) {
            int iZza = zzejVar.zza();
            if (zzekVar.zzk()) {
                iZza &= 65503;
            }
            StringBuilder sb2 = new StringBuilder("%");
            zzekVar.zzh(sb2);
            sb2.append((char) iZza);
            strZze = sb2.toString();
        }
        sb.append(String.format(zzer.zza, strZze, obj));
    }

    public final void zze(Object obj, zzgt zzgtVar, zzek zzekVar) {
        boolean z2 = obj instanceof Date;
        StringBuilder sb = this.zzb;
        if (!z2 && !(obj instanceof Calendar) && !(obj instanceof Long)) {
            zzm(sb, obj, MarqueeAnimationMode$$ExternalSyntheticOutline0.m("%t", zzgtVar.zza()));
            return;
        }
        StringBuilder sb2 = new StringBuilder("%");
        zzekVar.zzh(sb2);
        sb2.append(true != zzekVar.zzk() ? 't' : 'T');
        sb2.append(zzgtVar.zza());
        sb.append(String.format(zzer.zza, sb2.toString(), obj));
    }
}
