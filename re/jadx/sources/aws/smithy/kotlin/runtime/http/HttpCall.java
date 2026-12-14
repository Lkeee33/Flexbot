package aws.smithy.kotlin.runtime.http;

import aws.smithy.kotlin.runtime.http.request.HttpRequest;
import aws.smithy.kotlin.runtime.http.response.HttpResponse;
import aws.smithy.kotlin.runtime.io.SdkByteReadChannel;
import aws.smithy.kotlin.runtime.time.Instant;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HttpCall.kt */
/* JADX INFO: loaded from: classes22.dex */
public class HttpCall implements CoroutineScope {
    public final CoroutineContext coroutineContext;
    public final HttpRequest request;
    public final Instant requestTime;
    public final HttpResponse response;
    public final Instant responseTime;

    public HttpCall(HttpRequest request, HttpResponse response, Instant requestTime, Instant responseTime, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestTime, "requestTime");
        Intrinsics.checkNotNullParameter(responseTime, "responseTime");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.request = request;
        this.response = response;
        this.requestTime = requestTime;
        this.responseTime = responseTime;
        this.coroutineContext = coroutineContext;
    }

    public static /* synthetic */ HttpCall copy$default(HttpCall httpCall, HttpRequest httpRequest, HttpResponse httpResponse, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i2 & 1) != 0) {
            httpRequest = httpCall.request;
        }
        if ((i2 & 2) != 0) {
            httpResponse = httpCall.response;
        }
        return httpCall.copy(httpRequest, httpResponse);
    }

    public void cancelInFlight() {
        SdkByteReadChannel from;
        try {
            Result.Companion companion = Result.Companion;
            HttpBody body = this.response.getBody();
            Boolean boolValueOf = null;
            HttpBody.ChannelContent channelContent = body instanceof HttpBody.ChannelContent ? (HttpBody.ChannelContent) body : null;
            if (channelContent != null && (from = channelContent.readFrom()) != null) {
                boolValueOf = Boolean.valueOf(from.cancel());
            }
            Result.m21538constructorimpl(boolValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
    }

    public HttpCall copy(HttpRequest request, HttpResponse response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        return new HttpCall(request, response, this.requestTime, this.responseTime, this.coroutineContext);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }
}
