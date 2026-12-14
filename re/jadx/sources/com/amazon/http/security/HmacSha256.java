package com.amazon.http.security;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SigningAlgorithm.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/http/security/HmacSha256;", "Lcom/amazon/http/security/SigningAlgorithm;", "()V", "sign", "", "message", "key", "Ljava/security/Key;", "verify", "", "signature", "HttpMessageSignature"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HmacSha256 implements SigningAlgorithm {
    public static final HmacSha256 INSTANCE = new HmacSha256();

    private HmacSha256() {
    }

    @Override // com.amazon.http.security.SigningAlgorithm
    public byte[] sign(byte[] message, Key key) throws NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!(key instanceof SecretKey)) {
            throw new SignatureException(SignatureError.SIGNATURE_INVALID_KEY, "Expecting a SecretKey, got a ".concat(key.getClass().getName()));
        }
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(key);
        byte[] bArrDoFinal = mac.doFinal(message);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "run(...)");
        return bArrDoFinal;
    }

    @Override // com.amazon.http.security.SigningAlgorithm
    public boolean verify(byte[] signature, byte[] message, Key key) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(key, "key");
        return Arrays.equals(signature, sign(message, key));
    }
}
