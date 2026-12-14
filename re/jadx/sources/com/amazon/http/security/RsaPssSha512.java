package com.amazon.http.security;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SigningAlgorithm.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\r"}, d2 = {"Lcom/amazon/http/security/RsaPssSha512;", "Lcom/amazon/http/security/SigningAlgorithm;", "()V", "getSignature", "Ljava/security/Signature;", "sign", "", "message", "key", "Ljava/security/Key;", "verify", "", "signature", "HttpMessageSignature"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RsaPssSha512 implements SigningAlgorithm {
    public static final RsaPssSha512 INSTANCE = new RsaPssSha512();

    private RsaPssSha512() {
    }

    private final Signature getSignature() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        Signature signature = Signature.getInstance("SHA512withRSAandMGF1");
        signature.setParameter(new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
        Intrinsics.checkNotNull(signature);
        return signature;
    }

    @Override // com.amazon.http.security.SigningAlgorithm
    public byte[] sign(byte[] message, Key key) throws NoSuchAlgorithmException, java.security.SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!(key instanceof PrivateKey)) {
            throw new SignatureException(SignatureError.SIGNATURE_INVALID_KEY, "Expecting a PrivateKey, got a ".concat(key.getClass().getName()));
        }
        Signature signature = getSignature();
        signature.initSign((PrivateKey) key);
        signature.update(message);
        byte[] bArrSign = signature.sign();
        Intrinsics.checkNotNullExpressionValue(bArrSign, "run(...)");
        return bArrSign;
    }

    @Override // com.amazon.http.security.SigningAlgorithm
    public boolean verify(byte[] signature, byte[] message, Key key) throws NoSuchAlgorithmException, java.security.SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!(key instanceof PublicKey)) {
            throw new SignatureException(SignatureError.SIGNATURE_INVALID_KEY, "Expecting a PublicKey, got a ".concat(key.getClass().getName()));
        }
        Signature signature2 = getSignature();
        signature2.initVerify((PublicKey) key);
        signature2.update(message);
        return signature2.verify(signature);
    }
}
