package com.amazon.rabbit.android.log.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: FailureReasonValues.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/log/metrics/FailureReasonValues;", "", "<init>", "()V", "NETWORK_FAILURE", "", "SERVICE_FAILURE", "INCORRECT_OTP", "USER_SEEMS_STUCK", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FailureReasonValues {
    public static final int $stable = 0;
    public static final String INCORRECT_OTP = "incorrect_otp";
    public static final FailureReasonValues INSTANCE = new FailureReasonValues();
    public static final String NETWORK_FAILURE = "network_failure";
    public static final String SERVICE_FAILURE = "service_failure";
    public static final String USER_SEEMS_STUCK = "user_seems_stuck";

    private FailureReasonValues() {
    }
}
