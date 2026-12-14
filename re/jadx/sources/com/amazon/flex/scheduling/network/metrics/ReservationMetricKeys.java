package com.amazon.flex.scheduling.network.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReservationMetricKeys.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/flex/scheduling/network/metrics/ReservationMetricKeys;", "", "<init>", "()V", "OperationSubmitWorkSubstitutionRequest", "", "OperationCancelTimeBlockRequest", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReservationMetricKeys {
    public static final int $stable = 0;
    public static final ReservationMetricKeys INSTANCE = new ReservationMetricKeys();
    public static final String OperationCancelTimeBlockRequest = "Operation_CancelTimeBlock_Request";
    public static final String OperationSubmitWorkSubstitutionRequest = "Operation_SubmitWorkSubstitution_Request";

    private ReservationMetricKeys() {
    }
}
