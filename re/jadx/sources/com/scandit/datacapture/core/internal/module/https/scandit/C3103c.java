package com.scandit.datacapture.core.internal.module.https.scandit;

import com.scandit.datacapture.core.internal.module.https.NativeHttpsMethod;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.https.scandit.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3103c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NativeHttpsMethod f6351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f6352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O f6353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f6354e;

    public C3103c(String url, NativeHttpsMethod method, HashMap headers, O sslSocketHandler) {
        g hostValidator = new g();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(sslSocketHandler, "sslSocketHandler");
        Intrinsics.checkNotNullParameter(hostValidator, "hostValidator");
        this.f6350a = url;
        this.f6351b = method;
        this.f6352c = headers;
        this.f6353d = sslSocketHandler;
        this.f6354e = hostValidator;
    }
}
