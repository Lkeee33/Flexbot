package com.amazonaws.services.s3.internal;

import com.amazonaws.http.HttpResponse;

/* JADX INFO: loaded from: classes18.dex */
public interface HeaderHandler<T> {
    void handle(T t2, HttpResponse httpResponse);
}
