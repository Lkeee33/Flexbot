package com.amazon.rabbit.returns.framework.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: NewsfeedReturnsErrors.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/returns/framework/metrics/NewsfeedReturnsErrors;", "", "<init>", "(Ljava/lang/String;I)V", "TRANSPORTER_ONDUTY", "NO_REMINDERS_FOUND", "RabbitReturnsFramework-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum NewsfeedReturnsErrors {
    TRANSPORTER_ONDUTY,
    NO_REMINDERS_FOUND;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<NewsfeedReturnsErrors> getEntries() {
        return $ENTRIES;
    }
}
