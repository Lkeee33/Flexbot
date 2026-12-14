package com.squareup.okhttp;

import androidx.core.app.NotificationCompat;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.squareup.okhttp.internal.http.HttpEngine;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import org.apache.http.protocol.HTTP;

/* JADX INFO: loaded from: classes19.dex */
public final class Call {
    public final OkHttpClient client;
    public HttpEngine engine;
    public boolean executed;
    public final Request originalRequest;

    public Call(OkHttpClient okHttpClient, Request request) {
        this.client = okHttpClient.copyWithDefaults();
        this.originalRequest = request;
    }

    public static String access$200(Call call) {
        call.getClass();
        try {
            return "call to " + new URL(call.originalRequest.url(), "/...").toString();
        } catch (MalformedURLException unused) {
            return NotificationCompat.CATEGORY_CALL;
        }
    }

    public final Response getResponseWithInterceptorChain(boolean z2) throws IOException {
        int i2 = 0;
        if (this.client.interceptors.size() > 0) {
            return ((Interceptor) this.client.interceptors.get(0)).intercept();
        }
        Request requestBuild = this.originalRequest;
        RequestBody requestBody = requestBuild.body;
        if (requestBody != null) {
            Request.Builder builderNewBuilder = requestBuild.newBuilder();
            MediaType mediaTypeContentType = requestBody.contentType();
            if (mediaTypeContentType != null) {
                builderNewBuilder.header("Content-Type", mediaTypeContentType.mediaType);
            }
            long jContentLength = requestBody.contentLength();
            if (jContentLength != -1) {
                builderNewBuilder.header("Content-Length", Long.toString(jContentLength));
                builderNewBuilder.removeHeader(HTTP.TRANSFER_ENCODING);
            } else {
                builderNewBuilder.header(HTTP.TRANSFER_ENCODING, HTTP.CHUNK_CODING);
                builderNewBuilder.removeHeader("Content-Length");
            }
            requestBuild = builderNewBuilder.build();
        }
        this.engine = new HttpEngine(this.client, requestBuild, false, false, z2, null, null, null, null);
        while (true) {
            try {
                this.engine.sendRequest();
                this.engine.readResponse();
                Response response = this.engine.getResponse();
                Request requestFollowUpRequest = this.engine.followUpRequest();
                if (requestFollowUpRequest == null) {
                    if (!z2) {
                        this.engine.releaseConnection();
                    }
                    return response;
                }
                i2++;
                if (i2 > 20) {
                    throw new ProtocolException(j$a$$ExternalSyntheticOutline1.m(i2, "Too many follow-up requests: "));
                }
                if (!this.engine.sameConnection(requestFollowUpRequest.url())) {
                    this.engine.releaseConnection();
                }
                this.engine = new HttpEngine(this.client, requestFollowUpRequest, false, false, z2, this.engine.close(), null, null, response);
            } catch (IOException e2) {
                HttpEngine httpEngineRecover = this.engine.recover(e2, null);
                if (httpEngineRecover == null) {
                    throw e2;
                }
                this.engine = httpEngineRecover;
            }
        }
    }
}
