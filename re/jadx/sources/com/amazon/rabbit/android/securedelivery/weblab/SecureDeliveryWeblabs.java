package com.amazon.rabbit.android.securedelivery.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SECURE_PICKUP_PICKED_UP_FROM_CUSTOMER' uses external variables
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
/* JADX INFO: compiled from: SecureDeliveryWeblabs.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/weblab/SecureDeliveryWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "REVAMPED_GARAGE_DELIVERY_FLOW", "SECURE_PICKUP_PICKED_UP_FROM_CUSTOMER", "DISABLE_SECURE_STOP_DEFAULT_DELIVERY_METHOD_FIX", "getDefaultTreatment", "getType", "getTag", "getName", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureDeliveryWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SecureDeliveryWeblabs[] $VALUES;
    public static final SecureDeliveryWeblabs DISABLE_SECURE_STOP_DEFAULT_DELIVERY_METHOD_FIX;
    public static final SecureDeliveryWeblabs REVAMPED_GARAGE_DELIVERY_FLOW = new SecureDeliveryWeblabs("REVAMPED_GARAGE_DELIVERY_FLOW", 0, "RABBIT_ANDROID_SECURE_DELIVERY_REVAMPED_GARAGE_DELIVERY_FLOW_1452699", null, null, 6, null);
    public static final SecureDeliveryWeblabs SECURE_PICKUP_PICKED_UP_FROM_CUSTOMER;
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ SecureDeliveryWeblabs[] $values() {
        return new SecureDeliveryWeblabs[]{REVAMPED_GARAGE_DELIVERY_FLOW, SECURE_PICKUP_PICKED_UP_FROM_CUSTOMER, DISABLE_SECURE_STOP_DEFAULT_DELIVERY_METHOD_FIX};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        SECURE_PICKUP_PICKED_UP_FROM_CUSTOMER = new SecureDeliveryWeblabs("SECURE_PICKUP_PICKED_UP_FROM_CUSTOMER", 1, "RABBIT_ANDROID_SECURE_PICKUP_PICKED_UP_FROM_CUSTOMER_1454214", objArr, null, 6, null);
        DISABLE_SECURE_STOP_DEFAULT_DELIVERY_METHOD_FIX = new SecureDeliveryWeblabs("DISABLE_SECURE_STOP_DEFAULT_DELIVERY_METHOD_FIX", 2, "RABBIT_ANDROID_DISABLE_SECURE_STOP_DEFAULT_DELIVERY_METHOD_FIX_1494171", 0 == true ? 1 : 0, null, 6, null);
        SecureDeliveryWeblabs[] secureDeliveryWeblabsArr$values = $values();
        $VALUES = secureDeliveryWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(secureDeliveryWeblabsArr$values);
    }

    private SecureDeliveryWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ SecureDeliveryWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? "C" : str3, (i3 & 4) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<SecureDeliveryWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static SecureDeliveryWeblabs valueOf(String str) {
        return (SecureDeliveryWeblabs) Enum.valueOf(SecureDeliveryWeblabs.class, str);
    }

    public static SecureDeliveryWeblabs[] values() {
        return (SecureDeliveryWeblabs[]) $VALUES.clone();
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
