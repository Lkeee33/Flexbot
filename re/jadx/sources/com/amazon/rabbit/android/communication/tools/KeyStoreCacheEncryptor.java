package com.amazon.rabbit.android.communication.tools;

import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.log.RLog;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.UnrecoverableKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: SubstopCacheStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0002\b\u0010J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/communication/tools/KeyStoreCacheEncryptor;", "Lcom/amazon/rabbit/android/communication/tools/CacheEncryptor;", "<init>", "()V", "cachedKey", "Ljavax/crypto/SecretKey;", "getOrCreateKey", "encrypt", "", "plaintext", "decrypt", "encoded", "isKeyStateError", "", "e", "", "isKeyStateError$RabbitCommunication_android_release", "doEncrypt", "doDecrypt", "invalidateAndRecover", "", "Companion", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KeyStoreCacheEncryptor implements CacheEncryptor {
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";
    private static final int GCM_TAG_LENGTH = 128;
    private static final String KEYSTORE_ALIAS = "substop_cache_key";
    private static final String TAG = "KeyStoreCacheEncryptor";
    private volatile SecretKey cachedKey;

    private final String doDecrypt(String encoded) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrDecode = Base64.decode(encoded, 2);
        Intrinsics.checkNotNull(bArrDecode);
        byte[] bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(bArrDecode, 0, 12);
        byte[] bArrCopyOfRange2 = ArraysKt___ArraysJvmKt.copyOfRange(bArrDecode, 12, bArrDecode.length);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, getOrCreateKey(), new GCMParameterSpec(128, bArrCopyOfRange));
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange2);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return new String(bArrDoFinal, Charsets.UTF_8);
    }

    private final String doEncrypt(String plaintext) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, getOrCreateKey());
        byte[] bytes = plaintext.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        byte[] iv = cipher.getIV();
        Intrinsics.checkNotNullExpressionValue(iv, "getIV(...)");
        Intrinsics.checkNotNull(bArrDoFinal);
        String strEncodeToString = Base64.encodeToString(ArraysKt___ArraysJvmKt.plus(iv, bArrDoFinal), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    private final synchronized SecretKey getOrCreateKey() {
        SecretKey secretKey = this.cachedKey;
        if (secretKey != null) {
            return secretKey;
        }
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias(KEYSTORE_ALIAS)) {
            try {
                KeyStore.Entry entry = keyStore.getEntry(KEYSTORE_ALIAS, null);
                if (entry instanceof KeyStore.SecretKeyEntry) {
                    SecretKey secretKey2 = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
                    this.cachedKey = secretKey2;
                    Intrinsics.checkNotNullExpressionValue(secretKey2, "also(...)");
                    return secretKey2;
                }
            } catch (Exception e2) {
                RLog.w(TAG, "Failed to retrieve existing key, will regenerate", e2);
            }
            keyStore.deleteEntry(KEYSTORE_ALIAS);
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(KEYSTORE_ALIAS, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        this.cachedKey = secretKeyGenerateKey;
        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "also(...)");
        return secretKeyGenerateKey;
    }

    private final synchronized void invalidateAndRecover() {
        this.cachedKey = null;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias(KEYSTORE_ALIAS)) {
                keyStore.deleteEntry(KEYSTORE_ALIAS);
                RLog.i(TAG, "Deleted invalid key from KeyStore");
            }
        } catch (Exception e2) {
            RLog.e(TAG, "Failed to delete invalid key from KeyStore", e2);
        }
    }

    @Override // com.amazon.rabbit.android.communication.tools.CacheEncryptor
    public String decrypt(String encoded) {
        Intrinsics.checkNotNullParameter(encoded, "encoded");
        try {
            return doDecrypt(encoded);
        } catch (Exception e2) {
            if (!isKeyStateError$RabbitCommunication_android_release(e2)) {
                RLog.w(TAG, "Decrypt failed for a single entry, treating as cache miss", e2);
                return null;
            }
            RLog.w(TAG, "Decrypt failed on key error, invalidating key", e2);
            invalidateAndRecover();
            return null;
        }
    }

    @Override // com.amazon.rabbit.android.communication.tools.CacheEncryptor
    public String encrypt(String plaintext) throws Exception {
        Intrinsics.checkNotNullParameter(plaintext, "plaintext");
        try {
            return doEncrypt(plaintext);
        } catch (Exception e2) {
            if (!isKeyStateError$RabbitCommunication_android_release(e2)) {
                throw e2;
            }
            RLog.w(TAG, "Encrypt failed on key error, attempting key recovery", e2);
            invalidateAndRecover();
            return doEncrypt(plaintext);
        }
    }

    @VisibleForTesting
    public final boolean isKeyStateError$RabbitCommunication_android_release(Throwable e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        if ((e2 instanceof KeyPermanentlyInvalidatedException) || (e2 instanceof KeyStoreException) || (e2 instanceof UnrecoverableKeyException) || (e2 instanceof ProviderException)) {
            return true;
        }
        Throwable cause = e2.getCause();
        return (cause == null || cause == e2 || !isKeyStateError$RabbitCommunication_android_release(cause)) ? false : true;
    }
}
