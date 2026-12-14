package com.amazon.lastmile.mobile.security;

import com.amazon.lastmile.mobile.security.exceptions.AEADBadTagException;
import com.amazon.lastmile.mobile.security.exceptions.DecryptException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticatedCipherJvm.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016J \u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/lastmile/mobile/security/AuthenticatedCipherJvm;", "Lcom/amazon/lastmile/mobile/security/AuthenticatedCipher;", "secretKey", "Lcom/amazon/lastmile/mobile/security/SecretKey;", "<init>", "(Lcom/amazon/lastmile/mobile/security/SecretKey;)V", "secretKeyJvm", "Ljavax/crypto/SecretKey;", "encryptCipher", "Ljavax/crypto/Cipher;", "decryptCipher", "encrypt", "", "data", "initializationVector", "aad", "decrypt", "encryptedBytes", "Companion", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AuthenticatedCipherJvm implements AuthenticatedCipher {
    private static final int GCM_TAG_LENGTH = 16;
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private final Cipher decryptCipher;
    private final Cipher encryptCipher;
    private final javax.crypto.SecretKey secretKeyJvm;

    public AuthenticatedCipherJvm(SecretKey secretKey) throws NoSuchPaddingException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        this.secretKeyJvm = ((SecretKeyJvm) secretKey).getKey();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(...)");
        this.encryptCipher = cipher;
        Cipher cipher2 = Cipher.getInstance("AES/GCM/NoPadding");
        Intrinsics.checkNotNullExpressionValue(cipher2, "getInstance(...)");
        this.decryptCipher = cipher2;
    }

    @Override // com.amazon.lastmile.mobile.security.AuthenticatedCipher
    public byte[] decrypt(byte[] encryptedBytes, byte[] initializationVector, byte[] aad) throws AEADBadTagException, DecryptException {
        Intrinsics.checkNotNullParameter(encryptedBytes, "encryptedBytes");
        Intrinsics.checkNotNullParameter(initializationVector, "initializationVector");
        Intrinsics.checkNotNullParameter(aad, "aad");
        try {
            this.decryptCipher.init(2, this.secretKeyJvm, new GCMParameterSpec(128, initializationVector));
            this.decryptCipher.updateAAD(aad);
            byte[] bArrDoFinal = this.decryptCipher.doFinal(encryptedBytes);
            Intrinsics.checkNotNull(bArrDoFinal);
            return bArrDoFinal;
        } catch (javax.crypto.AEADBadTagException e2) {
            throw new AEADBadTagException("Tag mismatch!", e2);
        } catch (Exception e3) {
            throw new DecryptException("Decryption failed!", e3);
        }
    }

    @Override // com.amazon.lastmile.mobile.security.AuthenticatedCipher
    public byte[] encrypt(byte[] data, byte[] initializationVector, byte[] aad) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(initializationVector, "initializationVector");
        Intrinsics.checkNotNullParameter(aad, "aad");
        this.encryptCipher.init(1, this.secretKeyJvm, new GCMParameterSpec(128, initializationVector));
        this.encryptCipher.updateAAD(aad);
        byte[] bArrDoFinal = this.encryptCipher.doFinal(data);
        Intrinsics.checkNotNull(bArrDoFinal);
        return bArrDoFinal;
    }
}
