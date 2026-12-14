package com.amazonaws.mobileconnectors.kinesis.kinesisrecorder;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.StringUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public abstract class AbstractKinesisRecorder {
    private static final Log LOGGER = LogFactory.getLog((Class<?>) AbstractKinesisRecorder.class);
    private static final int MAX_BATCH_RECORDS_SIZE_BYTES = 524288;
    private static final int MAX_RECORDS_PER_BATCH = 128;
    private static final int MAX_RETRY_COUNT = 3;
    protected KinesisRecorderConfig config;
    protected FileRecordStore recordStore;

    public AbstractKinesisRecorder(FileRecordStore fileRecordStore, KinesisRecorderConfig kinesisRecorderConfig) {
        if (fileRecordStore == null) {
            throw new IllegalArgumentException("Record store can't be null");
        }
        this.recordStore = fileRecordStore;
        this.config = kinesisRecorderConfig;
    }

    public synchronized void deleteAllRecords() {
        try {
            this.recordStore.iterator().removeAllRecords();
        } catch (IOException e2) {
            throw new AmazonClientException("Error deleting events", e2);
        }
    }

    public long getDiskByteLimit() {
        return this.config.getMaxStorageSize();
    }

    public long getDiskBytesUsed() {
        return this.recordStore.getFileSize();
    }

    public KinesisRecorderConfig getKinesisRecorderConfig() {
        return this.config;
    }

    public abstract RecordSender getRecordSender();

    public String nextBatch(FileRecordStore.RecordIterator recordIterator, List<byte[]> list, int i2, int i3) {
        list.clear();
        FileRecordParser fileRecordParser = new FileRecordParser();
        String str = null;
        int i4 = 0;
        int length = 0;
        while (recordIterator.hasNext() && i4 < i2 && length < i3) {
            String strPeek = recordIterator.peek();
            if (strPeek == null || strPeek.isEmpty()) {
                recordIterator.next();
            } else {
                try {
                    fileRecordParser.parse(strPeek);
                    if (str != null && !str.equals(fileRecordParser.streamName)) {
                        break;
                    }
                    list.add(fileRecordParser.bytes);
                    i4++;
                    length += fileRecordParser.bytes.length;
                    str = fileRecordParser.streamName;
                    recordIterator.next();
                } catch (Exception e2) {
                    LOGGER.warn("Failed to read line. Skip.", e2);
                    recordIterator.next();
                }
            }
        }
        return str;
    }

    public void saveRecord(String str, String str2) {
        saveRecord(str.getBytes(StringUtils.UTF8), str2);
    }

    public void saveRecord(byte[] bArr, String str) {
        try {
            this.recordStore.put(FileRecordParser.asString(str, bArr));
        } catch (IOException e2) {
            throw new AmazonClientException("Error saving record", e2);
        }
    }

    public synchronized void submitAllRecords() {
        String strNextBatch;
        List<byte[]> listSendBatch;
        RecordSender recordSender = getRecordSender();
        FileRecordStore.RecordIterator it = this.recordStore.iterator();
        ArrayList arrayList = new ArrayList(128);
        int i2 = 0;
        int i3 = 0;
        boolean z2 = false;
        while (it.hasNext() && i2 < 3 && (strNextBatch = nextBatch(it, arrayList, 128, 524288)) != null && !arrayList.isEmpty()) {
            try {
                try {
                    try {
                        listSendBatch = recordSender.sendBatch(strNextBatch, arrayList);
                    } catch (AmazonClientException e2) {
                        if (z2 || e2.getMessage() == null || !e2.getMessage().contains("Unable to unmarshall error response")) {
                            throw e2;
                        }
                        z2 = true;
                        listSendBatch = arrayList;
                    }
                    try {
                        int size = arrayList.size() - listSendBatch.size();
                        i3 += size;
                        it.removeReadRecords();
                        if (size == 0) {
                            i2++;
                        }
                        if (!listSendBatch.isEmpty()) {
                            Iterator<byte[]> it2 = listSendBatch.iterator();
                            while (it2.hasNext()) {
                                saveRecord(it2.next(), strNextBatch);
                            }
                        }
                    } catch (AmazonClientException e3) {
                        if (recordSender.isRecoverable(e3)) {
                            LOGGER.error("ServiceException in submit all, the values of the data inside the requests appears valid.  The request will be kept", e3);
                        } else {
                            try {
                                this.config.getDeadLetterListener().onRecordsDropped(strNextBatch, arrayList);
                            } catch (Exception e4) {
                                LOGGER.error("DeadLetterListener onRecordsDropped has thrown an exception (user code)", e4);
                            }
                            try {
                                it.removeReadRecords();
                                LOGGER.error("ServiceException in submit all, the last request is presumed to be the cause and will be dropped", e3);
                            } catch (IOException e5) {
                                throw new AmazonClientException("Failed to drop bad records.", e5);
                            }
                        }
                        throw e3;
                    }
                } catch (IOException e6) {
                    throw new AmazonClientException("Failed to remove read records", e6);
                }
            } catch (Throwable th) {
                LOGGER.debug(String.format("submitAllRecords sent %d records", Integer.valueOf(i3)));
                try {
                    it.close();
                    throw th;
                } catch (IOException e7) {
                    throw new AmazonClientException("Failed to close record file", e7);
                }
            }
        }
        LOGGER.debug(String.format("submitAllRecords sent %d records", Integer.valueOf(i3)));
        try {
            it.close();
        } catch (IOException e8) {
            throw new AmazonClientException("Failed to close record file", e8);
        }
    }
}
