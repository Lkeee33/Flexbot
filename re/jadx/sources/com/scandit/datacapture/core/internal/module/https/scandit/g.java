package com.scandit.datacapture.core.internal.module.https.scandit;

import java.net.URL;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class g {
    public static void a(URL originalUrl, URL connectionUrl) throws C3115y {
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        Intrinsics.checkNotNullParameter(connectionUrl, "connectionUrl");
        String from = originalUrl.getHost();
        String to = connectionUrl.getHost();
        if (Intrinsics.areEqual(originalUrl.getHost(), connectionUrl.getHost())) {
            return;
        }
        Intrinsics.checkNotNull(from);
        Intrinsics.checkNotNull(to);
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        throw new C3115y(new IllegalStateException("Request was routed from \"" + from + "\" to \"" + to + '\"'));
    }
}
