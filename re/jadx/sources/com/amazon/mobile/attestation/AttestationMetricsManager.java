package com.amazon.mobile.attestation;

import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttestationMetricsManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0016JU\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0014J,\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH&J2\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/mobile/attestation/AttestationMetricsManager;", "", "recordSignatureGeneratedEvent", "", "duration", "", "success", "", "activity", "", Constants.URL_ENCODING, "exception", "", "event", "Lcom/amazon/mobile/attestation/AttestationStageEvent;", "recordGoogleApiCalledEvent", "attempt", "", "actionSource", "tokenProviderAge", "(JZLjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;)V", "recordAttestationApiCalledEvent", "details", "recordStageEvent", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AttestationMetricsManager {

    /* JADX INFO: compiled from: AttestationMetricsManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void recordAttestationApiCalledEvent(AttestationMetricsManager attestationMetricsManager, long j2, boolean z2, String activity, Throwable th, AttestationStageEvent details) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(details, "details");
            AttestationMetricsManager.super.recordAttestationApiCalledEvent(j2, z2, activity, th, details);
        }

        @Deprecated
        public static void recordSignatureGeneratedEvent(AttestationMetricsManager attestationMetricsManager, AttestationStageEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            AttestationMetricsManager.super.recordSignatureGeneratedEvent(event);
        }

        @Deprecated
        public static void recordStageEvent(AttestationMetricsManager attestationMetricsManager, AttestationStageEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            AttestationMetricsManager.super.recordStageEvent(event);
        }
    }

    static /* synthetic */ void recordAttestationApiCalledEvent$default(AttestationMetricsManager attestationMetricsManager, long j2, boolean z2, String str, Throwable th, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAttestationApiCalledEvent");
        }
        if ((i2 & 8) != 0) {
            th = null;
        }
        attestationMetricsManager.recordAttestationApiCalledEvent(j2, z2, str, th);
    }

    static /* synthetic */ void recordGoogleApiCalledEvent$default(AttestationMetricsManager attestationMetricsManager, long j2, boolean z2, String str, Throwable th, Integer num, String str2, Long l2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordGoogleApiCalledEvent");
        }
        if ((i2 & 8) != 0) {
            th = null;
        }
        if ((i2 & 16) != 0) {
            num = null;
        }
        if ((i2 & 32) != 0) {
            str2 = null;
        }
        if ((i2 & 64) != 0) {
            l2 = -1L;
        }
        attestationMetricsManager.recordGoogleApiCalledEvent(j2, z2, str, th, num, str2, l2);
    }

    static /* synthetic */ void recordSignatureGeneratedEvent$default(AttestationMetricsManager attestationMetricsManager, long j2, boolean z2, String str, String str2, Throwable th, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordSignatureGeneratedEvent");
        }
        if ((i2 & 16) != 0) {
            th = null;
        }
        attestationMetricsManager.recordSignatureGeneratedEvent(j2, z2, str, str2, th);
    }

    void recordAttestationApiCalledEvent(long duration, boolean success, String activity, Throwable exception);

    default void recordAttestationApiCalledEvent(long duration, boolean success, String activity, Throwable exception, AttestationStageEvent details) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(details, "details");
        recordAttestationApiCalledEvent(duration, success, activity, exception);
    }

    void recordGoogleApiCalledEvent(long duration, boolean success, String activity, Throwable exception, Integer attempt, String actionSource, Long tokenProviderAge);

    void recordSignatureGeneratedEvent(long duration, boolean success, String activity, String url, Throwable exception);

    default void recordSignatureGeneratedEvent(AttestationStageEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Long durationMs = event.getDurationMs();
        long jLongValue = durationMs != null ? durationMs.longValue() : 0L;
        boolean success = event.getSuccess();
        String activityType = event.getStage().getActivityType();
        String url = event.getUrl();
        if (url == null) {
            url = "";
        }
        recordSignatureGeneratedEvent$default(this, jLongValue, success, activityType, url, null, 16, null);
    }

    default void recordStageEvent(AttestationStageEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
