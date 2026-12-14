package com.amazon.rabbit.chat.bric;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ChatFailureReason.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/chat/bric/ChatMessageBusException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "reason", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getReason", "()Ljava/lang/String;", "userFacingMessage", "getUserFacingMessage", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChatMessageBusException extends Exception {
    private final String reason;

    public ChatMessageBusException(String str, Throwable th) {
        super(CursorUtil$$ExternalSyntheticOutline0.m(str, "reason", "Chat MessageBus failure: ", str), th);
        this.reason = str;
    }

    public /* synthetic */ ChatMessageBusException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : th);
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getUserFacingMessage() {
        String str = this.reason;
        switch (str.hashCode()) {
            case -650553818:
                return !str.equals(ChatFailureReason.MESSAGE_BUS_NOT_AVAILABLE) ? "An unexpected error occurred" : "Chat service is not available";
            case -318839936:
                return !str.equals("MESSAGE_BUS_NOT_READY") ? "An unexpected error occurred" : "Chat service is not ready yet, please try again";
            case -314307713:
                return !str.equals(ChatFailureReason.NETWORK_UNAVAILABLE) ? "An unexpected error occurred" : "No network connection, please check your connectivity";
            case 1720645138:
                return !str.equals("MESSAGE_BUS_DEPENDENCY_EXCEPTION") ? "An unexpected error occurred" : "Failed to send message, please try again";
            default:
                return "An unexpected error occurred";
        }
    }
}
