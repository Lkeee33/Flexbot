package com.amazon.rabbit.platform.attestation;

import com.amazon.http.security.HttpMessage;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HTTPUrlConnectionSigner.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0007\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\u0003J\u001a\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\nH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/platform/attestation/HttpURLConnectionMessage;", "Lcom/amazon/http/security/HttpMessage;", "connection", "Ljava/net/HttpURLConnection;", "<init>", "(Ljava/net/HttpURLConnection;)V", "getConnection", "()Ljava/net/HttpURLConnection;", "delegate", "headers", "", "", "", "method", RabbitGeoStudioLaunchContext.PARAM_PATH, "query", "scheme", "authority", "targetUri", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class HttpURLConnectionMessage implements HttpMessage {
    private final HttpURLConnection connection;

    public HttpURLConnectionMessage(HttpURLConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.connection = connection;
    }

    @Override // com.amazon.http.security.HttpMessage
    public String authority() {
        String authority = this.connection.getURL().getAuthority();
        Intrinsics.checkNotNullExpressionValue(authority, "getAuthority(...)");
        return authority;
    }

    /* JADX INFO: renamed from: delegate, reason: from getter */
    public final HttpURLConnection getConnection() {
        return this.connection;
    }

    public final HttpURLConnection getConnection() {
        return this.connection;
    }

    @Override // com.amazon.http.security.HttpMessage
    public Map<String, List<String>> headers() {
        Map<String, List<String>> requestProperties = this.connection.getRequestProperties();
        Intrinsics.checkNotNullExpressionValue(requestProperties, "getRequestProperties(...)");
        return requestProperties;
    }

    @Override // com.amazon.http.security.HttpMessage
    public String method() {
        String requestMethod = this.connection.getRequestMethod();
        Intrinsics.checkNotNullExpressionValue(requestMethod, "getRequestMethod(...)");
        return requestMethod;
    }

    @Override // com.amazon.http.security.HttpMessage
    public String path() {
        String path = this.connection.getURL().getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    @Override // com.amazon.http.security.HttpMessage
    public String query() {
        String query = this.connection.getURL().getQuery();
        Intrinsics.checkNotNullExpressionValue(query, "getQuery(...)");
        return query;
    }

    @Override // com.amazon.http.security.HttpMessage
    public String scheme() {
        String protocol = this.connection.getURL().getProtocol();
        Intrinsics.checkNotNullExpressionValue(protocol, "getProtocol(...)");
        return protocol;
    }

    @Override // com.amazon.http.security.HttpMessage
    public String targetUri() {
        String string = this.connection.getURL().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
