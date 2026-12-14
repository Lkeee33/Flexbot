package aws.smithy.kotlin.runtime.http.request;

import aws.smithy.kotlin.runtime.collections.ValuesMapKt;
import aws.smithy.kotlin.runtime.http.DeferredHeaders;
import aws.smithy.kotlin.runtime.http.DeferredHeadersBuilder;
import aws.smithy.kotlin.runtime.http.DeferredHeadersImpl;
import aws.smithy.kotlin.runtime.http.Headers;
import aws.smithy.kotlin.runtime.http.HeadersBuilder;
import aws.smithy.kotlin.runtime.http.HttpBody;
import aws.smithy.kotlin.runtime.http.HttpMethod;
import aws.smithy.kotlin.runtime.net.url.Url;
import aws.smithy.kotlin.runtime.util.CanDeepCopy;
import com.facebook.common.util.UriUtil;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpRequestBuilder.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/http/request/HttpRequestBuilder;", "Laws/smithy/kotlin/runtime/util/CanDeepCopy;", "<init>", "()V", UriUtil.HTTP_SCHEME}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HttpRequestBuilder implements CanDeepCopy<HttpRequestBuilder> {
    public HttpBody body;
    public final HeadersBuilder headers;
    public HttpMethod method;
    public final DeferredHeadersBuilder trailingHeaders;
    public final Url.Builder url;

    public HttpRequestBuilder() {
        this(HttpMethod.GET, new Url.Builder(), new HeadersBuilder(), HttpBody.Empty.INSTANCE, new DeferredHeadersBuilder());
    }

    public HttpRequestBuilder(HttpMethod httpMethod, Url.Builder builder, HeadersBuilder headersBuilder, HttpBody httpBody, DeferredHeadersBuilder deferredHeadersBuilder) {
        this.method = httpMethod;
        this.url = builder;
        this.headers = headersBuilder;
        this.body = httpBody;
        this.trailingHeaders = deferredHeadersBuilder;
    }

    public final HttpRequest build() {
        Headers headersBuild;
        DeferredHeaders deferredHeadersImpl;
        HttpMethod httpMethod = this.method;
        Url urlBuild = this.url.build();
        HeadersBuilder headersBuilder = this.headers;
        if (headersBuilder.values.isEmpty()) {
            Headers.Companion.getClass();
            headersBuild = Headers.Companion.getEmpty();
        } else {
            headersBuild = headersBuilder.build();
        }
        HttpBody httpBody = this.body;
        DeferredHeadersBuilder deferredHeadersBuilder = this.trailingHeaders;
        if (deferredHeadersBuilder.values.isEmpty()) {
            DeferredHeaders.Companion.getClass();
            deferredHeadersImpl = DeferredHeaders.Companion.getEmpty();
        } else {
            Map<String, List<T>> values = deferredHeadersBuilder.values;
            Intrinsics.checkNotNullParameter(values, "values");
            deferredHeadersImpl = new DeferredHeadersImpl(true, values);
        }
        return HttpRequestKt.HttpRequest(httpMethod, urlBuild, headersBuild, httpBody, deferredHeadersImpl);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // aws.smithy.kotlin.runtime.util.CanDeepCopy
    public final HttpRequestBuilder deepCopy() {
        HttpMethod httpMethod = this.method;
        Url.Builder builderDeepCopy = this.url.deepCopy();
        Map mapDeepCopy = ValuesMapKt.deepCopy(this.headers.values);
        HeadersBuilder headersBuilder = new HeadersBuilder();
        headersBuilder.values.putAll((Map<? extends String, ? extends List<T>>) mapDeepCopy);
        HttpBody httpBody = this.body;
        Map mapDeepCopy2 = ValuesMapKt.deepCopy(this.trailingHeaders.values);
        DeferredHeadersBuilder deferredHeadersBuilder = new DeferredHeadersBuilder();
        deferredHeadersBuilder.values.putAll((Map<? extends String, ? extends List<T>>) mapDeepCopy2);
        return new HttpRequestBuilder(httpMethod, builderDeepCopy, headersBuilder, httpBody, deferredHeadersBuilder);
    }

    public final void setMethod(HttpMethod httpMethod) {
        Intrinsics.checkNotNullParameter(httpMethod, "<set-?>");
        this.method = httpMethod;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HttpRequestBuilder(method=" + this.method + ", url=" + this.url + ", headers=" + this.headers + ", body=" + this.body + ", trailingHeaders=" + this.trailingHeaders + ')');
        return sb.toString();
    }
}
