package com.amazon.client.metrics.thirdparty.transport;

/* JADX INFO: loaded from: classes23.dex */
public interface TransportStateNotifier {

    public interface TransportWarmedListener {
        void notifyTransportWarmed();
    }

    void listenForTransportWarmed(TransportWarmedListener transportWarmedListener);
}
