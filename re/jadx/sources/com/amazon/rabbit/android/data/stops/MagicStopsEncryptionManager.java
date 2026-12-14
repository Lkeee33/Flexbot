package com.amazon.rabbit.android.data.stops;

import android.util.Base64;
import com.amazon.rabbit.offlinesupportservice.EncryptionKeyAPI;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
class MagicStopsEncryptionManager {
    private byte[] mBinaryKey;
    private final EncryptionKeyAPI mEncrypionKeyAPI;
    private String mKey;
    private final SecureRandom mSecureRandom = new SecureRandom();

    @Inject
    public MagicStopsEncryptionManager(EncryptionKeyAPI encryptionKeyAPI) {
        this.mEncrypionKeyAPI = encryptionKeyAPI;
    }

    private synchronized byte[] getBinaryKey() {
        try {
            String key = this.mEncrypionKeyAPI.getKey();
            if (key != null && !key.equals(this.mKey)) {
                this.mKey = key;
                this.mBinaryKey = Base64.decode(key, 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mBinaryKey;
    }

    public byte[] getDecryptionResult(byte[] bArr, byte[] bArr2) {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, new SecretKeySpec(getBinaryKey(), "AES"), new IvParameterSpec(bArr2));
            return cipher.doFinal(bArr);
        } catch (IllegalArgumentException | NullPointerException e2) {
            throw new MissingDBKeyException("Key is null or empty", e2);
        } catch (GeneralSecurityException e3) {
            throw new RuntimeException("Could not decrypt data", e3);
        }
    }

    public MagicStopsEncryptionResult<byte[]> getEncryptionResult(ByteBuffer byteBuffer) {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, new SecretKeySpec(getBinaryKey(), "AES"), this.mSecureRandom);
            return new MagicStopsEncryptionResult<>(cipher.doFinal(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit()), cipher.getIV());
        } catch (GeneralSecurityException e2) {
            throw new RuntimeException("Could not encrypt data", e2);
        }
    }
}
