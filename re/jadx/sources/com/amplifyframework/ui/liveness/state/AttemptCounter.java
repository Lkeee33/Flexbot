package com.amplifyframework.ui.liveness.state;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AttemptCounter.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/amplifyframework/ui/liveness/state/AttemptCounter;", "", "<init>", "()V", "getCount", "", "countAttempt", "", "Companion", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttemptCounter {
    public static final int $stable = 0;
    public static final long ATTEMPT_COUNT_RESET_INTERVAL_MS = 300000;
    private static int attemptCount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static long latestAttemptTimeStamp = System.currentTimeMillis();

    /* JADX INFO: compiled from: AttemptCounter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/amplifyframework/ui/liveness/state/AttemptCounter$Companion;", "", "<init>", "()V", "ATTEMPT_COUNT_RESET_INTERVAL_MS", "", "attemptCount", "", "getAttemptCount", "()I", "setAttemptCount", "(I)V", "latestAttemptTimeStamp", "getLatestAttemptTimeStamp", "()J", "setLatestAttemptTimeStamp", "(J)V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getAttemptCount() {
            return AttemptCounter.attemptCount;
        }

        public final long getLatestAttemptTimeStamp() {
            return AttemptCounter.latestAttemptTimeStamp;
        }

        public final void setAttemptCount(int i2) {
            AttemptCounter.attemptCount = i2;
        }

        public final void setLatestAttemptTimeStamp(long j2) {
            AttemptCounter.latestAttemptTimeStamp = j2;
        }
    }

    public final void countAttempt() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - latestAttemptTimeStamp > 300000) {
            attemptCount = 0;
        }
        attemptCount++;
        latestAttemptTimeStamp = jCurrentTimeMillis;
    }

    public final int getCount() {
        return attemptCount;
    }
}
