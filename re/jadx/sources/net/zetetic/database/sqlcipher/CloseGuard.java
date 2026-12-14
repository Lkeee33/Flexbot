package net.zetetic.database.sqlcipher;

import android.util.Log;

/* JADX INFO: loaded from: classes20.dex */
public final class CloseGuard {
    public Throwable allocationSite;
    private static final CloseGuard NOOP = new CloseGuard();
    private static volatile boolean ENABLED = true;
    private static volatile Reporter REPORTER = new DefaultReporter(0);

    public static final class DefaultReporter implements Reporter {
        private DefaultReporter() {
        }

        public /* synthetic */ DefaultReporter(int i2) {
            this();
        }

        @Override // net.zetetic.database.sqlcipher.CloseGuard.Reporter
        public final void report(Throwable th) {
            Log.w("A resource was acquired at attached stack trace but never released. See java.io.Closeable for information on avoiding resource leaks.", th);
        }
    }

    public interface Reporter {
        void report(Throwable th);
    }

    private CloseGuard() {
    }

    public static CloseGuard get() {
        return !ENABLED ? NOOP : new CloseGuard();
    }

    public static Reporter getReporter() {
        return REPORTER;
    }

    public static void setEnabled(boolean z2) {
        ENABLED = z2;
    }

    public static void setReporter(Reporter reporter) {
        if (reporter == null) {
            throw new NullPointerException("reporter == null");
        }
        REPORTER = reporter;
    }

    public final void open() {
        if (this == NOOP || !ENABLED) {
            return;
        }
        this.allocationSite = new Throwable("Explicit termination method 'close' not called");
    }

    public final void warnIfOpen() {
        if (this.allocationSite == null || !ENABLED) {
            return;
        }
        REPORTER.report(this.allocationSite);
    }
}
