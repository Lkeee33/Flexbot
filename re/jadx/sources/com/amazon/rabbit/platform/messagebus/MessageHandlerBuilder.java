package com.amazon.rabbit.platform.messagebus;

import com.amazon.rabbit.brics.Builder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.gson.JsonElement;
import kotlin.Metadata;

/* JADX INFO: compiled from: MessageHandlerBuilder.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/MessageHandlerBuilder;", "Lcom/amazon/rabbit/brics/Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/platform/messagebus/MessageHandlerRouter;", "subscriberData", "Lcom/google/gson/JsonElement;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MessageHandlerBuilder extends Builder {
    MessageHandlerRouter<?> build(JsonElement subscriberData);
}
