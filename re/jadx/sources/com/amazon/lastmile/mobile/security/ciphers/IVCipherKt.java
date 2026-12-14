package com.amazon.lastmile.mobile.security.ciphers;

import com.amazon.lastmile.mobile.security.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IVCipher.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001\u001a\"\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001¨\u0006\b"}, d2 = {"encrypt", "", "Lcom/amazon/lastmile/mobile/security/ciphers/IVCipher;", "key", "Lcom/amazon/lastmile/mobile/security/SecretKey;", "data", "initializationVector", "decrypt", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class IVCipherKt {
    public static final byte[] decrypt(IVCipher iVCipher, SecretKey key, byte[] data, byte[] initializationVector) {
        Intrinsics.checkNotNullParameter(iVCipher, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(initializationVector, "initializationVector");
        iVCipher.init(Cipher.Mode.DECRYPT, key, initializationVector);
        return iVCipher.doFinal(data, 0, data.length);
    }

    public static final byte[] encrypt(IVCipher iVCipher, SecretKey key, byte[] data, byte[] initializationVector) {
        Intrinsics.checkNotNullParameter(iVCipher, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(initializationVector, "initializationVector");
        iVCipher.init(Cipher.Mode.ENCRYPT, key, initializationVector);
        return iVCipher.doFinal(data, 0, data.length);
    }
}
