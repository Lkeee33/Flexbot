package com.amazon.jjcomms.transport;

import com.amazon.jjcomms.datamodels.SendResult;
import com.amazon.jjcomms.datamodels.TransportMessage;
import kotlin.Metadata;

/* JADX INFO: compiled from: OutgoingMessageProcessor.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\f"}, d2 = {"Lcom/amazon/jjcomms/transport/OutgoingMessageProcessor;", "", "start", "", "messageExchangeChannel", "Lcom/amazon/jjcomms/transport/MessageExchangeChannel;", "stop", "send", "Lcom/amazon/jjcomms/datamodels/SendResult;", "message", "Lcom/amazon/jjcomms/datamodels/TransportMessage;", "Factory", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OutgoingMessageProcessor {

    /* JADX INFO: compiled from: OutgoingMessageProcessor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/amazon/jjcomms/transport/OutgoingMessageProcessor$Factory;", "", "create", "Lcom/amazon/jjcomms/transport/OutgoingMessageProcessor;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Factory {
        OutgoingMessageProcessor create();
    }

    SendResult send(TransportMessage message);

    void start(MessageExchangeChannel messageExchangeChannel);

    void stop();
}
