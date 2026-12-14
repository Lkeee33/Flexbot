package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.prf.Prf;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes12.dex */
public final class PrfHmacJce implements Prf {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility FIPS = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    static final int MIN_KEY_SIZE_IN_BYTES = 16;
    public final String algorithm;
    public final SecretKeySpec key;
    public final AnonymousClass1 localMac;
    public final int maxOutputLength;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.crypto.tink.subtle.PrfHmacJce$1, java.lang.ThreadLocal] */
    public PrfHmacJce(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        ?? r0 = new ThreadLocal<Mac>() { // from class: com.google.crypto.tink.subtle.PrfHmacJce.1
            @Override // java.lang.ThreadLocal
            public final Mac initialValue() {
                PrfHmacJce prfHmacJce = PrfHmacJce.this;
                try {
                    EngineFactory<EngineWrapper.TMac, Mac> engineFactory = EngineFactory.MAC;
                    Mac policy = engineFactory.policy.getInstance(prfHmacJce.algorithm);
                    policy.init(prfHmacJce.key);
                    return policy;
                } catch (GeneralSecurityException e2) {
                    throw new IllegalStateException(e2);
                }
            }
        };
        this.localMac = r0;
        if (!FIPS.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.algorithm = str;
        this.key = secretKeySpec;
        if (secretKeySpec.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        str.getClass();
        switch (str) {
            case "HMACSHA1":
                this.maxOutputLength = 20;
                break;
            case "HMACSHA224":
                this.maxOutputLength = 28;
                break;
            case "HMACSHA256":
                this.maxOutputLength = 32;
                break;
            case "HMACSHA384":
                this.maxOutputLength = 48;
                break;
            case "HMACSHA512":
                this.maxOutputLength = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
        }
        r0.get();
    }

    @Override // com.google.crypto.tink.prf.Prf
    public final byte[] compute(int i2, byte[] bArr) throws GeneralSecurityException {
        if (i2 > this.maxOutputLength) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        AnonymousClass1 anonymousClass1 = this.localMac;
        anonymousClass1.get().update(bArr);
        return Arrays.copyOf(anonymousClass1.get().doFinal(), i2);
    }
}
