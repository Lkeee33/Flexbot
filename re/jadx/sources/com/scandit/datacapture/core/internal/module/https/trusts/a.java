package com.scandit.datacapture.core.internal.module.https.trusts;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X509Certificate[] f6388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6389b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(X509Certificate[] x509CertificateArr, String str) {
        super(1);
        this.f6388a = x509CertificateArr;
        this.f6389b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws CertificateException {
        X509TrustManager trust = (X509TrustManager) obj;
        Intrinsics.checkNotNullParameter(trust, "trust");
        trust.checkClientTrusted(this.f6388a, this.f6389b);
        return Unit.INSTANCE;
    }
}
