package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: LivenessSessionConstants.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/LivenessSessionConstants;", "", "<init>", "()V", "SENTINEL_LIVENESS_SESSION_TOPIC", "", "REQUEST_TIMEOUT_MS", "", "VERIFICATION_STATUS_REQUEST_TIMEOUT_MS", "DRAIN_MESSAGE_COUNT", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LivenessSessionConstants {
    public static final int $stable = 0;
    public static final int DRAIN_MESSAGE_COUNT = 100;
    public static final LivenessSessionConstants INSTANCE = new LivenessSessionConstants();
    public static final long REQUEST_TIMEOUT_MS = 50000;
    public static final String SENTINEL_LIVENESS_SESSION_TOPIC = "SentinelLivenessSessionTopic";
    public static final long VERIFICATION_STATUS_REQUEST_TIMEOUT_MS = 15000;

    private LivenessSessionConstants() {
    }
}
