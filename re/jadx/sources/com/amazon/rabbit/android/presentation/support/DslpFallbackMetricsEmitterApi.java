package com.amazon.rabbit.android.presentation.support;

import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import kotlin.Metadata;

/* JADX INFO: compiled from: DslpFallbackMetricsEmitter.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J1\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\u000bJ)\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/support/DslpFallbackMetricsEmitterApi;", "", "recordFallbackTriggered", "", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "", "reason", "Lcom/amazon/rabbit/android/presentation/support/FallbackReason;", "elapsedMs", "", "timeoutMs", "(Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/support/FallbackReason;JLjava/lang/Long;)V", "recordReadySignalReceived", "(Ljava/lang/String;JLjava/lang/Long;)V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DslpFallbackMetricsEmitterApi {

    /* JADX INFO: compiled from: DslpFallbackMetricsEmitter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void recordFallbackTriggered$default(DslpFallbackMetricsEmitterApi dslpFallbackMetricsEmitterApi, String str, FallbackReason fallbackReason, long j2, Long l2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordFallbackTriggered");
        }
        if ((i2 & 8) != 0) {
            l2 = null;
        }
        dslpFallbackMetricsEmitterApi.recordFallbackTriggered(str, fallbackReason, j2, l2);
    }

    static /* synthetic */ void recordReadySignalReceived$default(DslpFallbackMetricsEmitterApi dslpFallbackMetricsEmitterApi, String str, long j2, Long l2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordReadySignalReceived");
        }
        if ((i2 & 4) != 0) {
            l2 = null;
        }
        dslpFallbackMetricsEmitterApi.recordReadySignalReceived(str, j2, l2);
    }

    void recordFallbackTriggered(String ingressPoint, FallbackReason reason, long elapsedMs, Long timeoutMs);

    void recordReadySignalReceived(String ingressPoint, long elapsedMs, Long timeoutMs);
}
