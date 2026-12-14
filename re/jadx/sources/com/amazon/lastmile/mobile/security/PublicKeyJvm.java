package com.amazon.lastmile.mobile.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PublicKeyJvm.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/lastmile/mobile/security/PublicKeyJvm;", "Lcom/amazon/lastmile/mobile/security/PublicKey;", "key", "Ljava/security/PublicKey;", "<init>", "(Ljava/security/PublicKey;)V", "getKey$public_release", "()Ljava/security/PublicKey;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PublicKeyJvm implements PublicKey {
    private final java.security.PublicKey key;

    public PublicKeyJvm(java.security.PublicKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
    }

    /* JADX INFO: renamed from: getKey$public_release, reason: from getter */
    public final java.security.PublicKey getKey() {
        return this.key;
    }
}
