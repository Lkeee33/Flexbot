package com.apollographql.apollo3.api.http;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Http.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class HttpRequest {
    public final HttpBody body;
    public final List<HttpHeader> headers;
    public final HttpMethod method;
    public final String url;

    /* JADX INFO: compiled from: Http.kt */
    public static final class Builder {
        public HttpBody body;
        public final ArrayList headers;
        public final HttpMethod method;
        public final String url;

        public Builder(HttpMethod method, String url) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(url, "url");
            this.method = method;
            this.url = url;
            this.headers = new ArrayList();
        }
    }

    public HttpRequest(HttpMethod httpMethod, String str, ArrayList arrayList, HttpBody httpBody) {
        this.method = httpMethod;
        this.url = str;
        this.headers = arrayList;
        this.body = httpBody;
    }

    public static Builder newBuilder$default(HttpRequest httpRequest, HttpMethod method, String url, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            method = httpRequest.method;
        }
        if ((i2 & 2) != 0) {
            url = httpRequest.url;
        }
        httpRequest.getClass();
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Builder builder = new Builder(method, url);
        HttpBody body = httpRequest.body;
        if (body != null) {
            Intrinsics.checkNotNullParameter(body, "body");
            builder.body = body;
        }
        List<HttpHeader> headers = httpRequest.headers;
        Intrinsics.checkNotNullParameter(headers, "headers");
        builder.headers.addAll(headers);
        return builder;
    }
}
