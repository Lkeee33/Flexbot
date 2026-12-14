package com.google.firebase.messaging.reporting;

/* JADX INFO: loaded from: classes14.dex */
public final class MessagingClientEventExtension {
    private static final MessagingClientEventExtension DEFAULT_INSTANCE = new MessagingClientEventExtension(new Builder().messaging_client_event_);
    public final MessagingClientEvent messaging_client_event_;

    public static final class Builder {
        public MessagingClientEvent messaging_client_event_ = null;
    }

    public MessagingClientEventExtension(MessagingClientEvent messagingClientEvent) {
        this.messaging_client_event_ = messagingClientEvent;
    }

    public static MessagingClientEventExtension getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}
