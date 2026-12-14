package com.amazon.flex.rabbit.sentinel.verification;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: VerificationStatusError.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/verification/VerificationStatusError;", "", "<init>", "(Ljava/lang/String;I)V", "NO_SESSION", "INSTRUCTION_FETCH_FAILED", "NO_INSTRUCTION", "INSTRUCTION_NOT_ELIGIBLE", "MESSAGE_BUS_UNAVAILABLE", "TIMEOUT", "REQUEST_FAILED", "STALE_RESPONSE", "UNEXPECTED_RESPONSE", "CHECKPOINT_MISMATCH", "UNEXPECTED_FAILURE", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VerificationStatusError {
    NO_SESSION,
    INSTRUCTION_FETCH_FAILED,
    NO_INSTRUCTION,
    INSTRUCTION_NOT_ELIGIBLE,
    MESSAGE_BUS_UNAVAILABLE,
    TIMEOUT,
    REQUEST_FAILED,
    STALE_RESPONSE,
    UNEXPECTED_RESPONSE,
    CHECKPOINT_MISMATCH,
    UNEXPECTED_FAILURE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<VerificationStatusError> getEntries() {
        return $ENTRIES;
    }
}
