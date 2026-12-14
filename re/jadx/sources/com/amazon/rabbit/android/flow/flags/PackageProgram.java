package com.amazon.rabbit.android.flow.flags;

import com.amazon.rabbit.android.data.packagescan.mfnpickupscan.MfnPickupMetricsAttributes;
import com.amazon.rabbit.android.data.returns.TransportRequestExtensionsKt;
import com.amazon.rabbit.android.itinerary.models.translator.TRModelTranslator;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.onroad.core.transporter.OpsType;
import org.apache.commons.lang3.StringUtils;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'AMZL' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class PackageProgram {
    private static final /* synthetic */ PackageProgram[] $VALUES;
    public static final PackageProgram AMAZON_NOW;
    public static final PackageProgram AMXL;
    public static final PackageProgram AMZL;
    public static final PackageProgram AMZL_SPEC;
    public static final PackageProgram FRESH;
    public static final PackageProgram MFN;
    public static final PackageProgram MIDDLE_MILE;
    public static final PackageProgram PRIME_NOW;
    public static final PackageProgram RABBIT_QA;
    public static final PackageProgram RABBIT_TRAINING;
    public static final PackageProgram RESTAURANTS;
    public static final String TAG;
    public static final PackageProgram UNKNOWN;
    public final String accountId;
    public final OpsType opsType;

    private static /* synthetic */ PackageProgram[] $values() {
        return new PackageProgram[]{AMZL, AMZL_SPEC, AMXL, PRIME_NOW, FRESH, AMAZON_NOW, RABBIT_QA, RABBIT_TRAINING, RESTAURANTS, MIDDLE_MILE, MFN, UNKNOWN};
    }

    static {
        OpsType opsType = OpsType.AMZL;
        AMZL = new PackageProgram("AMZL", 0, "COMP", opsType);
        AMZL_SPEC = new PackageProgram("AMZL_SPEC", 1, "SPEC_AMZL", opsType);
        AMXL = new PackageProgram("AMXL", 2, TransportRequestExtensionsKt.AMXL_ACCOUNT_ID, OpsType.AMXL);
        OpsType opsType2 = OpsType.PRIME_NOW;
        PRIME_NOW = new PackageProgram("PRIME_NOW", 3, TRModelTranslator.ATREX, opsType2);
        FRESH = new PackageProgram(TRModelTranslator.FRESH, 4, TRModelTranslator.FRESH, opsType2);
        AMAZON_NOW = new PackageProgram(TRModelTranslator.AMAZON_NOW, 5, TRModelTranslator.AMAZON_NOW, opsType2);
        OpsType opsType3 = OpsType.UNKNOWN;
        RABBIT_QA = new PackageProgram("RABBIT_QA", 6, "RABBIT_QA", opsType3);
        RABBIT_TRAINING = new PackageProgram("RABBIT_TRAINING", 7, "RABBIT_TRAINING", opsType);
        RESTAURANTS = new PackageProgram("RESTAURANTS", 8, "AMAZONLOCAL_RESTAURANTS", OpsType.AMAZONLOCAL_RESTAURANTS);
        MIDDLE_MILE = new PackageProgram("MIDDLE_MILE", 9, "MIDDLE_MILE", OpsType.MIDDLE_MILE);
        MFN = new PackageProgram(MfnPickupMetricsAttributes.BUSINESS_TYPE, 10, "FLEXPRESS", OpsType.MFN);
        UNKNOWN = new PackageProgram("UNKNOWN", 11, "unknown", opsType3);
        $VALUES = $values();
        TAG = "PackageProgram";
    }

    private PackageProgram(String str, int i2, String str2, OpsType opsType) {
        super(str, i2);
        this.accountId = str2;
        this.opsType = opsType;
    }

    public static PackageProgram fromAccountId(String str) {
        if (StringUtils.isEmpty(str)) {
            return UNKNOWN;
        }
        for (PackageProgram packageProgram : values()) {
            if (str.equalsIgnoreCase(packageProgram.accountId)) {
                return packageProgram;
            }
        }
        RLog.w(TAG, "Could not find PackageProgram for %s", str);
        return UNKNOWN;
    }

    public static PackageProgram valueOf(String str) {
        return (PackageProgram) Enum.valueOf(PackageProgram.class, str);
    }

    public static PackageProgram[] values() {
        return (PackageProgram[]) $VALUES.clone();
    }
}
