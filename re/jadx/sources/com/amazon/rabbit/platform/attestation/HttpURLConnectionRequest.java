package com.amazon.rabbit.platform.attestation;

import com.amazon.mobile.attestation.HttpRequest;
import com.amazon.mobile.attestation.HttpRequestBuilder;
import java.net.HttpURLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HTTPUrlConnectionSigner.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/platform/attestation/HttpURLConnectionRequest;", "Lcom/amazon/rabbit/platform/attestation/HttpURLConnectionMessage;", "Lcom/amazon/mobile/attestation/HttpRequest;", "Ljava/net/HttpURLConnection;", "connection", "<init>", "(Ljava/net/HttpURLConnection;)V", "builder", "Lcom/amazon/mobile/attestation/HttpRequestBuilder;", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HttpURLConnectionRequest extends HttpURLConnectionMessage implements HttpRequest<HttpURLConnection> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpURLConnectionRequest(HttpURLConnection connection) {
        super(connection);
        Intrinsics.checkNotNullParameter(connection, "connection");
    }

    @Override // com.amazon.mobile.attestation.HttpRequest
    public HttpRequestBuilder<HttpURLConnection> builder() {
        return new HttpRequestBuilder<HttpURLConnection>() { // from class: com.amazon.rabbit.platform.attestation.HttpURLConnectionRequest.builder.1
            @Override // com.amazon.mobile.attestation.HttpRequestBuilder
            public HttpURLConnection build() {
                return HttpURLConnectionRequest.this.getConnection();
            }

            @Override // com.amazon.mobile.attestation.HttpRequestBuilder
            public HttpRequestBuilder<HttpURLConnection> setHeader(String name, String value) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(value, "value");
                HttpURLConnectionRequest.this.getConnection().setRequestProperty(name, value);
                return this;
            }
        };
    }

    @Override // com.amazon.mobile.attestation.HttpRequest
    public /* bridge */ /* synthetic */ HttpURLConnection delegate() {
        return getConnection();
    }
}
