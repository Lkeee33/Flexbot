package com.amazon.lastmile.mobile.security;

import kotlin.Metadata;

/* JADX INFO: compiled from: Signature.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/security/Verifier;", "", "verify", "", "signature", "", "data", "publicKey", "Lcom/amazon/lastmile/mobile/security/PublicKey;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Verifier {
    boolean verify(byte[] signature, byte[] data, PublicKey publicKey);
}
