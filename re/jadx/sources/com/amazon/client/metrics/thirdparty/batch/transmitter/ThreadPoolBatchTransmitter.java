package com.amazon.client.metrics.thirdparty.batch.transmitter;

import android.content.Context;
import com.amazon.client.metrics.thirdparty.PeriodicMetricReporter;
import com.amazon.client.metrics.thirdparty.batch.queue.ByteArrayQueue;
import com.amazon.client.metrics.thirdparty.transport.MetricsTransport;
import com.amazon.device.utils.thirdparty.BackgroundThreadFactory;
import com.amazon.dp.logger.DPLogger;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes23.dex */
public abstract class ThreadPoolBatchTransmitter extends BatchTransmitter {
    private static final int THREAD_KEEP_ALIVE_TIME_MS = 1;
    private static final String THREAD_NAME_BATCH_TRANSMITTER = "BatchTransmitterThreadName";
    private static final int THREAD_POOL_CORE_SIZE = 1;
    private static final int THREAD_POOL_MAX_SIZE = 1;
    private static final int THREAD_POOL_QUEUE_CAPACITY = 2;
    private static final int THREAD_POOL_TERMINATION_WAIT_MS = 5000;
    private static final DPLogger log = new DPLogger("Metrics:ThreadPoolBatchTransmitter");
    protected ThreadPoolExecutor mThreadPoolExecutor;

    public ThreadPoolBatchTransmitter(ByteArrayQueue byteArrayQueue, MetricsTransport metricsTransport, UploadResultBroadcaster uploadResultBroadcaster, PeriodicMetricReporter periodicMetricReporter, Context context) {
        super(byteArrayQueue, metricsTransport, uploadResultBroadcaster, periodicMetricReporter, context);
        createDefaultThreadPoolExecutor();
    }

    private void createDefaultThreadPoolExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(2), new BackgroundThreadFactory(THREAD_NAME_BATCH_TRANSMITTER));
        this.mThreadPoolExecutor = threadPoolExecutor;
        threadPoolExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
    }

    @Override // com.amazon.client.metrics.thirdparty.batch.transmitter.BatchTransmitter
    public void shutdown() {
        super.shutdown();
        this.mThreadPoolExecutor.shutdown();
        try {
            ThreadPoolExecutor threadPoolExecutor = this.mThreadPoolExecutor;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (threadPoolExecutor.awaitTermination(5000L, timeUnit)) {
                return;
            }
            this.mThreadPoolExecutor.shutdownNow();
            if (this.mThreadPoolExecutor.awaitTermination(5000L, timeUnit)) {
                return;
            }
            log.error("shutdown", "Thread pool did not terminate.", new Object[0]);
        } catch (InterruptedException e2) {
            log.error("shutdown", "Thread pool interrupted on shutdown.", e2);
            Thread.currentThread().interrupt();
        }
    }

    @Override // com.amazon.client.metrics.thirdparty.batch.transmitter.BatchTransmitter
    public synchronized void transmitBatches(boolean z2) {
        try {
            if (z2) {
                try {
                    log.verbose("transmitBatches", "Enabling broadcast result for next run.", new Object[0]);
                    this.mQueuePusher.enableBroadcastResultForNextRun();
                } catch (RejectedExecutionException e2) {
                    log.error("transmitBatches", "Unexpected rejected execution exception while executing QueuePusher", e2);
                }
            }
            this.mThreadPoolExecutor.execute(this.mQueuePusher);
        } catch (Throwable th) {
            throw th;
        }
    }
}
