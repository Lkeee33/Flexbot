package kotlinx.coroutines.channels;

import kotlinx.coroutines.Waiter;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class WaiterEB {
    public final Waiter waiter;

    public WaiterEB(Waiter waiter) {
        this.waiter = waiter;
    }

    public final String toString() {
        return "WaiterEB(" + this.waiter + ')';
    }
}
