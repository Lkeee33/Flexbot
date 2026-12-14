package com.amazon.client.metrics.thirdparty.batch.queue;

import a.G$$ExternalSyntheticOutline0;
import androidx.collection.SieveCacheKt;
import com.amazon.client.metrics.thirdparty.PeriodicMetricReporter;
import com.amazon.client.metrics.thirdparty.configuration.BatchPipelineConfiguration;
import com.amazon.dp.logger.DPLogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes23.dex */
public class NonVolatileBoundedByteArrayQueue extends BoundedByteArrayQueue {
    private static final String METRIC_NAME_ADD_BATCHES_IO_FAILURE = "addBatchesIOFailure";
    private static final String METRIC_NAME_REMOVE_BATCHES_IO_FAILURE = "removeBatchesIOFailure";
    private static final DPLogger log = new DPLogger("Metrics:NonVolatileBoundedByteArrayQueue");
    private final File mDirOfBatchFiles;
    private final Deque<String> mFileNameQueue;

    public NonVolatileBoundedByteArrayQueue(BatchPipelineConfiguration batchPipelineConfiguration, PeriodicMetricReporter periodicMetricReporter, File file) throws IOException, IllegalArgumentException {
        super(batchPipelineConfiguration, periodicMetricReporter);
        this.mFileNameQueue = new LinkedList();
        if (batchPipelineConfiguration.getMaxBatchQueueEntries() <= 0) {
            this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("queue.capacityError", 1.0d);
            throw new IllegalArgumentException("Capacity of queue must be greater than 0 entry");
        }
        if (file == null || !file.isDirectory()) {
            this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("queue.dirError", 1.0d);
            throw new IllegalArgumentException("dirOfBatchFiles must not be null and should be a valid directory.");
        }
        this.mDirOfBatchFiles = file;
        readPersistedData();
        trimQueueToFit();
    }

    private String getAbsolutePath(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mDirOfBatchFiles.getAbsolutePath());
        return G$$ExternalSyntheticOutline0.m(sb, File.separator, str);
    }

    private void readPersistedData() {
        File[] fileArrListFiles = this.mDirOfBatchFiles.listFiles();
        Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.amazon.client.metrics.thirdparty.batch.queue.NonVolatileBoundedByteArrayQueue.1
            @Override // java.util.Comparator
            public int compare(File file, File file2) {
                Long lValueOf;
                long jValueOf = 0L;
                try {
                    lValueOf = Long.valueOf(file.getName());
                } catch (NumberFormatException unused) {
                    NonVolatileBoundedByteArrayQueue.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("queueRead.NumberFormatException", 1.0d);
                    NonVolatileBoundedByteArrayQueue.log.error("readPersistedData", "Unsupported file name format: " + file.getName(), new Object[0]);
                    lValueOf = jValueOf;
                }
                try {
                    jValueOf = Long.valueOf(file2.getName());
                } catch (NumberFormatException unused2) {
                    NonVolatileBoundedByteArrayQueue.this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("queueRead.NumberFormatException", 1.0d);
                    NonVolatileBoundedByteArrayQueue.log.error("readPersistedData", "Unsupported file name format: " + file2.getName(), new Object[0]);
                }
                return lValueOf.compareTo(jValueOf);
            }
        });
        int length = fileArrListFiles.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.mBytesUsed = fileArrListFiles[i2].length() + this.mBytesUsed;
            this.mFileNameQueue.add(fileArrListFiles[i2].getName());
            this.mNumEntries++;
        }
    }

    private void trimQueueToFit() throws IOException {
        while (true) {
            if (this.mBytesUsed <= this.mBatchPipelineConfiguration.getMaxBatchQueueCapacityBytes() && this.mNumEntries <= this.mBatchPipelineConfiguration.getMaxBatchQueueEntries()) {
                return;
            }
            log.debug("trimQueueToFit", "Queue is full. Dropping an element", new Object[0]);
            this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("droppedBatches", 1.0d);
            String strPoll = this.mFileNameQueue.poll();
            if (strPoll == null) {
                this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("queueSizeError", 1.0d);
                throw new IllegalArgumentException("All items removed and the queue is still full.");
            }
            File file = new File(getAbsolutePath(strPoll));
            this.mBytesUsed -= file.length();
            file.delete();
            this.mNumEntries--;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0074  */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0033: MOVE (r1 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:8:0x0033 */
    private String writeBatchToFile(SerializedBatch serializedBatch) throws Throwable {
        IOException e2;
        FileOutputStream fileOutputStream;
        this.mBytesUsed = serializedBatch.getLength() + this.mBytesUsed;
        this.mNumEntries++;
        trimQueueToFit();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                String strValueOf = String.valueOf(serializedBatch.getTimestamp());
                FileOutputStream fileOutputStream3 = new FileOutputStream(getAbsolutePath(strValueOf));
                try {
                    fileOutputStream3.write(serializedBatch.getSerializedBytes());
                    fileOutputStream3.close();
                    return strValueOf;
                } catch (IOException e3) {
                    e2 = e3;
                    this.mBytesUsed -= serializedBatch.getLength();
                    this.mNumEntries--;
                    this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(METRIC_NAME_ADD_BATCHES_IO_FAILURE, 1.0d);
                    log.error("add", "Unable to persist the serializedObject to internal Storage." + e2.getMessage(), new Object[0]);
                    throw e2;
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                throw th;
            }
        } catch (IOException e4) {
            e2 = e4;
        } catch (Throwable th2) {
            th = th2;
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            throw th;
        }
    }

    @Override // com.amazon.client.metrics.thirdparty.batch.queue.ByteArrayQueue
    public synchronized void add(SerializedBatch serializedBatch, boolean z2) throws IOException, IllegalArgumentException {
        validateInput(serializedBatch);
        this.mFileNameQueue.add(writeBatchToFile(serializedBatch));
        if (z2) {
            notifyListeners();
        }
    }

    @Override // com.amazon.client.metrics.thirdparty.batch.queue.ByteArrayQueue
    public synchronized void addFirst(SerializedBatch serializedBatch, boolean z2) throws IOException {
        try {
            validateInput(serializedBatch);
            String strWriteBatchToFile = writeBatchToFile(serializedBatch);
            if (strWriteBatchToFile != null) {
                this.mFileNameQueue.addFirst(strWriteBatchToFile);
            }
            if (z2) {
                notifyListeners();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.amazon.client.metrics.thirdparty.batch.queue.ByteArrayQueue
    public void persistBatches() {
    }

    @Override // com.amazon.client.metrics.thirdparty.batch.queue.BoundedByteArrayQueue
    public synchronized void purgeExpiredBatches() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mBatchPipelineConfiguration.getExpiryTimeMillis();
        long j2 = this.mNumEntries;
        while (this.mFileNameQueue.peek() != null && Long.parseLong(this.mFileNameQueue.peek()) < jCurrentTimeMillis) {
            try {
                remove();
                this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("expiredBatches", 1.0d);
            } catch (IOException e2) {
                this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(METRIC_NAME_REMOVE_BATCHES_IO_FAILURE, 1.0d);
                log.error("purgeExpiredBatches", "Unabled to purge batch." + e2.getMessage(), new Object[0]);
            }
        }
        log.debug("purgeExpiredBatches", "Number of batches purged: ", Long.valueOf(j2 - this.mNumEntries));
    }

    @Override // com.amazon.client.metrics.thirdparty.batch.queue.ByteArrayQueue
    public synchronized SerializedBatch remove() throws IOException {
        String strPoll = this.mFileNameQueue.poll();
        FileInputStream fileInputStream = null;
        if (strPoll == null) {
            return null;
        }
        try {
            try {
                File file = new File(getAbsolutePath(strPoll));
                long length = file.length();
                if (length > SieveCacheKt.NodeLinkMask) {
                    log.error("remove", "size of metrics batch file should not be greater than Integer.MAX_VALUE", "file size", Long.valueOf(length));
                    this.mPeriodicMetricReporter.getMetricEvent().incrementCounter("removeBatchMAXLengthError", 1.0d);
                    throw new IOException("Size of metrics batch file greater than Integer.MAX_VALUE");
                }
                byte[] bArr = new byte[(int) length];
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    fileInputStream2.read(bArr);
                    this.mBytesUsed -= file.length();
                    file.delete();
                    this.mNumEntries--;
                    SerializedBatch serializedBatch = new SerializedBatch(bArr, Long.parseLong(strPoll));
                    fileInputStream2.close();
                    return serializedBatch;
                } catch (IOException e2) {
                    e = e2;
                    this.mPeriodicMetricReporter.getMetricEvent().incrementCounter(METRIC_NAME_REMOVE_BATCHES_IO_FAILURE, 1.0d);
                    log.error("remove", "Unable to delete the file." + e.getMessage(), new Object[0]);
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
