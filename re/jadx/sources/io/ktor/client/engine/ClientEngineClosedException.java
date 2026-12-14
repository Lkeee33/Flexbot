package io.ktor.client.engine;

import kotlin.Metadata;

/* JADX INFO: compiled from: HttpClientEngineBase.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/engine/ClientEngineClosedException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "ktor-client-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ClientEngineClosedException extends IllegalStateException {
    public ClientEngineClosedException() {
        this(0);
    }

    public ClientEngineClosedException(int i2) {
        super("Client already closed");
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return null;
    }
}
