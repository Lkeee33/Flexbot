package com.amazon.bivis.middleware.crypto;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyVault.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/crypto/PeripheralKeyVault;", "Lcom/amazon/bivis/middleware/crypto/KeyVault;", "setAesKey", "", "aesKey", "", "deviceCertificate", "certificateChain", "", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PeripheralKeyVault extends KeyVault {

    /* JADX INFO: compiled from: KeyVault.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void clearScannedKey(PeripheralKeyVault peripheralKeyVault) {
            PeripheralKeyVault.super.clearScannedKey();
        }
    }

    List<byte[]> certificateChain();

    byte[] deviceCertificate();

    void setAesKey(byte[] aesKey);
}
