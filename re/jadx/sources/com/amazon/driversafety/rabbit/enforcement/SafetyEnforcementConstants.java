package com.amazon.driversafety.rabbit.enforcement;

import kotlin.Metadata;

/* JADX INFO: compiled from: SafetyEnforcementConstants.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/SafetyEnforcementConstants;", "", "<init>", "()V", "DEFAULT_ENFORCEMENT_SUMMARY_SERVICE_REQUEST_TIMEOUT", "", "DEFAULT_SAFEGUARD_TIME_THRESHOLD_IN_SECONDS", "", "DEFAULT_UI_SPEEDING_TIME_THRESHOLD", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SafetyEnforcementConstants {
    public static final int DEFAULT_ENFORCEMENT_SUMMARY_SERVICE_REQUEST_TIMEOUT = 8;
    public static final double DEFAULT_SAFEGUARD_TIME_THRESHOLD_IN_SECONDS = 5.0d;
    public static final double DEFAULT_UI_SPEEDING_TIME_THRESHOLD = 2.0d;
    public static final SafetyEnforcementConstants INSTANCE = new SafetyEnforcementConstants();

    private SafetyEnforcementConstants() {
    }
}
