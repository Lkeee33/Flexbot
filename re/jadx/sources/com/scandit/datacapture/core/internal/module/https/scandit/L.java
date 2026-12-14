package com.scandit.datacapture.core.internal.module.https.scandit;

import com.scandit.datacapture.core.internal.module.https.trusts.AllowExpiredCertificatesTrustManager;
import com.scandit.datacapture.core.internal.module.https.trusts.ExtendedX509TrustManager;
import com.scandit.datacapture.core.internal.module.https.trusts.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class L extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f6338a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(n0 n0Var) {
        super(0);
        this.f6338a = n0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f6338a.getClass();
        return new ExtendedX509TrustManager[]{new d(), new AllowExpiredCertificatesTrustManager()};
    }
}
