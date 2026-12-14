package com.amazon.rabbit.flexOnboardingRabbitAndroid.bridge;

import com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model.LivenessResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: PersonaEventType.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/flexOnboardingRabbitAndroid/bridge/PersonaEventType;", "", "<init>", "()V", "START_VERIFICATION", "", LivenessResponse.TYPE_VERIFICATION_COMPLETE, "VERIFICATION_CANCELLED", "VERIFICATION_ERROR", "FlexOnboardingRabbitAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PersonaEventType {
    public static final PersonaEventType INSTANCE = new PersonaEventType();
    public static final String START_VERIFICATION = "startVerification";
    public static final String VERIFICATION_CANCELLED = "verificationCancelled";
    public static final String VERIFICATION_COMPLETE = "verificationComplete";
    public static final String VERIFICATION_ERROR = "verificationError";

    private PersonaEventType() {
    }
}
