package com.squareup.okhttp;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import com.squareup.okhttp.internal.Platform;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.http.HttpMethod;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes19.dex */
public final class Request {
    public final RequestBody body;
    public volatile CacheControl cacheControl;
    public final Headers headers;
    public final String method;
    public final Object tag;
    public volatile URI uri;
    public volatile URL url;
    public final String urlString;

    public static class Builder {
        public RequestBody body;
        public Object tag;
        public URL url;
        public String urlString;
        public String method = "GET";
        public Headers.Builder headers = new Headers.Builder();

        public final Request build() {
            if (this.urlString != null) {
                return new Request(this);
            }
            throw new IllegalStateException("url == null");
        }

        public final void header(String str, String str2) {
            this.headers.set(str, str2);
        }

        public final void method(String str) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("method == null || method.length() == 0");
            }
            RequestBody requestBodyCreate = HttpMethod.permitsRequestBody(str) ? RequestBody.create((MediaType) null, Util.EMPTY_BYTE_ARRAY) : null;
            this.method = str;
            this.body = requestBodyCreate;
        }

        public final void removeHeader(String str) {
            this.headers.removeAll(str);
        }

        public final void url(URL url) {
            if (url == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.url = url;
            this.urlString = url.toString();
        }
    }

    public Request(Builder builder) {
        this.urlString = builder.urlString;
        this.method = builder.method;
        Headers.Builder builder2 = builder.headers;
        builder2.getClass();
        this.headers = new Headers(builder2);
        this.body = builder.body;
        this.tag = builder.tag != null ? builder.tag : this;
        this.url = builder.url;
    }

    public final Builder newBuilder() {
        Builder builder = new Builder();
        builder.urlString = this.urlString;
        builder.url = this.url;
        builder.method = this.method;
        builder.body = this.body;
        builder.tag = this.tag;
        builder.headers = this.headers.newBuilder();
        return builder;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.method);
        sb.append(", url=");
        sb.append(this.urlString);
        sb.append(", tag=");
        Object obj = this.tag;
        if (obj == this) {
            obj = null;
        }
        return MinervaWrapper$$ExternalSyntheticLambda4.m(sb, obj, AbstractJsonLexerKt.END_OBJ);
    }

    public final URI uri() throws IOException {
        try {
            URI uri = this.uri;
            if (uri != null) {
                return uri;
            }
            Platform platform = Platform.get();
            URL url = url();
            platform.getClass();
            URI uri2 = url.toURI();
            this.uri = uri2;
            return uri2;
        } catch (URISyntaxException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public final URL url() {
        try {
            URL url = this.url;
            if (url != null) {
                return url;
            }
            URL url2 = new URL(this.urlString);
            this.url = url2;
            return url2;
        } catch (MalformedURLException e2) {
            throw new RuntimeException("Malformed URL: " + this.urlString, e2);
        }
    }
}
