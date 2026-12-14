package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes24.dex */
public interface RawAgreement {
    void calculateAgreement(CipherParameters cipherParameters, byte[] bArr, int i2);

    int getAgreementSize();

    void init(CipherParameters cipherParameters);
}
