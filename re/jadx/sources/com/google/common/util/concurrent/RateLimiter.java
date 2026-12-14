package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.math.LongMath;
import java.time.Duration;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public abstract class RateLimiter {
    public volatile Object mutexDoNotUseDirectly;
    public final SleepingStopwatch stopwatch;

    public static abstract class SleepingStopwatch {
        public static SleepingStopwatch createFromSystemTimer() {
            return new SleepingStopwatch() { // from class: com.google.common.util.concurrent.RateLimiter.SleepingStopwatch.1
                public final Stopwatch stopwatch = Stopwatch.createStarted();

                @Override // com.google.common.util.concurrent.RateLimiter.SleepingStopwatch
                public final long readMicros() {
                    TimeUnit timeUnit = TimeUnit.MICROSECONDS;
                    Stopwatch stopwatch = this.stopwatch;
                    return timeUnit.convert(stopwatch.isRunning ? stopwatch.ticker.read() - stopwatch.startTick : 0L, TimeUnit.NANOSECONDS);
                }

                @Override // com.google.common.util.concurrent.RateLimiter.SleepingStopwatch
                public final void sleepMicrosUninterruptibly(long j2) {
                    if (j2 > 0) {
                        Uninterruptibles.sleepUninterruptibly(j2, TimeUnit.MICROSECONDS);
                    }
                }
            };
        }

        public abstract long readMicros();

        public abstract void sleepMicrosUninterruptibly(long j2);
    }

    public RateLimiter(SleepingStopwatch sleepingStopwatch) {
        this.stopwatch = (SleepingStopwatch) Preconditions.checkNotNull(sleepingStopwatch);
    }

    private static void checkPermits(int i2) {
        Preconditions.checkArgument(i2 > 0, "Requested permits (%s) must be positive", i2);
    }

    public static RateLimiter create(double d2) {
        return create(d2, SleepingStopwatch.createFromSystemTimer());
    }

    public static RateLimiter create(double d2, long j2, TimeUnit timeUnit) {
        Preconditions.checkArgument(j2 >= 0, "warmupPeriod must not be negative: %s", j2);
        return create(d2, j2, timeUnit, 3.0d, SleepingStopwatch.createFromSystemTimer());
    }

    public static RateLimiter create(double d2, long j2, TimeUnit timeUnit, double d3, SleepingStopwatch sleepingStopwatch) {
        SmoothRateLimiter.SmoothWarmingUp smoothWarmingUp = new SmoothRateLimiter.SmoothWarmingUp(sleepingStopwatch, j2, timeUnit, d3);
        smoothWarmingUp.setRate(d2);
        return smoothWarmingUp;
    }

    public static RateLimiter create(double d2, SleepingStopwatch sleepingStopwatch) {
        SmoothRateLimiter.SmoothBursty smoothBursty = new SmoothRateLimiter.SmoothBursty(sleepingStopwatch);
        smoothBursty.setRate(d2);
        return smoothBursty;
    }

    public static RateLimiter create(double d2, Duration duration) {
        return create(d2, Internal.toNanosSaturated(duration), TimeUnit.NANOSECONDS);
    }

    public final Object mutex() {
        Object obj;
        Object obj2 = this.mutexDoNotUseDirectly;
        if (obj2 != null) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.mutexDoNotUseDirectly;
                if (obj == null) {
                    obj = new Object();
                    this.mutexDoNotUseDirectly = obj;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final void setRate(double d2) {
        Preconditions.checkArgument(d2 > 0.0d, "rate must be positive");
        synchronized (mutex()) {
            long micros = this.stopwatch.readMicros();
            SmoothRateLimiter smoothRateLimiter = (SmoothRateLimiter) this;
            smoothRateLimiter.resync(micros);
            double micros2 = TimeUnit.SECONDS.toMicros(1L) / d2;
            smoothRateLimiter.stableIntervalMicros = micros2;
            smoothRateLimiter.doSetRate(d2, micros2);
        }
    }

    public final String toString() {
        double micros;
        Locale locale = Locale.ROOT;
        synchronized (mutex()) {
            micros = TimeUnit.SECONDS.toMicros(1L) / ((SmoothRateLimiter) this).stableIntervalMicros;
        }
        return String.format(locale, "RateLimiter[stableRate=%3.1fqps]", Double.valueOf(micros));
    }

    public final boolean tryAcquire() {
        long jMax = Math.max(TimeUnit.MICROSECONDS.toMicros(0L), 0L);
        checkPermits(1);
        synchronized (mutex()) {
            long micros = this.stopwatch.readMicros();
            if (((SmoothRateLimiter) this).nextFreeTicketMicros - jMax > micros) {
                return false;
            }
            SmoothRateLimiter smoothRateLimiter = (SmoothRateLimiter) this;
            smoothRateLimiter.resync(micros);
            long j2 = smoothRateLimiter.nextFreeTicketMicros;
            double d2 = 1;
            double dMin = Math.min(d2, smoothRateLimiter.storedPermits);
            smoothRateLimiter.nextFreeTicketMicros = LongMath.saturatedAdd(smoothRateLimiter.nextFreeTicketMicros, ((long) ((d2 - dMin) * smoothRateLimiter.stableIntervalMicros)) + smoothRateLimiter.storedPermitsToWaitTime(smoothRateLimiter.storedPermits, dMin));
            smoothRateLimiter.storedPermits -= dMin;
            this.stopwatch.sleepMicrosUninterruptibly(Math.max(j2 - micros, 0L));
            return true;
        }
    }
}
