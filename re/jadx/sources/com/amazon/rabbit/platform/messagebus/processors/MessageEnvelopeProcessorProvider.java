package com.amazon.rabbit.platform.messagebus.processors;

import com.amazon.rabbit.platform.messagebus.Message;
import com.amazon.rabbit.platform.messagebus.Processor;
import com.amazon.rabbit.platform.messagequeue.MessageQueue;
import kotlin.Metadata;

/* JADX INFO: compiled from: MessageEnvelopeProcessorProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\bH&J \u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0003j\u0002`\u000b2\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/processors/MessageEnvelopeProcessorProvider;", "", "getEnqueueMessageEnvelopeProcessor", "Lcom/amazon/rabbit/platform/messagebus/Processor;", "Lcom/amazon/rabbit/platform/messagebus/Message;", "Lcom/amazon/rabbit/platform/messagequeue/MessageQueue$Message;", "Lcom/amazon/rabbit/platform/messagebus/MessageBusEnqueueProcessor;", "name", "", "getDequeueMessageEnvelopeProcessor", "", "Lcom/amazon/rabbit/platform/messagebus/MessageBusDequeueProcessor;", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MessageEnvelopeProcessorProvider {
    Processor<MessageQueue.Message, Boolean> getDequeueMessageEnvelopeProcessor(String name);

    Processor<Message, MessageQueue.Message> getEnqueueMessageEnvelopeProcessor(String name);
}
