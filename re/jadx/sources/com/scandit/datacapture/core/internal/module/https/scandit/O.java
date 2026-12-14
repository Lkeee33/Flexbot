package com.scandit.datacapture.core.internal.module.https.scandit;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f6341a;

    public O() {
        J sslSocketFactoryCreator = (J) Q.f6343a.getValue();
        Intrinsics.checkNotNullParameter(sslSocketFactoryCreator, "sslSocketFactoryCreator");
        this.f6341a = sslSocketFactoryCreator;
    }

    public final void a(HttpsURLConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Object value = ((M) this.f6341a).f6340b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        connection.setSSLSocketFactory((SSLSocketFactory) value);
    }
}
