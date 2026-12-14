package androidx.media3.common.util;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public class ConditionVariable {
    private final Clock clock;
    private boolean isOpen;

    public ConditionVariable() {
        this(Clock.DEFAULT);
    }

    public ConditionVariable(Clock clock) {
        this.clock = clock;
    }

    public synchronized void block() throws InterruptedException {
        while (!this.isOpen) {
            this.clock.onThreadBlocked();
            wait();
        }
    }

    public synchronized boolean block(long j2) throws InterruptedException {
        try {
            if (j2 <= 0) {
                return this.isOpen;
            }
            long jElapsedRealtime = this.clock.elapsedRealtime();
            long j3 = j2 + jElapsedRealtime;
            if (j3 < jElapsedRealtime) {
                block();
            } else {
                while (!this.isOpen && jElapsedRealtime < j3) {
                    this.clock.onThreadBlocked();
                    wait(j3 - jElapsedRealtime);
                    jElapsedRealtime = this.clock.elapsedRealtime();
                }
            }
            return this.isOpen;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void blockUninterruptible() {
        boolean z2 = false;
        while (!this.isOpen) {
            try {
                this.clock.onThreadBlocked();
                wait();
            } catch (InterruptedException unused) {
                z2 = true;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean blockUninterruptible(long j2) {
        try {
            if (j2 <= 0) {
                return this.isOpen;
            }
            long jElapsedRealtime = this.clock.elapsedRealtime();
            long j3 = j2 + jElapsedRealtime;
            if (j3 < jElapsedRealtime) {
                blockUninterruptible();
            } else {
                boolean z2 = false;
                while (!this.isOpen && jElapsedRealtime < j3) {
                    try {
                        this.clock.onThreadBlocked();
                        wait(j3 - jElapsedRealtime);
                    } catch (InterruptedException unused) {
                        z2 = true;
                    }
                    jElapsedRealtime = this.clock.elapsedRealtime();
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            }
            return this.isOpen;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean close() {
        boolean z2;
        z2 = this.isOpen;
        this.isOpen = false;
        return z2;
    }

    public synchronized boolean isOpen() {
        return this.isOpen;
    }

    public synchronized boolean open() {
        if (this.isOpen) {
            return false;
        }
        this.isOpen = true;
        notifyAll();
        return true;
    }
}
