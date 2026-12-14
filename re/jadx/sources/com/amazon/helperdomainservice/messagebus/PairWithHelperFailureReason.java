package com.amazon.helperdomainservice.messagebus;

import kotlin.Metadata;

/* JADX INFO: compiled from: PairWithHelperFailureReason.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/PairWithHelperFailureReason;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "HELPER_ALREADY_PAIRED", "HELPER_IS_NOT_ASSIGNED_TO_DRIVER", "INVALID_DRIVER_SESSION", "INVALID_HELPER_SESSION", "EXCEEDED_EXPECTED_NUMBER_OF_HELPERS", "SYSTEM_ERROR", "INVALID_INPUT", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public enum PairWithHelperFailureReason {
    HELPER_ALREADY_PAIRED("helper_already_paired"),
    HELPER_IS_NOT_ASSIGNED_TO_DRIVER("helper_is_not_assigned_to_driver"),
    INVALID_DRIVER_SESSION("invalid_driver_session"),
    INVALID_HELPER_SESSION("invalid_helper_session"),
    EXCEEDED_EXPECTED_NUMBER_OF_HELPERS("exceeded_expected_number_of_helpers"),
    SYSTEM_ERROR("system_error"),
    INVALID_INPUT("invalid_input");

    private final String value;

    PairWithHelperFailureReason(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
