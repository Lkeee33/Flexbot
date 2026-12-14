package org.bouncycastle.its.operator;

/* JADX INFO: loaded from: classes12.dex */
public interface ETSIDataEncryptor {
    byte[] encrypt(byte[] bArr);

    byte[] getKey();

    byte[] getNonce();
}
