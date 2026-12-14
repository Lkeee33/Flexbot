package com.amazon.switchyard.logging;

/* JADX INFO: loaded from: classes18.dex */
public interface CloudLogUploader {
    int postLogs(LogHeader.Header header, String str) throws Exception;
}
