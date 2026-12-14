package com.amazon.rabbit.olsen.impl;

import com.amazon.mobile.attestation.AttestationFailureReason;
import com.amazon.rabbit.android.thirdpartylockers.business.hes.HesGatewayImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OlsenConnectionEvent.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/olsen/impl/ConnectionTrigger;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "QUERY", "PUSH", "IDLE_TIMEOUT", "SERVER_CLOSE", HesGatewayImpl.ERROR_CODE_NETWORK, "CLIENT_CLOSE", "client-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ConnectionTrigger {
    QUERY("query"),
    PUSH("push"),
    IDLE_TIMEOUT("idle_timeout"),
    SERVER_CLOSE("server_close"),
    NETWORK_ERROR(AttestationFailureReason.NETWORK_ERROR),
    CLIENT_CLOSE("client_close");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    ConnectionTrigger(String str) {
        this.value = str;
    }

    public static EnumEntries<ConnectionTrigger> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
