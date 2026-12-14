package com.amazon.lastmile.mobile.security;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrustManagerJvm.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005\u001a)\u0010\u0000\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\b\u001a)\u0010\u0000\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0003\"\u00020\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"createTrustManager", "Lcom/amazon/lastmile/mobile/security/TrustManager;", "encodedCACertificates", "", "Ljava/io/InputStream;", "([Ljava/io/InputStream;)Lcom/amazon/lastmile/mobile/security/TrustManager;", "certificateRevocationManager", "Lcom/amazon/lastmile/mobile/security/CertificateRevocationManager;", "(Lcom/amazon/lastmile/mobile/security/CertificateRevocationManager;[Ljava/io/InputStream;)Lcom/amazon/lastmile/mobile/security/TrustManager;", "", "(Lcom/amazon/lastmile/mobile/security/CertificateRevocationManager;[[B)Lcom/amazon/lastmile/mobile/security/TrustManager;", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TrustManagerJvmKt {
    public static final TrustManager createTrustManager(CertificateRevocationManager certificateRevocationManager, InputStream... encodedCACertificates) {
        Intrinsics.checkNotNullParameter(encodedCACertificates, "encodedCACertificates");
        return new TrustManagerJvm(certificateRevocationManager, KeyFactory.INSTANCE.createCertificates$public_release((InputStream[]) Arrays.copyOf(encodedCACertificates, encodedCACertificates.length)));
    }

    public static final TrustManager createTrustManager(CertificateRevocationManager certificateRevocationManager, byte[]... encodedCACertificates) {
        Intrinsics.checkNotNullParameter(encodedCACertificates, "encodedCACertificates");
        int length = encodedCACertificates.length;
        ByteArrayInputStream[] byteArrayInputStreamArr = new ByteArrayInputStream[length];
        for (int i2 = 0; i2 < length; i2++) {
            byteArrayInputStreamArr[i2] = new ByteArrayInputStream(encodedCACertificates[i2]);
        }
        return createTrustManager(certificateRevocationManager, byteArrayInputStreamArr);
    }

    public static final TrustManager createTrustManager(InputStream... encodedCACertificates) {
        Intrinsics.checkNotNullParameter(encodedCACertificates, "encodedCACertificates");
        return createTrustManager((CertificateRevocationManager) null, (InputStream[]) Arrays.copyOf(encodedCACertificates, encodedCACertificates.length));
    }
}
