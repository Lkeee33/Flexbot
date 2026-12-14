package com.amplifyframework.api.aws;

import androidx.annotation.NonNull;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes18.dex */
enum SubscriptionMessageType {
    CONNECTION_INIT("connection_init"),
    CONNECTION_ACK("connection_ack"),
    CONNECTION_ERROR("connection_error"),
    CONNECTION_KEEP_ALIVE("ka"),
    CONNECTION_TERMINATE("connection_terminate"),
    SUBSCRIPTION_START("start"),
    SUBSCRIPTION_ACK("start_ack"),
    SUBSCRIPTION_DATA("data"),
    SUBSCRIPTION_ERROR("error"),
    SUBSCRIPTION_COMPLETE("complete"),
    SUBSCRIPTION_STOP("stop");

    private final String value;

    SubscriptionMessageType(String str) {
        this.value = str;
    }

    public static SubscriptionMessageType from(String str) {
        for (SubscriptionMessageType subscriptionMessageType : values()) {
            if (subscriptionMessageType.value.equals(str)) {
                return subscriptionMessageType;
            }
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("No such subscription message type: ", str));
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.value;
    }
}
