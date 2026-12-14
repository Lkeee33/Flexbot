package com.amazon.lastmile.mobile.security;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrustManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/security/VerificationResult;", "", CommunicationMetricFailedReason.SUCCESS, "Failed", "Lcom/amazon/lastmile/mobile/security/VerificationResult$Failed;", "Lcom/amazon/lastmile/mobile/security/VerificationResult$Success;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VerificationResult {

    /* JADX INFO: compiled from: TrustManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/lastmile/mobile/security/VerificationResult$Failed;", "Lcom/amazon/lastmile/mobile/security/VerificationResult;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getE", "()Ljava/lang/Exception;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Failed implements VerificationResult {
        private final Exception e;

        public Failed(Exception e2) {
            Intrinsics.checkNotNullParameter(e2, "e");
            this.e = e2;
        }

        public final Exception getE() {
            return this.e;
        }
    }

    /* JADX INFO: compiled from: TrustManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/lastmile/mobile/security/VerificationResult$Success;", "Lcom/amazon/lastmile/mobile/security/VerificationResult;", "<init>", "()V", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Success implements VerificationResult {
        public static final Success INSTANCE = new Success();

        private Success() {
        }
    }
}
