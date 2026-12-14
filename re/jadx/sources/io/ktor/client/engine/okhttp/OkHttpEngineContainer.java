package io.ktor.client.engine.okhttp;

import io.ktor.client.HttpClientEngineContainer;
import kotlin.Metadata;

/* JADX INFO: compiled from: OkHttp.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttpEngineContainer;", "Lio/ktor/client/HttpClientEngineContainer;", "<init>", "()V", "ktor-client-okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OkHttpEngineContainer implements HttpClientEngineContainer {
    public final OkHttp factory = OkHttp.INSTANCE;

    @Override // io.ktor.client.HttpClientEngineContainer
    public final OkHttp getFactory() {
        return this.factory;
    }

    public final String toString() {
        return "OkHttp";
    }
}
