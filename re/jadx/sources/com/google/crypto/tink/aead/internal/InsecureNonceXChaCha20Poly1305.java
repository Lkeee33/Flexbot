package com.google.crypto.tink.aead.internal;

import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes12.dex */
public final class InsecureNonceXChaCha20Poly1305 extends InsecureNonceChaCha20Poly1305Base {
    @Override // com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Poly1305Base
    public final InsecureNonceChaCha20Base newChaCha20Instance(int i2, byte[] bArr) throws InvalidKeyException {
        return new InsecureNonceXChaCha20(bArr, i2);
    }
}
