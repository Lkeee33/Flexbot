package com.amazon.lastmile.mobile.network.stream;

import kotlin.Metadata;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicLong;

/* JADX INFO: compiled from: StreamFlowController.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/lastmile/mobile/network/stream/StreamFlowController;", "", "<init>", "()V", "sendWindow", "Lkotlinx/atomicfu/AtomicLong;", "updateSendWindow", "", "newWindow", "", "availableSendWindow", "getAvailableSendWindow", "()J", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamFlowController {
    private final AtomicLong sendWindow = AtomicFU.atomic(4088L);

    public final long getAvailableSendWindow() {
        return this.sendWindow.getValue();
    }

    public final void updateSendWindow(long newWindow) {
        if (this.sendWindow.getValue() < newWindow) {
            AtomicLong atomicLong = this.sendWindow;
            while (!atomicLong.compareAndSet(atomicLong.getValue(), newWindow)) {
            }
        }
    }
}
