package com.amazon.client.metrics.thirdparty.internal;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes23.dex */
public class AggregatingTimer {
    private static final TimeUnit TIMEUNIT = TimeUnit.MILLISECONDS;
    private final boolean mAllowRunningTimers;
    private int mRunningCount = 0;
    private int mTotalSamplesCount = 0;
    private long mLastUpdatedTime = 0;
    private double mTotalElapsedTime = 0.0d;

    public AggregatingTimer(boolean z2) {
        this.mAllowRunningTimers = z2;
    }

    public void addTime(double d2, int i2) {
        DoubleValidator.validateDouble(d2);
        this.mTotalElapsedTime += d2;
        this.mTotalSamplesCount += i2;
    }

    public long getCurrentTimeMillis() {
        return System.currentTimeMillis();
    }

    public double getElapsedTime() {
        int i2 = this.mRunningCount;
        if (i2 <= 0) {
            return this.mTotalElapsedTime;
        }
        if (!this.mAllowRunningTimers) {
            throw new IllegalStateException(ExifInterface$$ExternalSyntheticOutline0.m(" start calls not matched with stop.", this.mRunningCount, new StringBuilder("Cannot get elapsed time - ")));
        }
        return this.mTotalElapsedTime + ((getCurrentTimeMillis() - this.mLastUpdatedTime) * ((long) i2));
    }

    public int getSamples() {
        return !this.mAllowRunningTimers ? this.mTotalSamplesCount : this.mTotalSamplesCount + this.mRunningCount;
    }

    public TimeUnit getTimeUnit() {
        return TIMEUNIT;
    }

    public int numRunningTimers() {
        return this.mRunningCount;
    }

    public void startTimer() {
        long currentTimeMillis = getCurrentTimeMillis();
        int i2 = this.mRunningCount;
        if (i2 > 0) {
            this.mTotalElapsedTime += (currentTimeMillis - this.mLastUpdatedTime) * ((long) i2);
        }
        this.mLastUpdatedTime = currentTimeMillis;
        this.mRunningCount = i2 + 1;
    }

    public void stopTimer() {
        long currentTimeMillis = getCurrentTimeMillis();
        int i2 = this.mRunningCount;
        if (i2 > 0) {
            this.mTotalElapsedTime += (currentTimeMillis - this.mLastUpdatedTime) * ((long) i2);
            this.mRunningCount = i2 - 1;
            this.mLastUpdatedTime = currentTimeMillis;
            this.mTotalSamplesCount++;
        }
    }
}
