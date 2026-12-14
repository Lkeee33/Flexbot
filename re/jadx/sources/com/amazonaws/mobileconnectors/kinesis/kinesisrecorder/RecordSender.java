package com.amazonaws.mobileconnectors.kinesis.kinesisrecorder;

import com.amazonaws.AmazonClientException;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
interface RecordSender {
    boolean isRecoverable(AmazonClientException amazonClientException);

    List<byte[]> sendBatch(String str, List<byte[]> list);
}
