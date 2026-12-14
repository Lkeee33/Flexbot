package com.amazon.http.security;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.security.Key;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SigningAlgorithm.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u000b"}, d2 = {"Lcom/amazon/http/security/SigningAlgorithm;", "", "sign", "", "message", "key", "Ljava/security/Key;", "verify", "", "signature", "Companion", "HttpMessageSignature"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface SigningAlgorithm {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: SigningAlgorithm.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/http/security/SigningAlgorithm$Companion;", "", "()V", "registry", "", "", "Lcom/amazon/http/security/SigningAlgorithm;", "get", "alg", "HttpMessageSignature"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Map<String, SigningAlgorithm> registry = MapsKt__MapsKt.mapOf(TuplesKt.to("hmac-sha256", HmacSha256.INSTANCE), TuplesKt.to("rsa-pss-sha512", RsaPssSha512.INSTANCE), TuplesKt.to("ecdsa-p256-sha256", EcdsaP256Sha256.INSTANCE));

        private Companion() {
        }

        public final SigningAlgorithm get(String alg) {
            Intrinsics.checkNotNullParameter(alg, "alg");
            SigningAlgorithm signingAlgorithm = registry.get(alg);
            if (signingAlgorithm != null) {
                return signingAlgorithm;
            }
            throw new SignatureException(SignatureError.SIGNATURE_PARAMETERS_UNSUPPORTED_ALGORITHM, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Unsupported algorithm: ", alg));
        }
    }

    byte[] sign(byte[] message, Key key);

    boolean verify(byte[] signature, byte[] message, Key key);
}
