package com.bugsnag.android;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DeliveryStrategy.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/bugsnag/android/DeliveryStrategy;", "", "(Ljava/lang/String;I)V", "STORE_ONLY", "STORE_AND_FLUSH", "STORE_AND_SEND", "SEND_IMMEDIATELY", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum DeliveryStrategy {
    STORE_ONLY,
    STORE_AND_FLUSH,
    STORE_AND_SEND,
    SEND_IMMEDIATELY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<DeliveryStrategy> getEntries() {
        return $ENTRIES;
    }
}
