package com.amazon.lastmile.mobile.security;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrustManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"createTrustManager", "Lcom/amazon/lastmile/mobile/security/TrustManager;", "encodedCACertificates", "", "", "([[B)Lcom/amazon/lastmile/mobile/security/TrustManager;", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TrustManagerKt {
    public static final TrustManager createTrustManager(byte[]... encodedCACertificates) {
        Intrinsics.checkNotNullParameter(encodedCACertificates, "encodedCACertificates");
        return TrustManagerJvmKt.createTrustManager((CertificateRevocationManager) null, (byte[][]) Arrays.copyOf(encodedCACertificates, encodedCACertificates.length));
    }
}
