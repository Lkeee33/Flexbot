package com.amazon.rabbit.android.payments.crypto;

import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes9.dex */
@Singleton
public class HashValidatorFactory {

    @Inject
    protected BCryptHashValidator bCryptValidator;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.payments.crypto.HashValidatorFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$android$payments$crypto$HashAlgorithm;

        static {
            int[] iArr = new int[HashAlgorithm.values().length];
            $SwitchMap$com$amazon$rabbit$android$payments$crypto$HashAlgorithm = iArr;
            try {
                iArr[HashAlgorithm.BCRYPT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public HashValidator getValidator(HashAlgorithm hashAlgorithm) {
        if (AnonymousClass1.$SwitchMap$com$amazon$rabbit$android$payments$crypto$HashAlgorithm[hashAlgorithm.ordinal()] == 1) {
            return this.bCryptValidator;
        }
        throw new UnsupportedOperationException("Hash Algorithm not supported");
    }
}
