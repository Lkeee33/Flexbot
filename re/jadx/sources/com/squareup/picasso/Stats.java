package com.squareup.picasso;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes19.dex */
public final class Stats {
    private static final int BITMAP_DECODE_FINISHED = 2;
    private static final int BITMAP_TRANSFORMED_FINISHED = 3;
    private static final int CACHE_HIT = 0;
    private static final int CACHE_MISS = 1;
    private static final int DOWNLOAD_FINISHED = 4;
    private static final String STATS_THREAD_NAME = "Picasso-Stats";
    public long averageDownloadSize;
    public long averageOriginalBitmapSize;
    public long averageTransformedBitmapSize;
    public final Cache cache;
    public long cacheHits;
    public long cacheMisses;
    public int downloadCount;
    public final StatsHandler handler;
    public int originalBitmapCount;
    public long totalDownloadSize;
    public long totalOriginalBitmapSize;
    public long totalTransformedBitmapSize;
    public int transformedBitmapCount;

    public static class StatsHandler extends Handler {
        public final Stats stats;

        public StatsHandler(Looper looper, Stats stats) {
            super(looper);
            this.stats = stats;
        }

        @Override // android.os.Handler
        public final void handleMessage(final Message message) {
            int i2 = message.what;
            Stats stats = this.stats;
            if (i2 == 0) {
                stats.cacheHits++;
                return;
            }
            if (i2 == 1) {
                stats.cacheMisses++;
                return;
            }
            if (i2 == 2) {
                stats.performBitmapDecoded(message.arg1);
                return;
            }
            if (i2 == 3) {
                stats.performBitmapTransformed(message.arg1);
            } else if (i2 != 4) {
                Picasso.HANDLER.post(new Runnable() { // from class: com.squareup.picasso.Stats.StatsHandler.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        throw new AssertionError("Unhandled stats message." + message.what);
                    }
                });
            } else {
                stats.performDownloadFinished((Long) message.obj);
            }
        }
    }

    public Stats(Cache cache) {
        this.cache = cache;
        HandlerThread handlerThread = new HandlerThread(STATS_THREAD_NAME, 10);
        handlerThread.start();
        Utils.flushStackLocalLeaks(handlerThread.getLooper());
        this.handler = new StatsHandler(handlerThread.getLooper(), this);
    }

    private static long getAverage(int i2, long j2) {
        return j2 / ((long) i2);
    }

    public final StatsSnapshot createSnapshot() {
        Cache cache = this.cache;
        return new StatsSnapshot(cache.maxSize(), cache.size(), this.cacheHits, this.cacheMisses, this.totalDownloadSize, this.totalOriginalBitmapSize, this.totalTransformedBitmapSize, this.averageDownloadSize, this.averageOriginalBitmapSize, this.averageTransformedBitmapSize, this.downloadCount, this.originalBitmapCount, this.transformedBitmapCount, System.currentTimeMillis());
    }

    public final void performBitmapDecoded(long j2) {
        int i2 = this.originalBitmapCount + 1;
        this.originalBitmapCount = i2;
        long j3 = this.totalOriginalBitmapSize + j2;
        this.totalOriginalBitmapSize = j3;
        this.averageOriginalBitmapSize = getAverage(i2, j3);
    }

    public final void performBitmapTransformed(long j2) {
        this.transformedBitmapCount++;
        long j3 = this.totalTransformedBitmapSize + j2;
        this.totalTransformedBitmapSize = j3;
        this.averageTransformedBitmapSize = getAverage(this.originalBitmapCount, j3);
    }

    public final void performDownloadFinished(Long l2) {
        this.downloadCount++;
        long jLongValue = l2.longValue() + this.totalDownloadSize;
        this.totalDownloadSize = jLongValue;
        this.averageDownloadSize = getAverage(this.downloadCount, jLongValue);
    }
}
