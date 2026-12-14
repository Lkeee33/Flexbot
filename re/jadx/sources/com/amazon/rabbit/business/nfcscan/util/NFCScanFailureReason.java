package com.amazon.rabbit.business.nfcscan.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: NFCScanFailureReason.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/util/NFCScanFailureReason;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TIMESTAMP_OUT_OF_BOUNDS", "INACTIVE_DEVICE", "TAMPER_DETECTED", "INVALID_URL", "UNMATCH_LOCATION", "LATE_CHECK_IN", "GENERIC_FAILURE", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum NFCScanFailureReason {
    TIMESTAMP_OUT_OF_BOUNDS("TIMESTAMP_OUT_OF_BOUNDS"),
    INACTIVE_DEVICE("INACTIVE_DEVICE"),
    TAMPER_DETECTED("TAMPER_DETECTED"),
    INVALID_URL("INVALID_URL"),
    UNMATCH_LOCATION("UNMATCH_LOCATION"),
    LATE_CHECK_IN("LATE_CHECK_IN"),
    GENERIC_FAILURE("GENERIC_FAILURE");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    NFCScanFailureReason(String str) {
        this.value = str;
    }

    public static EnumEntries<NFCScanFailureReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
