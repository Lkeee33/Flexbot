package com.amazon.jjcomms.transport;

import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.jjcomms.datamodels.TransportMessage;
import kotlin.Metadata;

/* JADX INFO: compiled from: PriorityQueue.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0012J\u001d\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\t\u001a\u0004\u0018\u00010\u0006H&J\n\u0010\n\u001a\u0004\u0018\u00010\u0006H&R\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/amazon/jjcomms/transport/PriorityQueue;", "", "enqueue", "Lkotlin/Result;", "", "message", "Lcom/amazon/jjcomms/datamodels/TransportMessage;", "enqueue-IoAF18A", "(Lcom/amazon/jjcomms/datamodels/TransportMessage;)Ljava/lang/Object;", "dequeue", "peek", MetricsConfigurationConstants.SIZE_KEY, "", "getSize", "()I", "isEmpty", "", "()Z", "Factory", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PriorityQueue {

    /* JADX INFO: compiled from: PriorityQueue.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/amazon/jjcomms/transport/PriorityQueue$Factory;", "", "create", "Lcom/amazon/jjcomms/transport/PriorityQueue;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Factory {
        PriorityQueue create();
    }

    TransportMessage dequeue();

    /* JADX INFO: renamed from: enqueue-IoAF18A, reason: not valid java name */
    Object mo13060enqueueIoAF18A(TransportMessage message);

    int getSize();

    boolean isEmpty();

    TransportMessage peek();
}
