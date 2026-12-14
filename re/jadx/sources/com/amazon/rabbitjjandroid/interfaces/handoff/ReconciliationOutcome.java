package com.amazon.rabbitjjandroid.interfaces.handoff;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: HandoffReconciliationProtocol.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/handoff/ReconciliationOutcome;", "", "<init>", "(Ljava/lang/String;I)V", "ACCEPT_CONNECTED_DEVICE", "ACCEPT_RABBIT", "NO_CHANGE", "FAILED", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ReconciliationOutcome {
    ACCEPT_CONNECTED_DEVICE,
    ACCEPT_RABBIT,
    NO_CHANGE,
    FAILED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ReconciliationOutcome> getEntries() {
        return $ENTRIES;
    }
}
