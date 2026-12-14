package com.apollographql.apollo3.api.http;

import okio.BufferedSink;

/* JADX INFO: compiled from: Http.kt */
/* JADX INFO: loaded from: classes26.dex */
public interface HttpBody {
    long getContentLength();

    String getContentType();

    void writeTo(BufferedSink bufferedSink);
}
