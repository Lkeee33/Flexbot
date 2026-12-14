package com.google.android.gms.internal.time;

import androidx.compose.foundation.MarqueeAnimationMode$$ExternalSyntheticOutline0;
import io.ktor.util.date.GMTDateParser;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzej {
    public static final zzej zza;
    public static final zzej zzb;
    public static final zzej zzc;
    public static final zzej zzd;
    public static final zzej zze;
    public static final zzej zzf;
    public static final zzej zzg;
    public static final zzej zzh;
    public static final zzej zzi;
    public static final zzej zzj;
    private static final zzej[] zzk;
    private static final /* synthetic */ zzej[] zzl;
    private final char zzm;
    private final zzel zzn;
    private final int zzo;
    private final String zzp;

    static {
        zzej zzejVar = new zzej("STRING", 0, GMTDateParser.SECONDS, zzel.GENERAL, "-#", true);
        zza = zzejVar;
        zzej zzejVar2 = new zzej("BOOLEAN", 1, 'b', zzel.BOOLEAN, "-", true);
        zzb = zzejVar2;
        zzej zzejVar3 = new zzej("CHAR", 2, 'c', zzel.CHARACTER, "-", true);
        zzc = zzejVar3;
        zzel zzelVar = zzel.INTEGRAL;
        zzej zzejVar4 = new zzej("DECIMAL", 3, GMTDateParser.DAY_OF_MONTH, zzelVar, "-0+ ,(", false);
        zzd = zzejVar4;
        zzej zzejVar5 = new zzej("OCTAL", 4, 'o', zzelVar, "-#0(", false);
        zze = zzejVar5;
        zzej zzejVar6 = new zzej("HEX", 5, 'x', zzelVar, "-#0(", true);
        zzf = zzejVar6;
        zzel zzelVar2 = zzel.FLOAT;
        zzej zzejVar7 = new zzej("FLOAT", 6, 'f', zzelVar2, "-#0+ ,(", false);
        zzg = zzejVar7;
        zzej zzejVar8 = new zzej("EXPONENT", 7, 'e', zzelVar2, "-#0+ (", true);
        zzh = zzejVar8;
        zzej zzejVar9 = new zzej("GENERAL", 8, 'g', zzelVar2, "-0+ ,(", true);
        zzi = zzejVar9;
        zzej zzejVar10 = new zzej("EXPONENT_HEX", 9, 'a', zzelVar2, "-#0+ ", true);
        zzj = zzejVar10;
        zzl = new zzej[]{zzejVar, zzejVar2, zzejVar3, zzejVar4, zzejVar5, zzejVar6, zzejVar7, zzejVar8, zzejVar9, zzejVar10};
        zzk = new zzej[26];
        for (zzej zzejVar11 : values()) {
            zzk[zzf(zzejVar11.zzm)] = zzejVar11;
        }
    }

    private zzej(String str, int i2, char c2, zzel zzelVar, String str2, boolean z2) {
        super(str, i2);
        this.zzm = c2;
        this.zzn = zzelVar;
        this.zzo = zzek.zzd(str2, z2);
        this.zzp = MarqueeAnimationMode$$ExternalSyntheticOutline0.m("%", c2);
    }

    public static zzej[] values() {
        return (zzej[]) zzl.clone();
    }

    public static zzej zzc(char c2) {
        zzej zzejVar = zzk[zzf(c2)];
        if ((c2 & ' ') != 0) {
            return zzejVar;
        }
        if (zzejVar == null || (zzejVar.zzo & 128) == 0) {
            return null;
        }
        return zzejVar;
    }

    private static int zzf(char c2) {
        return (c2 | ' ') - 97;
    }

    public final char zza() {
        return this.zzm;
    }

    public final int zzb() {
        return this.zzo;
    }

    public final zzel zzd() {
        return this.zzn;
    }

    public final String zze() {
        return this.zzp;
    }
}
