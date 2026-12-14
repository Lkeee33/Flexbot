package com.amplifyframework.logging;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: LoggingEventName.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amplifyframework/logging/LoggingEventName;", "", "name", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "WRITE_LOG_FAILURE", "FLUSH_LOG_FAILURE", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum LoggingEventName {
    WRITE_LOG_FAILURE("writeLogFailure"),
    FLUSH_LOG_FAILURE("flushLogFailure");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    LoggingEventName(String str) {
    }

    public static EnumEntries<LoggingEventName> getEntries() {
        return $ENTRIES;
    }
}
