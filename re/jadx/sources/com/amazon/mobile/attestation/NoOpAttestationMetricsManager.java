package com.amazon.mobile.attestation;

import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoOpAttestationMetricsManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016JM\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u0014J*\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u0016"}, d2 = {"Lcom/amazon/mobile/attestation/NoOpAttestationMetricsManager;", "Lcom/amazon/mobile/attestation/AttestationMetricsManager;", "<init>", "()V", "recordSignatureGeneratedEvent", "", "duration", "", "success", "", "activity", "", Constants.URL_ENCODING, "exception", "", "recordGoogleApiCalledEvent", "attempt", "", "actionSource", "tokenProviderAge", "(JZLjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;)V", "recordAttestationApiCalledEvent", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoOpAttestationMetricsManager implements AttestationMetricsManager {
    @Override // com.amazon.mobile.attestation.AttestationMetricsManager
    public void recordAttestationApiCalledEvent(long duration, boolean success, String activity, Throwable exception) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.amazon.mobile.attestation.AttestationMetricsManager
    public /* bridge */ void recordAttestationApiCalledEvent(long j2, boolean z2, String str, Throwable th, AttestationStageEvent attestationStageEvent) {
        super.recordAttestationApiCalledEvent(j2, z2, str, th, attestationStageEvent);
    }

    @Override // com.amazon.mobile.attestation.AttestationMetricsManager
    public void recordGoogleApiCalledEvent(long duration, boolean success, String activity, Throwable exception, Integer attempt, String actionSource, Long tokenProviderAge) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.amazon.mobile.attestation.AttestationMetricsManager
    public void recordSignatureGeneratedEvent(long duration, boolean success, String activity, String url, Throwable exception) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.amazon.mobile.attestation.AttestationMetricsManager
    public /* bridge */ void recordSignatureGeneratedEvent(AttestationStageEvent attestationStageEvent) {
        super.recordSignatureGeneratedEvent(attestationStageEvent);
    }

    @Override // com.amazon.mobile.attestation.AttestationMetricsManager
    public /* bridge */ void recordStageEvent(AttestationStageEvent attestationStageEvent) {
        super.recordStageEvent(attestationStageEvent);
    }
}
