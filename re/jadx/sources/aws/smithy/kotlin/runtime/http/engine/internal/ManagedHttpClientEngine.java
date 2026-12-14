package aws.smithy.kotlin.runtime.http.engine.internal;

import aws.smithy.kotlin.runtime.http.HttpCall;
import aws.smithy.kotlin.runtime.http.engine.CloseableHttpClientEngine;
import aws.smithy.kotlin.runtime.http.engine.HttpClientEngineConfig;
import aws.smithy.kotlin.runtime.http.request.HttpRequest;
import aws.smithy.kotlin.runtime.io.SdkManagedCloseable;
import aws.smithy.kotlin.runtime.operation.ExecutionContext;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManagedHttpClientEngine.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ManagedHttpClientEngine extends SdkManagedCloseable implements CloseableHttpClientEngine {
    public final CloseableHttpClientEngine delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManagedHttpClientEngine(CloseableHttpClientEngine delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.delegate.close();
    }

    @Override // aws.smithy.kotlin.runtime.http.engine.HttpClientEngine
    public final HttpClientEngineConfig getConfig() {
        return this.delegate.getConfig();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.delegate.getCoroutineContext();
    }

    @Override // aws.smithy.kotlin.runtime.http.engine.HttpClientEngine
    public final Object roundTrip(ExecutionContext executionContext, HttpRequest httpRequest, Continuation<? super HttpCall> continuation) {
        return this.delegate.roundTrip(executionContext, httpRequest, continuation);
    }
}
