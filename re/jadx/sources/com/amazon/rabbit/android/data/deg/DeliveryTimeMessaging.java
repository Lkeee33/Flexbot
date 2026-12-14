package com.amazon.rabbit.android.data.deg;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: StopEnhancedVisibilityData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/DeliveryTimeMessaging;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "DELIVERY_EXPECTED_SOON", "CUSTOMER_EXPECTS_DELIVERY_BY", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum DeliveryTimeMessaging {
    UNKNOWN,
    DELIVERY_EXPECTED_SOON,
    CUSTOMER_EXPECTS_DELIVERY_BY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<DeliveryTimeMessaging> getEntries() {
        return $ENTRIES;
    }
}
