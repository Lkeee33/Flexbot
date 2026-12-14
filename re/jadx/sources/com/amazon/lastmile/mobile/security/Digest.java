package com.amazon.lastmile.mobile.security;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.mobile.attestation.AttestationMetricValue;
import com.jayway.jsonpath.internal.function.text.Length;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.cms.CMSAttributeTableGenerator;

/* JADX INFO: compiled from: Digest.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/security/Digest;", "", "update", "", "data", "", TypedValues.CycleType.S_WAVE_OFFSET, "", Length.TOKEN_NAME, "doFinal", AttestationMetricValue.FLOW_RESET, "Companion", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Digest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Digest.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/amazon/lastmile/mobile/security/Digest$Companion;", "", "<init>", "()V", CMSAttributeTableGenerator.DIGEST, "", "algorithm", "Lcom/amazon/lastmile/mobile/security/DigestAlgorithm;", "bytes", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final byte[] digest(DigestAlgorithm algorithm, byte[] bytes) {
            Intrinsics.checkNotNullParameter(algorithm, "algorithm");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            Digest Digest = DigestJvmKt.Digest(algorithm);
            DigestKt.update(Digest, bytes);
            return Digest.doFinal();
        }
    }

    byte[] doFinal();

    void reset();

    void update(byte[] data, int offset, int length);
}
