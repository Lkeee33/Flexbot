package com.amazonaws;

import com.amazonaws.http.HttpResponse;

/* JADX INFO: loaded from: classes18.dex */
public final class Response<T> {
    private final HttpResponse httpResponse;
    private final T response;

    public Response(T t2, HttpResponse httpResponse) {
        this.response = t2;
        this.httpResponse = httpResponse;
    }

    public T getAwsResponse() {
        return this.response;
    }

    public HttpResponse getHttpResponse() {
        return this.httpResponse;
    }
}
