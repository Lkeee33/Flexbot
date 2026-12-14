package com.google.android.gms.internal.vision;

import com.amazon.flex.scheduling.offers.offerdetails.OfferGroupMetricKeys;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzabw' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes10.dex */
public class zzjd {
    public static final zzjd zzabu;
    public static final zzjd zzabv;
    public static final zzjd zzabw;
    public static final zzjd zzabx;
    public static final zzjd zzaby;
    public static final zzjd zzabz;
    public static final zzjd zzaca;
    public static final zzjd zzacb;
    public static final zzjd zzacc;
    public static final zzjd zzacd;
    public static final zzjd zzace;
    public static final zzjd zzacf;
    public static final zzjd zzacg;
    public static final zzjd zzach;
    public static final zzjd zzaci;
    public static final zzjd zzacj;
    public static final zzjd zzack;
    public static final zzjd zzacl;
    private static final /* synthetic */ zzjd[] zzaco;
    private final zzji zzacm;
    private final int zzacn;

    static {
        zzjd zzjdVar = new zzjd("DOUBLE", 0, zzji.DOUBLE, 1);
        zzabu = zzjdVar;
        zzjd zzjdVar2 = new zzjd("FLOAT", 1, zzji.FLOAT, 5);
        zzabv = zzjdVar2;
        zzji zzjiVar = zzji.LONG;
        final int i2 = 2;
        zzjd zzjdVar3 = new zzjd("INT64", 2, zzjiVar, 0);
        zzabw = zzjdVar3;
        final int i3 = 3;
        zzjd zzjdVar4 = new zzjd("UINT64", 3, zzjiVar, 0);
        zzabx = zzjdVar4;
        zzji zzjiVar2 = zzji.INT;
        zzjd zzjdVar5 = new zzjd("INT32", 4, zzjiVar2, 0);
        zzaby = zzjdVar5;
        zzjd zzjdVar6 = new zzjd("FIXED64", 5, zzjiVar, 1);
        zzabz = zzjdVar6;
        zzjd zzjdVar7 = new zzjd("FIXED32", 6, zzjiVar2, 5);
        zzaca = zzjdVar7;
        zzjd zzjdVar8 = new zzjd("BOOL", 7, zzji.BOOLEAN, 0);
        zzacb = zzjdVar8;
        final zzji zzjiVar3 = zzji.STRING;
        final String str = "STRING";
        final int i4 = 8;
        zzjd zzjdVar9 = new zzjd(str, i4, zzjiVar3, i2) { // from class: com.google.android.gms.internal.vision.zzje
            {
                int i5 = 2;
                zzjc zzjcVar = null;
                int i6 = 8;
            }
        };
        zzacc = zzjdVar9;
        final zzji zzjiVar4 = zzji.MESSAGE;
        final String str2 = OfferGroupMetricKeys.SCHEDULE_OFFER_TYPE_GROUP;
        final int i5 = 9;
        zzjd zzjdVar10 = new zzjd(str2, i5, zzjiVar4, i3) { // from class: com.google.android.gms.internal.vision.zzjf
            {
                int i6 = 3;
                zzjc zzjcVar = null;
                int i7 = 9;
            }
        };
        zzacd = zzjdVar10;
        final String str3 = "MESSAGE";
        final int i6 = 10;
        final int i7 = 2;
        zzjd zzjdVar11 = new zzjd(str3, i6, zzjiVar4, i7) { // from class: com.google.android.gms.internal.vision.zzjg
            {
                int i8 = 2;
                zzjc zzjcVar = null;
                int i9 = 10;
            }
        };
        zzace = zzjdVar11;
        final zzji zzjiVar5 = zzji.BYTE_STRING;
        final String str4 = "BYTES";
        final int i8 = 11;
        zzjd zzjdVar12 = new zzjd(str4, i8, zzjiVar5, i7) { // from class: com.google.android.gms.internal.vision.zzjh
            {
                int i9 = 2;
                zzjc zzjcVar = null;
                int i10 = 11;
            }
        };
        zzacf = zzjdVar12;
        zzjd zzjdVar13 = new zzjd("UINT32", 12, zzjiVar2, 0);
        zzacg = zzjdVar13;
        zzjd zzjdVar14 = new zzjd("ENUM", 13, zzji.ENUM, 0);
        zzach = zzjdVar14;
        zzjd zzjdVar15 = new zzjd("SFIXED32", 14, zzjiVar2, 5);
        zzaci = zzjdVar15;
        zzjd zzjdVar16 = new zzjd("SFIXED64", 15, zzjiVar, 1);
        zzacj = zzjdVar16;
        zzjd zzjdVar17 = new zzjd("SINT32", 16, zzjiVar2, 0);
        zzack = zzjdVar17;
        zzjd zzjdVar18 = new zzjd("SINT64", 17, zzjiVar, 0);
        zzacl = zzjdVar18;
        zzaco = new zzjd[]{zzjdVar, zzjdVar2, zzjdVar3, zzjdVar4, zzjdVar5, zzjdVar6, zzjdVar7, zzjdVar8, zzjdVar9, zzjdVar10, zzjdVar11, zzjdVar12, zzjdVar13, zzjdVar14, zzjdVar15, zzjdVar16, zzjdVar17, zzjdVar18};
    }

    private zzjd(String str, int i2, zzji zzjiVar, int i3) {
        super(str, i2);
        this.zzacm = zzjiVar;
        this.zzacn = i3;
    }

    public /* synthetic */ zzjd(String str, int i2, zzji zzjiVar, int i3, zzjc zzjcVar) {
        this(str, i2, zzjiVar, i3);
    }

    public static zzjd[] values() {
        return (zzjd[]) zzaco.clone();
    }

    public final zzji zzho() {
        return this.zzacm;
    }

    public final int zzhp() {
        return this.zzacn;
    }
}
