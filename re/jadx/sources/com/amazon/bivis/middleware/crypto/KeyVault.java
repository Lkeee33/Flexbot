package com.amazon.bivis.middleware.crypto;

import java.security.PrivateKey;
import java.security.PublicKey;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: KeyVault.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\u000e\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u000eH\u0016¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/crypto/KeyVault;", "", "aesKey", "", "hasAesKey", "", "rsaPublicKey", "Ljava/security/PublicKey;", "rsaPrivateKey", "Ljava/security/PrivateKey;", "csr", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dropKeys", "", "clearScannedKey", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface KeyVault {

    /* JADX INFO: compiled from: KeyVault.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void clearScannedKey(KeyVault keyVault) {
            KeyVault.super.clearScannedKey();
        }
    }

    byte[] aesKey();

    default void clearScannedKey() {
        throw new NotImplementedError(0);
    }

    Object csr(Continuation<? super String> continuation);

    void dropKeys();

    boolean hasAesKey();

    PrivateKey rsaPrivateKey();

    PublicKey rsaPublicKey();
}
