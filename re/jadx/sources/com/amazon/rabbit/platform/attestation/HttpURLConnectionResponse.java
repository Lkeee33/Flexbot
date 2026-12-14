package com.amazon.rabbit.platform.attestation;

import com.amazon.mobile.attestation.HttpResponse;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HTTPUrlConnectionSigner.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n0\bH\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/platform/attestation/HttpURLConnectionResponse;", "Lcom/amazon/rabbit/platform/attestation/HttpURLConnectionMessage;", "Lcom/amazon/mobile/attestation/HttpResponse;", "Ljava/net/HttpURLConnection;", "connection", "<init>", "(Ljava/net/HttpURLConnection;)V", "headers", "", "", "", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HttpURLConnectionResponse extends HttpURLConnectionMessage implements HttpResponse<HttpURLConnection> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpURLConnectionResponse(HttpURLConnection connection) {
        super(connection);
        Intrinsics.checkNotNullParameter(connection, "connection");
    }

    @Override // com.amazon.mobile.attestation.HttpResponse
    public /* bridge */ /* synthetic */ HttpURLConnection delegate() {
        return getConnection();
    }

    @Override // com.amazon.rabbit.platform.attestation.HttpURLConnectionMessage, com.amazon.http.security.HttpMessage
    public Map<String, List<String>> headers() {
        Map<String, List<String>> headerFields = getConnection().getHeaderFields();
        Intrinsics.checkNotNullExpressionValue(headerFields, "getHeaderFields(...)");
        return headerFields;
    }
}
