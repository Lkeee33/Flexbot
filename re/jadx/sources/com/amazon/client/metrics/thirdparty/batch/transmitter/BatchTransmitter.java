package com.amazon.client.metrics.thirdparty.batch.transmitter;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.client.metrics.thirdparty.PeriodicMetricReporter;
import com.amazon.client.metrics.thirdparty.batch.queue.ByteArrayQueue;
import com.amazon.client.metrics.thirdparty.batch.queue.SerializedBatch;
import com.amazon.client.metrics.thirdparty.transport.MetricsTransport;
import com.amazon.client.metrics.thirdparty.transport.UploadResult;
import com.amazon.dp.logger.DPLogger;
import java.io.IOException;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes23.dex */
public abstract class BatchTransmitter {
    private static final String DAILY_UPLOAD_KEY = "lastUploadDay";
    private static final String MONTHLY_UPLOAD_KEY = "lastUploadMonth";
    private static final String WEEKLY_UPLOAD_KEY = "lastUploadWeek";
    private static final DPLogger log = new DPLogger("Metrics:BatchTransmitter");
    protected final ByteArrayQueue mByteArrayQueue;
    private Context mContext;
    protected final MetricsTransport mMetricsTransport;
    final PeriodicMetricReporter mPeriodicMetricReporter;
    protected final QueuePusher mQueuePusher;

    public class QueuePusher implements Runnable {
        private boolean mBroadcastResultForCurrentRun;
        private final UploadResultBroadcaster mUploadResultBroadcaster;
        private final AtomicBoolean mIsActive = new AtomicBoolean(true);
        private final AtomicBoolean mEnableBroadcastResultForNextRun = new AtomicBoolean(false);

        public QueuePusher(UploadResultBroadcaster uploadResultBroadcaster) {
            this.mUploadResultBroadcaster = uploadResultBroadcaster;
        }

        private Throwable getExceptionRootCause(Exception exc) {
            Throwable th = exc;
            if (exc == null) {
                return null;
            }
            while (true) {
                Throwable cause = th.getCause();
                if (cause == null || th == cause) {
                    break;
                }
                th = cause;
            }
            return th;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0046 A[Catch: all -> 0x0037, IOException -> 0x003a, TRY_ENTER, TryCatch #0 {IOException -> 0x003a, blocks: (B:5:0x0013, B:7:0x0019, B:8:0x0021, B:11:0x0026, B:13:0x002d, B:23:0x0046, B:25:0x006d, B:26:0x0072, B:28:0x0078, B:29:0x0082, B:32:0x008d, B:34:0x00b6, B:36:0x00bd), top: B:46:0x0013, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x006d A[Catch: all -> 0x0037, IOException -> 0x003a, TryCatch #0 {IOException -> 0x003a, blocks: (B:5:0x0013, B:7:0x0019, B:8:0x0021, B:11:0x0026, B:13:0x002d, B:23:0x0046, B:25:0x006d, B:26:0x0072, B:28:0x0078, B:29:0x0082, B:32:0x008d, B:34:0x00b6, B:36:0x00bd), top: B:46:0x0013, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0078 A[Catch: all -> 0x0037, IOException -> 0x003a, LOOP:1: B:26:0x0072->B:28:0x0078, LOOP_END, TryCatch #0 {IOException -> 0x003a, blocks: (B:5:0x0013, B:7:0x0019, B:8:0x0021, B:11:0x0026, B:13:0x002d, B:23:0x0046, B:25:0x006d, B:26:0x0072, B:28:0x0078, B:29:0x0082, B:32:0x008d, B:34:0x00b6, B:36:0x00bd), top: B:46:0x0013, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x008d A[Catch: all -> 0x0037, IOException -> 0x003a, TRY_ENTER, TryCatch #0 {IOException -> 0x003a, blocks: (B:5:0x0013, B:7:0x0019, B:8:0x0021, B:11:0x0026, B:13:0x002d, B:23:0x0046, B:25:0x006d, B:26:0x0072, B:28:0x0078, B:29:0x0082, B:32:0x008d, B:34:0x00b6, B:36:0x00bd), top: B:46:0x0013, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00b6 A[Catch: all -> 0x0037, IOException -> 0x003a, TryCatch #0 {IOException -> 0x003a, blocks: (B:5:0x0013, B:7:0x0019, B:8:0x0021, B:11:0x0026, B:13:0x002d, B:23:0x0046, B:25:0x006d, B:26:0x0072, B:28:0x0078, B:29:0x0082, B:32:0x008d, B:34:0x00b6, B:36:0x00bd), top: B:46:0x0013, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00bd A[Catch: all -> 0x0037, IOException -> 0x003a, TRY_LEAVE, TryCatch #0 {IOException -> 0x003a, blocks: (B:5:0x0013, B:7:0x0019, B:8:0x0021, B:11:0x0026, B:13:0x002d, B:23:0x0046, B:25:0x006d, B:26:0x0072, B:28:0x0078, B:29:0x0082, B:32:0x008d, B:34:0x00b6, B:36:0x00bd), top: B:46:0x0013, outer: #1 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:23:0x0046, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:32:0x008d, please report this as an issue */
        private boolean sendBatches(ByteArrayQueue byteArrayQueue) {
            String queueName = byteArrayQueue.getQueueName();
            LinkedList linkedList = new LinkedList();
            boolean z2 = false;
            boolean z3 = false;
            int i2 = 0;
            while (!z2) {
                try {
                    try {
                        SerializedBatch serializedBatchRemove = byteArrayQueue.remove();
                        if (serializedBatchRemove == null) {
                            if (z3) {
                                BatchTransmitter.log.info("QueuePusher.sendBatches", "Drained batch queue.", "Number of " + queueName + " queue batches sent", Integer.valueOf(i2));
                                if (this.mBroadcastResultForCurrentRun) {
                                    this.mUploadResultBroadcaster.broadcastResult(1, i2, queueName);
                                }
                                if (i2 > 0) {
                                    updateActiveUploadStats();
                                }
                                BatchTransmitter.this.mMetricsTransport.close();
                                return true;
                            }
                            BatchTransmitter.log.info("QueuePusher.sendBatches", "Partial number of " + queueName + " queue batches sent", Integer.valueOf(i2));
                            if (this.mBroadcastResultForCurrentRun) {
                                this.mUploadResultBroadcaster.broadcastResult(-1, i2, queueName);
                            }
                            while (!linkedList.isEmpty()) {
                                byteArrayQueue.addFirst((SerializedBatch) linkedList.pop(), false);
                            }
                            byteArrayQueue.persistBatches();
                            BatchTransmitter.this.mMetricsTransport.close();
                            return false;
                        }
                        UploadResult uploadResultTransmitBatch = transmitBatch(serializedBatchRemove);
                        switch (uploadResultTransmitBatch.getUploadStatus()) {
                            case 1:
                                i2++;
                                continue;
                            case 2:
                            case 6:
                            case 10:
                                break;
                            case 3:
                            case 8:
                            default:
                                continue;
                            case 4:
                            case 5:
                            case 7:
                            case 9:
                                z2 = true;
                                break;
                        }
                        linkedList.push(serializedBatchRemove);
                        if (this.mBroadcastResultForCurrentRun) {
                            this.mUploadResultBroadcaster.broadcastResult(uploadResultTransmitBatch.getUploadStatus(), 0, queueName);
                        }
                        z3 = true;
                    } catch (IOException e2) {
                        BatchTransmitter.log.error("QueuePusher.sendBatches", "Unable to send  " + queueName + " queue batches" + e2, new Object[0]);
                        if (this.mBroadcastResultForCurrentRun) {
                            this.mUploadResultBroadcaster.broadcastResult(-1, 0, queueName);
                        }
                        BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("QueuePusher.BATCH_FAILURE", 1.0d);
                        Throwable exceptionRootCause = getExceptionRootCause(e2);
                        BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("QueuePusher.BATCH_FAILURE.Exception." + exceptionRootCause.getClass().getSimpleName(), 1.0d);
                    }
                } catch (Throwable th) {
                    BatchTransmitter.this.mMetricsTransport.close();
                    throw th;
                }
            }
            if (z3) {
                BatchTransmitter.log.info("QueuePusher.sendBatches", "Drained batch queue.", "Number of " + queueName + " queue batches sent", Integer.valueOf(i2));
                if (this.mBroadcastResultForCurrentRun) {
                    this.mUploadResultBroadcaster.broadcastResult(1, i2, queueName);
                }
                if (i2 > 0) {
                    updateActiveUploadStats();
                }
                BatchTransmitter.this.mMetricsTransport.close();
                return true;
            }
            BatchTransmitter.log.info("QueuePusher.sendBatches", "Partial number of " + queueName + " queue batches sent", Integer.valueOf(i2));
            if (this.mBroadcastResultForCurrentRun) {
                this.mUploadResultBroadcaster.broadcastResult(-1, i2, queueName);
            }
            while (!linkedList.isEmpty()) {
                byteArrayQueue.addFirst((SerializedBatch) linkedList.pop(), false);
            }
            byteArrayQueue.persistBatches();
            BatchTransmitter.this.mMetricsTransport.close();
            return false;
        }

        private UploadResult transmitBatch(SerializedBatch serializedBatch) {
            UploadResult uploadResultTransmit = BatchTransmitter.this.mMetricsTransport.transmit(serializedBatch.getSerializedBytes());
            switch (uploadResultTransmit.getUploadStatus()) {
                case 1:
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.SUCCESS", 1.0d);
                    return uploadResultTransmit;
                case 2:
                    BatchTransmitter.log.warn("QueuePusher.sendBatches", "Batch transmission failed on network error, re-enqueuing batch", new Object[0]);
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.NETWORK_ERROR", 1.0d);
                    return uploadResultTransmit;
                case 3:
                    BatchTransmitter.log.error("QueuePusher.sendBatches", "Batch transmission failed on client error, discarded.", new Object[0]);
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.CLIENT_ERROR", 1.0d);
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.CLIENT_ERROR.Response." + uploadResultTransmit.getResponseCode(), 1.0d);
                    return uploadResultTransmit;
                case 4:
                    BatchTransmitter.log.warn("QueuePusher.sendBatches", "Batch transmission failed on server error, re-enqueuing batch", new Object[0]);
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.SERVER_ERROR", 1.0d);
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.SERVER_ERROR.Response." + uploadResultTransmit.getResponseCode(), 1.0d);
                    return uploadResultTransmit;
                case 5:
                    BatchTransmitter.log.warn("QueuePusher.sendBatches", "Batch transmission failed on credentials error, re-enqueuing batch.", new Object[0]);
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.CREDENTIALS_ERROR", 1.0d);
                    return uploadResultTransmit;
                case 6:
                    BatchTransmitter.log.error("QueuePusher.sendBatches", "Batch transmission failed on unknown error, re-enqueuing batch", new Object[0]);
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.UNEXPECTED_ERROR", 1.0d);
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.UNEXPECTED_ERROR.Response." + uploadResultTransmit.getResponseCode(), 1.0d);
                    return uploadResultTransmit;
                case 7:
                    BatchTransmitter.log.warn("QueuePusher.sendBatches", "Batch transmission failed due to no usable connection, re-enqueuing batch", new Object[0]);
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.NO_USABLE_CONNECTION", 1.0d);
                    return uploadResultTransmit;
                case 8:
                    BatchTransmitter.log.error("QueuePusher.sendBatches", "Batch transmission failed on empty data error, discarded.", new Object[0]);
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.EMPTY_DATA_ERROR", 1.0d);
                    return uploadResultTransmit;
                case 9:
                    BatchTransmitter.log.warn("QueuePusher.sendBatches", "Batch transmission failed on illegal state error, re-enqueuing batch", new Object[0]);
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.ILLEGAL_STATE_ERROR", 1.0d);
                    return uploadResultTransmit;
                case 10:
                    BatchTransmitter.log.error("QueuePusher.sendBatches", "Batch transmission failed on IOException, re-enqueueing batch.", new Object[0]);
                    BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.IO_ERROR", 1.0d);
                    Throwable exceptionRootCause = getExceptionRootCause(uploadResultTransmit.getExceptionThrown());
                    if (exceptionRootCause != null) {
                        BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.IO_ERROR.Exception.".concat(exceptionRootCause.getClass().getSimpleName()), 1.0d);
                        break;
                    }
                default:
                    return uploadResultTransmit;
            }
        }

        private void updateActiveUploadStats() {
            SharedPreferences sharedPreferences = BatchTransmitter.this.mContext.getSharedPreferences("ActiveUploadStats", 0);
            Calendar calendar = Calendar.getInstance();
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            int i2 = calendar.get(6);
            int i3 = calendar.get(3);
            int i4 = calendar.get(2);
            if (sharedPreferences.getInt(BatchTransmitter.DAILY_UPLOAD_KEY, -1) != i2) {
                editorEdit.putInt(BatchTransmitter.DAILY_UPLOAD_KEY, i2);
                BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.DAILY_ACTIVE_UPLOADS", 1.0d);
            }
            if (sharedPreferences.getInt(BatchTransmitter.WEEKLY_UPLOAD_KEY, -1) != i3) {
                editorEdit.putInt(BatchTransmitter.WEEKLY_UPLOAD_KEY, i3);
                BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.WEEKLY_ACTIVE_UPLOADS", 1.0d);
            }
            if (sharedPreferences.getInt(BatchTransmitter.MONTHLY_UPLOAD_KEY, -1) != i4) {
                editorEdit.putInt(BatchTransmitter.MONTHLY_UPLOAD_KEY, i4);
                BatchTransmitter.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("MetricsTransport.MONTHLY_ACTIVE_UPLOADS", 1.0d);
            }
            editorEdit.apply();
        }

        public void enableBroadcastResultForNextRun() {
            this.mEnableBroadcastResultForNextRun.set(true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.mIsActive.get()) {
                BatchTransmitter.log.verbose("QueuePusher.run", "Shutdown invoked.", new Object[0]);
                return;
            }
            this.mBroadcastResultForCurrentRun = this.mEnableBroadcastResultForNextRun.getAndSet(false);
            BatchTransmitter.log.verbose("QueuePusher.run", "Transmitting batches.", new Object[0]);
            sendBatches(BatchTransmitter.this.mByteArrayQueue);
        }

        public void shutdown() {
            this.mIsActive.set(false);
        }
    }

    public BatchTransmitter(ByteArrayQueue byteArrayQueue, MetricsTransport metricsTransport, UploadResultBroadcaster uploadResultBroadcaster, PeriodicMetricReporter periodicMetricReporter, Context context) {
        this.mByteArrayQueue = byteArrayQueue;
        this.mMetricsTransport = metricsTransport;
        this.mQueuePusher = new QueuePusher(uploadResultBroadcaster);
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        if (byteArrayQueue == null) {
            throw new IllegalArgumentException("Byte array queue cannot be null");
        }
        if (metricsTransport == null) {
            throw new IllegalArgumentException("Metrics transport instance cannot be null.");
        }
        this.mPeriodicMetricReporter = periodicMetricReporter;
        this.mContext = context;
    }

    public void shutdown() {
        this.mQueuePusher.shutdown();
        this.mByteArrayQueue.shutdown();
        this.mMetricsTransport.shutdown();
    }

    public abstract void transmitBatches(boolean z2);
}
