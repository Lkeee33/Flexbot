package io.ktor.http;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: URLProtocol.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class URLProtocolKt {
    public static final boolean isSecure(URLProtocol uRLProtocol) {
        Intrinsics.checkNotNullParameter(uRLProtocol, "<this>");
        return Intrinsics.areEqual(uRLProtocol.name, "https") || Intrinsics.areEqual(uRLProtocol.name, "wss");
    }

    public static final boolean isWebsocket(URLProtocol uRLProtocol) {
        Intrinsics.checkNotNullParameter(uRLProtocol, "<this>");
        return Intrinsics.areEqual(uRLProtocol.name, "ws") || Intrinsics.areEqual(uRLProtocol.name, "wss");
    }
}
