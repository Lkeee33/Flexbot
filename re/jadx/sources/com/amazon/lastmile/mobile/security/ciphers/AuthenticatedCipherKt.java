package com.amazon.lastmile.mobile.security.ciphers;

import com.amazon.lastmile.mobile.security.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticatedCipher.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a,\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u0001\u001a,\u0010\t\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"EMPTY_BYTE_ARRAY", "", "encrypt", "Lcom/amazon/lastmile/mobile/security/ciphers/AuthenticatedCipher;", "key", "Lcom/amazon/lastmile/mobile/security/SecretKey;", "data", "initializationVector", "aad", "decrypt", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AuthenticatedCipherKt {
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    public static final byte[] decrypt(AuthenticatedCipher authenticatedCipher, SecretKey key, byte[] data, byte[] initializationVector, byte[] aad) {
        Intrinsics.checkNotNullParameter(authenticatedCipher, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(initializationVector, "initializationVector");
        Intrinsics.checkNotNullParameter(aad, "aad");
        authenticatedCipher.init(Cipher.Mode.DECRYPT, key, initializationVector);
        authenticatedCipher.updateAAD(aad, 0, aad.length);
        return authenticatedCipher.doFinal(data, 0, data.length);
    }

    public static /* synthetic */ byte[] decrypt$default(AuthenticatedCipher authenticatedCipher, SecretKey secretKey, byte[] bArr, byte[] bArr2, byte[] bArr3, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            bArr3 = EMPTY_BYTE_ARRAY;
        }
        return decrypt(authenticatedCipher, secretKey, bArr, bArr2, bArr3);
    }

    public static final byte[] encrypt(AuthenticatedCipher authenticatedCipher, SecretKey key, byte[] data, byte[] initializationVector, byte[] aad) {
        Intrinsics.checkNotNullParameter(authenticatedCipher, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(initializationVector, "initializationVector");
        Intrinsics.checkNotNullParameter(aad, "aad");
        authenticatedCipher.init(Cipher.Mode.ENCRYPT, key, initializationVector);
        authenticatedCipher.updateAAD(aad, 0, aad.length);
        return authenticatedCipher.doFinal(data, 0, data.length);
    }

    public static /* synthetic */ byte[] encrypt$default(AuthenticatedCipher authenticatedCipher, SecretKey secretKey, byte[] bArr, byte[] bArr2, byte[] bArr3, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            bArr3 = EMPTY_BYTE_ARRAY;
        }
        return encrypt(authenticatedCipher, secretKey, bArr, bArr2, bArr3);
    }
}
