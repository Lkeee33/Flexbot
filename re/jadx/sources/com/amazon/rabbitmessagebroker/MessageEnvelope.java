package com.amazon.rabbitmessagebroker;

import com.amazon.rabbit.platform.messagebus.Configuration;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* JADX INFO: loaded from: classes17.dex */
public class MessageEnvelope {
    private final JsonObject attributes;
    private final Configuration configuration;
    private final String encoding;
    private final JsonElement message;
    private final String messageId;
    private final long publishTimestamp;

    public MessageEnvelope(String str, JsonElement jsonElement, String str2, long j2) {
        this(str, jsonElement, str2, j2, null, new Configuration());
    }

    public MessageEnvelope(String str, JsonElement jsonElement, String str2, long j2, JsonObject jsonObject) {
        this(str, jsonElement, str2, j2, jsonObject, new Configuration());
    }

    public MessageEnvelope(String str, JsonElement jsonElement, String str2, long j2, JsonObject jsonObject, Configuration configuration) {
        this.messageId = str;
        this.message = jsonElement;
        this.encoding = str2;
        this.publishTimestamp = j2;
        this.attributes = jsonObject;
        this.configuration = configuration;
    }

    public JsonObject getAttributes() {
        return this.attributes;
    }

    public Configuration getConfiguration() {
        return this.configuration;
    }

    public String getEncoding() {
        return this.encoding;
    }

    public JsonElement getMessage() {
        return this.message;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public long getPublishTimestamp() {
        return this.publishTimestamp;
    }
}
