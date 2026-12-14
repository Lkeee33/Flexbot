package com.amazon.rabbitmessagebroker;

import com.amazon.rabbitmobilemetrics.keys.EventAttributes;

/* JADX INFO: loaded from: classes17.dex */
final class PublishAttemptContext {
    static final String BROKER_CONNECTED = "broker_connected";
    static final String BROKER_DISCONNECTED = "broker_disconnected";
    static final String NETWORK_AVAILABLE = "true";
    static final String NETWORK_UNAVAILABLE = "false";
    static final String NETWORK_UNKNOWN = "unknown";
    static final String OFFLINE_FAILURE = "offline_failure";
    static final String ONLINE_FAILURE = "online_failure";
    static final String UNKNOWN_NETWORK_FAILURE = "unknown_network_failure";
    private final Boolean networkAvailable;

    public PublishAttemptContext(Boolean bool, boolean z2, MessageBusEvent messageBusEvent) {
        this.networkAvailable = bool;
        messageBusEvent.addAttribute(EventAttributes.IS_NETWORK_CONNECTED, networkValue(bool));
        messageBusEvent.addAttribute(EventAttributes.SUBSTATUS, z2 ? BROKER_CONNECTED : BROKER_DISCONNECTED);
    }

    public static String failureContext(Boolean bool) {
        if (bool == null) {
            return UNKNOWN_NETWORK_FAILURE;
        }
        return bool.booleanValue() ? ONLINE_FAILURE : OFFLINE_FAILURE;
    }

    public static String networkValue(Boolean bool) {
        if (bool == null) {
            return "unknown";
        }
        return bool.booleanValue() ? "true" : "false";
    }

    public void addFailureContext(MessageBusEvent messageBusEvent) {
        messageBusEvent.addAttribute(EventAttributes.TYPE, failureContext(this.networkAvailable));
    }
}
