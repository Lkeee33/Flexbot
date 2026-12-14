package com.amazon.driversafety.enforcement.service.safetyenforcement;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyEnforcementPayload.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SafetyEnforcementResult;", "", "isDriverEnabled", "", "safeguardConfig", "Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SafeguardConfig;", "<init>", "(ZLcom/amazon/driversafety/enforcement/service/safetyenforcement/SafeguardConfig;)V", "()Z", "getSafeguardConfig", "()Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SafeguardConfig;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SafetyEnforcementResult {
    private final boolean isDriverEnabled;
    private final SafeguardConfig safeguardConfig;

    public SafetyEnforcementResult(boolean z2, SafeguardConfig safeguardConfig) {
        Intrinsics.checkNotNullParameter(safeguardConfig, "safeguardConfig");
        this.isDriverEnabled = z2;
        this.safeguardConfig = safeguardConfig;
    }

    public static /* synthetic */ SafetyEnforcementResult copy$default(SafetyEnforcementResult safetyEnforcementResult, boolean z2, SafeguardConfig safeguardConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = safetyEnforcementResult.isDriverEnabled;
        }
        if ((i2 & 2) != 0) {
            safeguardConfig = safetyEnforcementResult.safeguardConfig;
        }
        return safetyEnforcementResult.copy(z2, safeguardConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsDriverEnabled() {
        return this.isDriverEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SafeguardConfig getSafeguardConfig() {
        return this.safeguardConfig;
    }

    public final SafetyEnforcementResult copy(boolean isDriverEnabled, SafeguardConfig safeguardConfig) {
        Intrinsics.checkNotNullParameter(safeguardConfig, "safeguardConfig");
        return new SafetyEnforcementResult(isDriverEnabled, safeguardConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SafetyEnforcementResult)) {
            return false;
        }
        SafetyEnforcementResult safetyEnforcementResult = (SafetyEnforcementResult) other;
        return this.isDriverEnabled == safetyEnforcementResult.isDriverEnabled && Intrinsics.areEqual(this.safeguardConfig, safetyEnforcementResult.safeguardConfig);
    }

    public final SafeguardConfig getSafeguardConfig() {
        return this.safeguardConfig;
    }

    public int hashCode() {
        return this.safeguardConfig.hashCode() + (Boolean.hashCode(this.isDriverEnabled) * 31);
    }

    public final boolean isDriverEnabled() {
        return this.isDriverEnabled;
    }

    public String toString() {
        return "SafetyEnforcementResult(isDriverEnabled=" + this.isDriverEnabled + ", safeguardConfig=" + this.safeguardConfig + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
