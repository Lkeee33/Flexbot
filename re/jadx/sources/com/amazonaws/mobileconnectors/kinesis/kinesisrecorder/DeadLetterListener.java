package com.amazonaws.mobileconnectors.kinesis.kinesisrecorder;

import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public interface DeadLetterListener {
    void onRecordsDropped(String str, List<byte[]> list);
}
