package com.amazonaws.http;

/* JADX INFO: loaded from: classes18.dex */
public interface HttpResponseHandler<T> {
    T handle(HttpResponse httpResponse) throws Exception;

    boolean needsConnectionLeftOpen();
}
