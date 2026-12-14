package com.amazon.rabbit.android.payments.mposprovider.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'MPOS_STORE_WARM_UP' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: RabbitPaymentsWeblabs.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/payments/mposprovider/weblab/RabbitPaymentsWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "RABBIT_ANDROID_READ_PAYMENT_KEYS_FIPS_V2", "MPOS_STORE_WARM_UP", "RABBIT_ANDROID_ENABLE_CASHLOAD_EXPANSION", "RABBIT_ANDROID_PAYNOW_VISIBILITY", "RABBIT_ANDROID_ENABLE_COD_METRIC_GAPS", "getDefaultTreatment", "getType", "getTag", "getName", "MposProvider_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitPaymentsWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RabbitPaymentsWeblabs[] $VALUES;
    public static final RabbitPaymentsWeblabs MPOS_STORE_WARM_UP;
    public static final RabbitPaymentsWeblabs RABBIT_ANDROID_ENABLE_CASHLOAD_EXPANSION;
    public static final RabbitPaymentsWeblabs RABBIT_ANDROID_ENABLE_COD_METRIC_GAPS;
    public static final RabbitPaymentsWeblabs RABBIT_ANDROID_PAYNOW_VISIBILITY;
    public static final RabbitPaymentsWeblabs RABBIT_ANDROID_READ_PAYMENT_KEYS_FIPS_V2 = new RabbitPaymentsWeblabs("RABBIT_ANDROID_READ_PAYMENT_KEYS_FIPS_V2", 0, "RABBIT_ANDROID_READ_PAYMENT_KEYS_FIPS_V2_1449755", null, null, 6, null);
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ RabbitPaymentsWeblabs[] $values() {
        return new RabbitPaymentsWeblabs[]{RABBIT_ANDROID_READ_PAYMENT_KEYS_FIPS_V2, MPOS_STORE_WARM_UP, RABBIT_ANDROID_ENABLE_CASHLOAD_EXPANSION, RABBIT_ANDROID_PAYNOW_VISIBILITY, RABBIT_ANDROID_ENABLE_COD_METRIC_GAPS};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        MPOS_STORE_WARM_UP = new RabbitPaymentsWeblabs("MPOS_STORE_WARM_UP", 1, "RABBIT_ANDROID_MPOS_STORE_WARM_UP_1449831", objArr, null, 6, null);
        WeblabClientType weblabClientType = WeblabClientType.SESSION;
        RABBIT_ANDROID_ENABLE_CASHLOAD_EXPANSION = new RabbitPaymentsWeblabs("RABBIT_ANDROID_ENABLE_CASHLOAD_EXPANSION", 2, "RABBIT_ANDROID_ENABLE_CASHLOAD_EXPANSION_1455769", 0 == true ? 1 : 0, weblabClientType, 2, null);
        int i2 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        RABBIT_ANDROID_PAYNOW_VISIBILITY = new RabbitPaymentsWeblabs("RABBIT_ANDROID_PAYNOW_VISIBILITY", 3, "RABBIT_ANDROID_PAYNOW_VISIBILITY_1444084", null, weblabClientType, i2, defaultConstructorMarker);
        RABBIT_ANDROID_ENABLE_COD_METRIC_GAPS = new RabbitPaymentsWeblabs("RABBIT_ANDROID_ENABLE_COD_METRIC_GAPS", 4, "RABBIT_ANDROID_COD_METRIC_GAPS_1480459", null, weblabClientType, i2, defaultConstructorMarker);
        RabbitPaymentsWeblabs[] rabbitPaymentsWeblabsArr$values = $values();
        $VALUES = rabbitPaymentsWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(rabbitPaymentsWeblabsArr$values);
    }

    private RabbitPaymentsWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ RabbitPaymentsWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? "C" : str3, (i3 & 4) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<RabbitPaymentsWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static RabbitPaymentsWeblabs valueOf(String str) {
        return (RabbitPaymentsWeblabs) Enum.valueOf(RabbitPaymentsWeblabs.class, str);
    }

    public static RabbitPaymentsWeblabs[] values() {
        return (RabbitPaymentsWeblabs[]) $VALUES.clone();
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getDefaultTreatment() {
        return this.defaultTreatment;
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getId() {
        return this.id;
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getTag() {
        return name();
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public WeblabClientType getType() {
        return this.type;
    }
}
