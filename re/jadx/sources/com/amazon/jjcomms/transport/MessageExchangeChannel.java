package com.amazon.jjcomms.transport;

import com.amazon.jackjack.datamodels.events;
import com.amazon.jjcomms.connection.BluetoothConnector;
import com.amazon.jjcomms.datamodels.DeviceType;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: MessageExchangeChannel.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\fJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u000b\u001a\u00020\u0003H&R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/amazon/jjcomms/transport/MessageExchangeChannel;", "", "write", "", "baseEvent", "Lcom/amazon/jackjack/datamodels/events$BaseEvent;", "incomingEvent", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/jjcomms/transport/ReadEvent;", "getIncomingEvent", "()Lkotlinx/coroutines/flow/Flow;", "cancel", "Factory", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MessageExchangeChannel {

    /* JADX INFO: compiled from: MessageExchangeChannel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/amazon/jjcomms/transport/MessageExchangeChannel$Factory;", "", "create", "Lcom/amazon/jjcomms/transport/MessageExchangeChannel;", "connection", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$Connection;", "deviceType", "Lcom/amazon/jjcomms/datamodels/DeviceType;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Factory {
        MessageExchangeChannel create(BluetoothConnector.ConnectionAttempt.Connection connection, DeviceType deviceType);
    }

    void cancel();

    Flow<ReadEvent> getIncomingEvent();

    void write(events.BaseEvent baseEvent);
}
