package com.amazon.rabbit.android.data.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AlertNotificationManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/AlertNotificationType;", "", "<init>", "(Ljava/lang/String;I)V", "SWA_ROUTE_INJECTION", "OFFLINE_MODE_GUARDRAIL", "IRONHIDE_UNPAIR", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AlertNotificationType {
    SWA_ROUTE_INJECTION,
    OFFLINE_MODE_GUARDRAIL,
    IRONHIDE_UNPAIR;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AlertNotificationType> getEntries() {
        return $ENTRIES;
    }
}
