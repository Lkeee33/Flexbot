package com.amazon.rabbit.chat.bric;

import kotlin.Metadata;

/* JADX INFO: compiled from: ChatFailureReason.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/chat/bric/ChatFailureReason;", "", "<init>", "()V", ChatFailureReason.NETWORK_UNAVAILABLE, "", ChatFailureReason.MESSAGE_BUS_NOT_AVAILABLE, "MESSAGE_BUS_NOT_READY", "MESSAGE_BUS_DEPENDENCY_EXCEPTION", "JSON_PARSE_EXCEPTION", "QUERY_TIMED_OUT", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChatFailureReason {
    public static final ChatFailureReason INSTANCE = new ChatFailureReason();
    public static final String JSON_PARSE_EXCEPTION = "JSON_PARSE_EXCEPTION";
    public static final String MESSAGE_BUS_DEPENDENCY_EXCEPTION = "MESSAGE_BUS_DEPENDENCY_EXCEPTION";
    public static final String MESSAGE_BUS_NOT_AVAILABLE = "MESSAGE_BUS_NOT_AVAILABLE";
    public static final String MESSAGE_BUS_NOT_READY = "MESSAGE_BUS_NOT_READY";
    public static final String NETWORK_UNAVAILABLE = "NETWORK_UNAVAILABLE";
    public static final String QUERY_TIMED_OUT = "QUERY_TIMED_OUT";

    private ChatFailureReason() {
    }
}
