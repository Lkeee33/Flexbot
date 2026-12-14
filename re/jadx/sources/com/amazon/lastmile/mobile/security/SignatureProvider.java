package com.amazon.lastmile.mobile.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Signature.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/security/SignatureProvider;", "", "getSigner", "Lcom/amazon/lastmile/mobile/security/Signer;", "algorithm", "Lcom/amazon/lastmile/mobile/security/SignatureAlgorithm;", "getVerifier", "Lcom/amazon/lastmile/mobile/security/Verifier;", "Companion", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SignatureProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Signature.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0001J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0001¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/mobile/security/SignatureProvider$Companion;", "Lcom/amazon/lastmile/mobile/security/SignatureProvider;", "<init>", "()V", "getSigner", "Lcom/amazon/lastmile/mobile/security/Signer;", "algorithm", "Lcom/amazon/lastmile/mobile/security/SignatureAlgorithm;", "getVerifier", "Lcom/amazon/lastmile/mobile/security/Verifier;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements SignatureProvider {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private final /* synthetic */ SignatureProvider $$delegate_0 = SignatureJvmKt.platformSignatureProvider();

        private Companion() {
        }

        @Override // com.amazon.lastmile.mobile.security.SignatureProvider
        public Signer getSigner(SignatureAlgorithm algorithm) {
            Intrinsics.checkNotNullParameter(algorithm, "algorithm");
            return this.$$delegate_0.getSigner(algorithm);
        }

        @Override // com.amazon.lastmile.mobile.security.SignatureProvider
        public Verifier getVerifier(SignatureAlgorithm algorithm) {
            Intrinsics.checkNotNullParameter(algorithm, "algorithm");
            return this.$$delegate_0.getVerifier(algorithm);
        }
    }

    Signer getSigner(SignatureAlgorithm algorithm);

    Verifier getVerifier(SignatureAlgorithm algorithm);
}
