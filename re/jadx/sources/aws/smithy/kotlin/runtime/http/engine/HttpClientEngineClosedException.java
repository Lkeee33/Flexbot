package aws.smithy.kotlin.runtime.http.engine;

import aws.smithy.kotlin.runtime.ClientException;
import kotlin.Metadata;

/* JADX INFO: compiled from: HttpClientEngine.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Laws/smithy/kotlin/runtime/http/engine/HttpClientEngineClosedException;", "Laws/smithy/kotlin/runtime/ClientException;", "http-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HttpClientEngineClosedException extends ClientException {
    public HttpClientEngineClosedException() {
        this(null);
    }

    public HttpClientEngineClosedException(Object obj) {
        super("HttpClientEngine already closed");
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return null;
    }
}
