package com.amazon.rabbit.platform.io;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageBusDecompressionException.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/platform/io/MessageBusDecompressionException;", "Ljava/io/IOException;", "limit", "", "topic", "", "<init>", "(ILjava/lang/String;)V", "getLimit", "()I", "getTopic", "()Ljava/lang/String;", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MessageBusDecompressionException extends IOException {
    private final int limit;
    private final String topic;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageBusDecompressionException(int i2, String topic) {
        super("Decompressed data exceeds maximum allowed size of " + i2 + " bytes for topic " + topic);
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.limit = i2;
        this.topic = topic;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final String getTopic() {
        return this.topic;
    }
}
