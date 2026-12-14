package com.amazon.helperdomainservice.messagebus;

import com.amazon.rabbit.platform.MessageBusConstant;
import kotlin.Metadata;

/* JADX INFO: compiled from: ResponseStatusV2.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/ResponseStatusV2;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "SUCCESS", MessageBusConstant.Status.RETRYABLE_ERROR, "UNRETRYABLE_ERROR", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public enum ResponseStatusV2 {
    SUCCESS("SUCCESS"),
    RETRYABLE_ERROR(MessageBusConstant.Status.RETRYABLE_ERROR),
    UNRETRYABLE_ERROR("UNRETRYABLE_ERROR");

    private final String value;

    ResponseStatusV2(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
