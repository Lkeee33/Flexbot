package com.apollographql.apollo3.api;

/* JADX INFO: compiled from: Upload.kt */
/* JADX INFO: loaded from: classes26.dex */
public interface Upload {
    long getContentLength();

    String getContentType();

    String getFileName();

    void writeTo();
}
