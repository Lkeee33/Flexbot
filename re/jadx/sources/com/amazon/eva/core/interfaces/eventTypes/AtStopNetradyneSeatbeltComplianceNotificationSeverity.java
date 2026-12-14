package com.amazon.eva.core.interfaces.eventTypes;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AtStopNetradyneSeatbeltComplianceNotification.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/eva/core/interfaces/eventTypes/AtStopNetradyneSeatbeltComplianceNotificationSeverity;", "", "<init>", "(Ljava/lang/String;I)V", "Low", "Moderate", "Severe", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AtStopNetradyneSeatbeltComplianceNotificationSeverity {
    Low,
    Moderate,
    Severe;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AtStopNetradyneSeatbeltComplianceNotificationSeverity> getEntries() {
        return $ENTRIES;
    }
}
