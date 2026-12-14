package com.withpersona.sdk2.inquiry.device;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PhoneCallMonitor.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/device/PhoneCallStatus;", "", "serializedValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSerializedValue", "()Ljava/lang/String;", "ON_CALL", "NONE_DETECTED", "UNAVAILABLE", "device_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PhoneCallStatus {
    ON_CALL("on_call"),
    NONE_DETECTED("none_detected"),
    UNAVAILABLE("unavailable");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String serializedValue;

    PhoneCallStatus(String str) {
        this.serializedValue = str;
    }

    public static EnumEntries<PhoneCallStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getSerializedValue() {
        return this.serializedValue;
    }
}
