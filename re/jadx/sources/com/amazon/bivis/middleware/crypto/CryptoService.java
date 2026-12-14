package com.amazon.bivis.middleware.crypto;

import kotlin.Metadata;

/* JADX INFO: compiled from: CryptoService.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0004\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH&J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0003H&J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/crypto/CryptoService;", "", "canDecrypt", "", "encrypt", "", "data", "decrypt", "", "string", "encryptedString", "encryptRSA", "keyAttestationEnabled", "decryptRSA", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CryptoService {
    boolean canDecrypt();

    String decrypt(String encryptedString) throws CryptoException;

    byte[] decrypt(byte[] data) throws CryptoException;

    byte[] decryptRSA(byte[] data, boolean keyAttestationEnabled) throws CryptoException;

    String encrypt(String string) throws CryptoException;

    byte[] encrypt(byte[] data) throws CryptoException;

    byte[] encryptRSA(byte[] data, boolean keyAttestationEnabled) throws CryptoException;
}
