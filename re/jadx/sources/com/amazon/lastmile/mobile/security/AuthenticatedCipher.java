package com.amazon.lastmile.mobile.security;

import kotlin.Metadata;

/* JADX INFO: compiled from: AuthenticatedCipher.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H&J\"\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/security/AuthenticatedCipher;", "", "encrypt", "", "data", "initializationVector", "aad", "decrypt", "encryptedBytes", "Companion", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AuthenticatedCipher {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final /* synthetic */ Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: AuthenticatedCipher.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/lastmile/mobile/security/AuthenticatedCipher$Companion;", "", "<init>", "()V", "EMPTY_BYTE_ARRAY", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AuthenticatedCipher.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ byte[] decrypt$default(AuthenticatedCipher authenticatedCipher, byte[] bArr, byte[] bArr2, byte[] bArr3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrypt");
        }
        if ((i2 & 4) != 0) {
            bArr3 = Companion.EMPTY_BYTE_ARRAY;
        }
        return authenticatedCipher.decrypt(bArr, bArr2, bArr3);
    }

    static /* synthetic */ byte[] encrypt$default(AuthenticatedCipher authenticatedCipher, byte[] bArr, byte[] bArr2, byte[] bArr3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encrypt");
        }
        if ((i2 & 4) != 0) {
            bArr3 = Companion.EMPTY_BYTE_ARRAY;
        }
        return authenticatedCipher.encrypt(bArr, bArr2, bArr3);
    }

    byte[] decrypt(byte[] encryptedBytes, byte[] initializationVector, byte[] aad);

    byte[] encrypt(byte[] data, byte[] initializationVector, byte[] aad);
}
