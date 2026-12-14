package okhttp3.mockwebserver;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.internal.http2.Settings;

/* JADX INFO: compiled from: MockResponse.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lokhttp3/mockwebserver/MockResponse;", "", "<init>", "()V", "Companion", "mockwebserver"}, k = 1, mv = {1, 4, 0})
public final class MockResponse implements Cloneable {
    private static final String CHUNKED_BODY_HEADER = "Transfer-encoding: chunked";
    public List<Object> promises;
    public String status = "";
    public Headers.Builder headersBuilder = new Headers.Builder();

    public MockResponse() {
        new Headers.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SocketPolicy socketPolicy = SocketPolicy.SHUTDOWN_SERVER_AFTER_RESPONSE;
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        this.promises = new ArrayList();
        new Settings();
        setResponseCode(200);
        setHeader(0L);
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        if (objClone == null) {
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.mockwebserver.MockResponse");
        }
        MockResponse mockResponse = (MockResponse) objClone;
        mockResponse.headersBuilder = this.headersBuilder.build().newBuilder();
        mockResponse.promises = CollectionsKt___CollectionsKt.toMutableList((Collection) this.promises);
        return mockResponse;
    }

    public final void setHeader(Long value) {
        Intrinsics.checkNotNullParameter("Content-Length", "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter("Content-Length", "name");
        this.headersBuilder.removeAll("Content-Length");
        Intrinsics.checkNotNullParameter("Content-Length", "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.headersBuilder.add("Content-Length", value.toString());
    }

    public final void setResponseCode(int i2) {
        String str;
        if (100 <= i2 && 199 >= i2) {
            str = "Informational";
        } else if (200 <= i2 && 299 >= i2) {
            str = "OK";
        } else if (300 <= i2 && 399 >= i2) {
            str = "Redirection";
        } else if (400 <= i2 && 499 >= i2) {
            str = "Client Error";
        } else {
            str = (500 <= i2 && 599 >= i2) ? "Server Error" : "Mock Response";
        }
        this.status = "HTTP/1.1 " + i2 + ' ' + str;
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public final String getStatus() {
        return this.status;
    }
}
