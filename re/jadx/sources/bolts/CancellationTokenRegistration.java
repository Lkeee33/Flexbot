package bolts;

import java.io.Closeable;

/* JADX INFO: loaded from: classes22.dex */
public final class CancellationTokenRegistration implements Closeable {
    public Task.AnonymousClass2 action;
    public boolean closed;
    public final Object lock = new Object();
    public CancellationTokenSource tokenSource;

    public CancellationTokenRegistration(CancellationTokenSource cancellationTokenSource, Task.AnonymousClass2 anonymousClass2) {
        this.tokenSource = cancellationTokenSource;
        this.action = anonymousClass2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.lock) {
            try {
                if (this.closed) {
                    return;
                }
                this.closed = true;
                CancellationTokenSource cancellationTokenSource = this.tokenSource;
                synchronized (cancellationTokenSource.lock) {
                    cancellationTokenSource.throwIfClosed();
                    cancellationTokenSource.registrations.remove(this);
                }
                this.tokenSource = null;
                this.action = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void runAction() {
        synchronized (this.lock) {
            try {
                if (this.closed) {
                    throw new IllegalStateException("Object already closed");
                }
                this.action.run();
                close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
