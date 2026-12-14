package io.swagger.client.infrastructure;

import a.c$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestConfig.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class RequestConfig {
    public final Map<String, String> headers;
    public final RequestMethod method;
    public final String path;
    public final Map<String, List<String>> query;

    /* JADX WARN: Multi-variable type inference failed */
    public RequestConfig(RequestMethod method, String path, Map<String, String> headers, Map<String, ? extends List<String>> query) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(query, "query");
        this.method = method;
        this.path = path;
        this.headers = headers;
        this.query = query;
    }

    public static RequestConfig copy$default(RequestConfig requestConfig, RequestMethod method, String path, Map headers, Map query, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            method = requestConfig.method;
        }
        if ((i2 & 2) != 0) {
            path = requestConfig.path;
        }
        if ((i2 & 4) != 0) {
            headers = requestConfig.headers;
        }
        if ((i2 & 8) != 0) {
            query = requestConfig.query;
        }
        requestConfig.getClass();
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(query, "query");
        return new RequestConfig(method, path, headers, query);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestConfig)) {
            return false;
        }
        RequestConfig requestConfig = (RequestConfig) obj;
        return this.method == requestConfig.method && Intrinsics.areEqual(this.path, requestConfig.path) && Intrinsics.areEqual(this.headers, requestConfig.headers) && Intrinsics.areEqual(this.query, requestConfig.query);
    }

    public final int hashCode() {
        return this.query.hashCode() + DoubleList$$ExternalSyntheticOutline0.m(this.headers, c$$ExternalSyntheticOutline0.m(this.method.hashCode() * 31, 31, this.path), 31);
    }

    public final String toString() {
        return "RequestConfig(method=" + this.method + ", path=" + this.path + ", headers=" + this.headers + ", query=" + this.query + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
