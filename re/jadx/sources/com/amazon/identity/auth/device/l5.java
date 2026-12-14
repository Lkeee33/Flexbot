package com.amazon.identity.auth.device;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class l5 {
    public abstract String a(byte[] bArr) throws Exception;

    public abstract byte[] a(String str) throws Exception;

    public final String b(byte[] bArr) throws Exception {
        try {
            return a(bArr);
        } catch (Exception unused) {
            o7.d("EncryptionKeyCryptoManager", "Retrying encryption because exception was thrown while encrypting encryption key");
            return a(bArr);
        }
    }
}
