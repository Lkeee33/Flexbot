package com.amazon.camel.droid.serializers.model;

/* JADX INFO: loaded from: classes23.dex */
public class Request extends Message {
    private UserHeader userHeader;

    public Request(UserHeader userHeader, Message message) {
        super(message.getCloudPayload(), message.getLocalPayload());
        this.userHeader = userHeader;
    }

    public UserHeader getUserHeader() {
        return this.userHeader;
    }
}
