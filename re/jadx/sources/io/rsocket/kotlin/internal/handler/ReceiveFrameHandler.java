package io.rsocket.kotlin.internal.handler;

/* JADX INFO: compiled from: FrameHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface ReceiveFrameHandler {
    boolean onReceiveCancelled(Throwable th);

    void onReceiveComplete();
}
