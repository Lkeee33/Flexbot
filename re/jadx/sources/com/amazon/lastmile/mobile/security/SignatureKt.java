package com.amazon.lastmile.mobile.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Signature.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u001a$\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¨\u0006\n"}, d2 = {"sign", "", "Lcom/amazon/lastmile/mobile/security/PrivateKey;", "data", "algorithm", "Lcom/amazon/lastmile/mobile/security/SignatureAlgorithm;", "verify", "", "Lcom/amazon/lastmile/mobile/security/PublicKey;", "signature", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SignatureKt {
    public static final byte[] sign(PrivateKey privateKey, byte[] data, SignatureAlgorithm algorithm) {
        Intrinsics.checkNotNullParameter(privateKey, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        return SignatureProvider.INSTANCE.getSigner(algorithm).sign(data, privateKey);
    }

    public static /* synthetic */ byte[] sign$default(PrivateKey privateKey, byte[] bArr, SignatureAlgorithm signatureAlgorithm, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            signatureAlgorithm = SignatureAlgorithm.SHA256withECDSA;
        }
        return sign(privateKey, bArr, signatureAlgorithm);
    }

    public static final boolean verify(PublicKey publicKey, byte[] signature, byte[] data, SignatureAlgorithm algorithm) {
        Intrinsics.checkNotNullParameter(publicKey, "<this>");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        return SignatureProvider.INSTANCE.getVerifier(algorithm).verify(signature, data, publicKey);
    }

    public static /* synthetic */ boolean verify$default(PublicKey publicKey, byte[] bArr, byte[] bArr2, SignatureAlgorithm signatureAlgorithm, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            signatureAlgorithm = SignatureAlgorithm.SHA256withECDSA;
        }
        return verify(publicKey, bArr, bArr2, signatureAlgorithm);
    }
}
