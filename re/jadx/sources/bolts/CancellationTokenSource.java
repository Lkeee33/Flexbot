package bolts;

import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes22.dex */
public class CancellationTokenSource implements Closeable {
    public boolean cancellationRequested;
    public boolean closed;
    public ScheduledFuture<?> scheduledCancellation;
    public final Object lock = new Object();
    public final ArrayList registrations = new ArrayList();
    public final ScheduledExecutorService executor = BoltsExecutors.scheduled();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.lock) {
            try {
                if (this.closed) {
                    return;
                }
                ScheduledFuture<?> scheduledFuture = this.scheduledCancellation;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    this.scheduledCancellation = null;
                }
                Iterator it = this.registrations.iterator();
                while (it.hasNext()) {
                    ((CancellationTokenRegistration) it.next()).close();
                }
                this.registrations.clear();
                this.closed = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isCancellationRequested() {
        boolean z2;
        synchronized (this.lock) {
            throwIfClosed();
            z2 = this.cancellationRequested;
        }
        return z2;
    }

    public final void throwIfClosed() {
        if (this.closed) {
            throw new IllegalStateException("Object already closed");
        }
    }

    public final String toString() {
        Locale locale = Locale.US;
        StringBuilder sbM = FontRequest$$ExternalSyntheticOutline0.m(getClass().getName(), "@", Integer.toHexString(hashCode()), "[cancellationRequested=", Boolean.toString(isCancellationRequested()));
        sbM.append("]");
        return sbM.toString();
    }
}
