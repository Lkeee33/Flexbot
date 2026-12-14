package com.amazon.helperdomainservice.messagebus;

import kotlin.Metadata;

/* JADX INFO: compiled from: UnPairWithHelperAggregatedFailureReason.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/UnPairWithHelperAggregatedFailureReason;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "INVALID_DRIVER_SESSION", "SYSTEM_ERROR", "INVALID_INPUT", "AT_LEAST_ONE_HELPER_FAILED_TO_UNPAIR", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public enum UnPairWithHelperAggregatedFailureReason {
    INVALID_DRIVER_SESSION("invalid_driver_session"),
    SYSTEM_ERROR("system_error"),
    INVALID_INPUT("invalid_input"),
    AT_LEAST_ONE_HELPER_FAILED_TO_UNPAIR("at_least_one_helper_failed_to_pair");

    private final String value;

    UnPairWithHelperAggregatedFailureReason(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
