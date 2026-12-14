package com.amazon.identity.auth.device.framework.crypto;

import android.annotation.TargetApi;
import com.amazon.identity.auth.device.hc;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.z0;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class AESCipher {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final KeySize f1711b = KeySize.KEY_SIZE_128_BITS;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SecureRandom f1712c = new SecureRandom();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f1713d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKeySpec f1714a;

    /* JADX INFO: compiled from: DCP */
    public enum KeySize {
        KEY_SIZE_128_BITS(128),
        KEY_SIZE_192_BITS(192),
        KEY_SIZE_256_BITS(256);

        private int mKeySizeInBit;

        KeySize(int i2) {
            this.mKeySizeInBit = i2;
        }

        public int getKeySizeInBit() {
            return this.mKeySizeInBit;
        }
    }

    public AESCipher(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("encryption key was null");
        }
        this.f1714a = new SecretKeySpec(bArr, "AES");
    }

    public static String a(z0 z0Var) {
        byte[] encoded;
        z0Var.c();
        KeySize keySize = f1711b;
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(keySize.getKeySizeInBit());
            encoded = keyGenerator.generateKey().getEncoded();
        } catch (NoSuchAlgorithmException e2) {
            o7.a("AESCipher", "Could not generate AES key for algorithm AES, this shouldn't happen", e2);
            encoded = null;
        }
        return hc.b(encoded);
    }

    private Cipher a(int i2, String str, AlgorithmParameterSpec algorithmParameterSpec, boolean z2) {
        Cipher cipher = null;
        try {
            cipher = Cipher.getInstance(str);
            cipher.init(i2, this.f1714a, algorithmParameterSpec);
            return cipher;
        } catch (AssertionError e2) {
            o7.a("AESCipher", "Android throws AssertionError: ", e2);
            if (z2 && "AES".equals(str)) {
                o7.b("AESCipher", "Retrying creating cipher");
                o7.b("AESCipher");
                return a(i2, "AES/ECB/PKCS5Padding", algorithmParameterSpec, false);
            }
            return cipher;
        } catch (Exception e3) {
            o7.a("AESCipher", "Aborting cipher creation", e3);
            return cipher;
        }
    }

    public static byte[] a() {
        KeySize keySize = f1711b;
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(keySize.getKeySizeInBit());
            return keyGenerator.generateKey().getEncoded();
        } catch (NoSuchAlgorithmException e2) {
            o7.a("AESCipher", "Could not generate AES key for algorithm AES, this shouldn't happen", e2);
            return null;
        }
    }

    public static byte[] a(Cipher cipher, byte[] bArr, int i2, int i3) throws BadPaddingException {
        if (cipher == null) {
            return null;
        }
        try {
            return cipher.doFinal(bArr, i2, i3);
        } catch (BadPaddingException e2) {
            o7.a("AESCipher", "BadPaddingException occurs, MAP will handle it in upper level but won't cause a crash.");
            throw e2;
        } catch (Exception e3) {
            o7.a("AESCipher", "Encrypting / Decrypting failed with the given key. Aborting!", e3);
            return null;
        }
    }

    public final byte[] a(byte[] bArr) throws BadPaddingException {
        if (bArr != null) {
            return a(a(2, "AES/CBC/PKCS7Padding", (AlgorithmParameterSpec) new IvParameterSpec(bArr, 0, 16), true), bArr, 16, bArr.length - 16);
        }
        throw new IllegalArgumentException("dataToDecrypt is null");
    }

    @Deprecated
    public final byte[] b(byte[] bArr) throws BadPaddingException {
        if (bArr != null) {
            return a(a(2, "AES", (AlgorithmParameterSpec) null, true), bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("dataToDecrypt is null");
    }

    @TargetApi(19)
    public final byte[] c(byte[] bArr) throws BadPaddingException {
        if (bArr != null) {
            return a(a(2, "AES/GCM/NoPadding", (AlgorithmParameterSpec) new GCMParameterSpec(128, bArr, 0, 12), true), bArr, 12, bArr.length - 12);
        }
        throw new IllegalArgumentException("dataToDecrypt is null in GCMMode");
    }

    public final byte[] d(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        f1712c.nextBytes(bArr2);
        try {
            byte[] bArrA = a(a(1, "AES/CBC/PKCS7Padding", (AlgorithmParameterSpec) new IvParameterSpec(bArr2), true), bArr, 0, bArr.length);
            try {
                byte[] bArr3 = new byte[bArrA.length + 16];
                System.arraycopy(bArr2, 0, bArr3, 0, 16);
                System.arraycopy(bArrA, 0, bArr3, 16, bArrA.length);
                return bArr3;
            } catch (Exception e2) {
                o7.a("AESCipher", "Exception happened during concatenating the initialization vectors and the cipher text", e2);
                return null;
            }
        } catch (BadPaddingException e3) {
            o7.a("AESCipher", "BadPaddingException in encryption, should never happen.", e3, "BadPaddingExceptionInEncryption");
            return null;
        }
    }

    @Deprecated
    public final byte[] e(byte[] bArr) {
        try {
            return a(a(1, "AES", (AlgorithmParameterSpec) null, true), bArr, 0, bArr.length);
        } catch (BadPaddingException e2) {
            o7.a("AESCipher", "BadPaddingException in encryption, should never happen.", e2);
            return null;
        }
    }

    @TargetApi(19)
    public final byte[] f(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("dataToEncrypt is null");
        }
        byte[] bArr2 = new byte[12];
        f1712c.nextBytes(bArr2);
        try {
            byte[] bArrA = a(a(1, "AES/GCM/NoPadding", (AlgorithmParameterSpec) new GCMParameterSpec(128, bArr2), true), bArr, 0, bArr.length);
            try {
                byte[] bArr3 = new byte[bArrA.length + 12];
                System.arraycopy(bArr2, 0, bArr3, 0, 12);
                System.arraycopy(bArrA, 0, bArr3, 12, bArrA.length);
                return bArr3;
            } catch (Exception e2) {
                o7.a("AESCipher", "Exception happened during concatenating the initialization vectors and the cipher text", e2);
                return null;
            }
        } catch (BadPaddingException e3) {
            o7.a("AESCipher", "BadPaddingException in encryption, should never happen.", e3, "AESCipher:BadPadding:GCMMode");
            return null;
        }
    }
}
