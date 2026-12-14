package com.amazon.lastmile.mobile.security;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/security/KeyManager;", "", "certificateChain", "", "", "getCertificateChain", "()Ljava/util/List;", "publicKey", "Lcom/amazon/lastmile/mobile/security/PublicKey;", "getPublicKey", "()Lcom/amazon/lastmile/mobile/security/PublicKey;", "privateKey", "Lcom/amazon/lastmile/mobile/security/PrivateKey;", "getPrivateKey", "()Lcom/amazon/lastmile/mobile/security/PrivateKey;", "deriveKey", "context", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface KeyManager {
    byte[] deriveKey(String context);

    List<byte[]> getCertificateChain();

    PrivateKey getPrivateKey();

    PublicKey getPublicKey();
}
