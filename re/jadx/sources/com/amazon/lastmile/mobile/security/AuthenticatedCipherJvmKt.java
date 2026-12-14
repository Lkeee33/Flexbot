package com.amazon.lastmile.mobile.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticatedCipherJvm.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"platformAuthenticatedCipher", "Lcom/amazon/lastmile/mobile/security/AuthenticatedCipher;", "secretKey", "Lcom/amazon/lastmile/mobile/security/SecretKey;", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AuthenticatedCipherJvmKt {
    public static final AuthenticatedCipher platformAuthenticatedCipher(SecretKey secretKey) {
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        return new AuthenticatedCipherJvm(secretKey);
    }
}
