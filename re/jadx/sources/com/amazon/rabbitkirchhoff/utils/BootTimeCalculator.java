package com.amazon.rabbitkirchhoff.utils;

import android.os.SystemClock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BootTimeCalculator.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitkirchhoff/utils/BootTimeCalculator;", "", "<init>", "()V", "readWriteLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "cachedBootTimeMicros", "", "lastCacheUpdateUptime", "getBootTimeMicros", "currentUptimeNanos", "Companion", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BootTimeCalculator {
    private static final long CACHE_REFRESH_INTERVAL_NANOS = 1000000000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final BootTimeCalculator instance = new BootTimeCalculator();
    private long cachedBootTimeMicros;
    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    private long lastCacheUpdateUptime = -1000000000;

    /* JADX INFO: compiled from: BootTimeCalculator.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbitkirchhoff/utils/BootTimeCalculator$Companion;", "", "<init>", "()V", "instance", "Lcom/amazon/rabbitkirchhoff/utils/BootTimeCalculator;", "getInstance", "()Lcom/amazon/rabbitkirchhoff/utils/BootTimeCalculator;", "CACHE_REFRESH_INTERVAL_NANOS", "", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BootTimeCalculator getInstance() {
            return BootTimeCalculator.instance;
        }
    }

    private BootTimeCalculator() {
    }

    public final long getBootTimeMicros(long currentUptimeNanos) {
        ReentrantReadWriteLock.ReadLock lock = this.readWriteLock.readLock();
        lock.lock();
        try {
            if (currentUptimeNanos - this.lastCacheUpdateUptime < 1000000000) {
                long j2 = this.cachedBootTimeMicros;
                lock.unlock();
                return j2;
            }
            Unit unit = Unit.INSTANCE;
            lock.unlock();
            ReentrantReadWriteLock reentrantReadWriteLock = this.readWriteLock;
            ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
            int i2 = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i3 = 0; i3 < readHoldCount; i3++) {
                lock2.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                if (currentUptimeNanos - this.lastCacheUpdateUptime >= 1000000000) {
                    long j3 = 1000;
                    this.cachedBootTimeMicros = (System.currentTimeMillis() * j3) - (SystemClock.elapsedRealtimeNanos() / j3);
                    this.lastCacheUpdateUptime = currentUptimeNanos;
                }
                return this.cachedBootTimeMicros;
            } finally {
                while (i2 < readHoldCount) {
                    lock2.lock();
                    i2++;
                }
                writeLock.unlock();
            }
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }
}
