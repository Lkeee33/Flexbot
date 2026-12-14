package com.amazon.lastmile.mobile.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Mac.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/security/Mac;", "Lcom/amazon/lastmile/mobile/security/Digest;", "init", "", "key", "Lcom/amazon/lastmile/mobile/security/SecretKey;", "Companion", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Mac extends Digest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Mac.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/amazon/lastmile/mobile/security/Mac$Companion;", "", "<init>", "()V", "mac", "", "algorithm", "Lcom/amazon/lastmile/mobile/security/MacAlgorithm;", "key", "Lcom/amazon/lastmile/mobile/security/SecretKey;", "bytes", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final byte[] mac(MacAlgorithm algorithm, SecretKey key, byte[] bytes) {
            Intrinsics.checkNotNullParameter(algorithm, "algorithm");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            Mac Mac = MacJvmKt.Mac(algorithm);
            Mac.init(key);
            DigestKt.update(Mac, bytes);
            return Mac.doFinal();
        }
    }

    void init(SecretKey key);
}
