package com.amazon.rabbit.olsen.impl;

import com.amazon.rabbit.flexOnboardingRabbitAndroid.singpass.SingpassFlowHandler;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OlsenQueryEvent.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/olsen/impl/QueryEventType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SENT", "COMPLETED", "INPUT_REQUIRED", "FAILED", "CANCELED", "ERROR", "TIMEOUT", "CONNECTION_LOST", "client-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum QueryEventType {
    SENT("sent"),
    COMPLETED("completed"),
    INPUT_REQUIRED("input_required"),
    FAILED(SingpassFlowHandler.STATUS_FAILED),
    CANCELED("canceled"),
    ERROR("error"),
    TIMEOUT("timeout"),
    CONNECTION_LOST("connection_lost");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    QueryEventType(String str) {
        this.value = str;
    }

    public static EnumEntries<QueryEventType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
