package com.amazon.driversafety.enforcement.service.safetyenforcement;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyEnforcementPayload.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SafetyEventsDetection;", "", "speedLimitConfig", "Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SpeedLimitConfig;", "ossSpeedingConfiguration", "Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SpeedingConfiguration;", "speedingConfiguration", "<init>", "(Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SpeedLimitConfig;Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SpeedingConfiguration;Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SpeedingConfiguration;)V", "getSpeedLimitConfig", "()Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SpeedLimitConfig;", "getOssSpeedingConfiguration", "()Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SpeedingConfiguration;", "getSpeedingConfiguration", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SafetyEventsDetection {
    private final SpeedingConfiguration ossSpeedingConfiguration;

    @SerializedName(alternate = {"speedLimitConfig"}, value = "speedLimitConfiguration")
    private final SpeedLimitConfig speedLimitConfig;
    private final SpeedingConfiguration speedingConfiguration;

    public SafetyEventsDetection(SpeedLimitConfig speedLimitConfig, SpeedingConfiguration ossSpeedingConfiguration, SpeedingConfiguration speedingConfiguration) {
        Intrinsics.checkNotNullParameter(speedLimitConfig, "speedLimitConfig");
        Intrinsics.checkNotNullParameter(ossSpeedingConfiguration, "ossSpeedingConfiguration");
        Intrinsics.checkNotNullParameter(speedingConfiguration, "speedingConfiguration");
        this.speedLimitConfig = speedLimitConfig;
        this.ossSpeedingConfiguration = ossSpeedingConfiguration;
        this.speedingConfiguration = speedingConfiguration;
    }

    public static /* synthetic */ SafetyEventsDetection copy$default(SafetyEventsDetection safetyEventsDetection, SpeedLimitConfig speedLimitConfig, SpeedingConfiguration speedingConfiguration, SpeedingConfiguration speedingConfiguration2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            speedLimitConfig = safetyEventsDetection.speedLimitConfig;
        }
        if ((i2 & 2) != 0) {
            speedingConfiguration = safetyEventsDetection.ossSpeedingConfiguration;
        }
        if ((i2 & 4) != 0) {
            speedingConfiguration2 = safetyEventsDetection.speedingConfiguration;
        }
        return safetyEventsDetection.copy(speedLimitConfig, speedingConfiguration, speedingConfiguration2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SpeedLimitConfig getSpeedLimitConfig() {
        return this.speedLimitConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SpeedingConfiguration getOssSpeedingConfiguration() {
        return this.ossSpeedingConfiguration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SpeedingConfiguration getSpeedingConfiguration() {
        return this.speedingConfiguration;
    }

    public final SafetyEventsDetection copy(SpeedLimitConfig speedLimitConfig, SpeedingConfiguration ossSpeedingConfiguration, SpeedingConfiguration speedingConfiguration) {
        Intrinsics.checkNotNullParameter(speedLimitConfig, "speedLimitConfig");
        Intrinsics.checkNotNullParameter(ossSpeedingConfiguration, "ossSpeedingConfiguration");
        Intrinsics.checkNotNullParameter(speedingConfiguration, "speedingConfiguration");
        return new SafetyEventsDetection(speedLimitConfig, ossSpeedingConfiguration, speedingConfiguration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SafetyEventsDetection)) {
            return false;
        }
        SafetyEventsDetection safetyEventsDetection = (SafetyEventsDetection) other;
        return Intrinsics.areEqual(this.speedLimitConfig, safetyEventsDetection.speedLimitConfig) && Intrinsics.areEqual(this.ossSpeedingConfiguration, safetyEventsDetection.ossSpeedingConfiguration) && Intrinsics.areEqual(this.speedingConfiguration, safetyEventsDetection.speedingConfiguration);
    }

    public final SpeedingConfiguration getOssSpeedingConfiguration() {
        return this.ossSpeedingConfiguration;
    }

    public final SpeedLimitConfig getSpeedLimitConfig() {
        return this.speedLimitConfig;
    }

    public final SpeedingConfiguration getSpeedingConfiguration() {
        return this.speedingConfiguration;
    }

    public int hashCode() {
        return this.speedingConfiguration.hashCode() + ((this.ossSpeedingConfiguration.hashCode() + (this.speedLimitConfig.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "SafetyEventsDetection(speedLimitConfig=" + this.speedLimitConfig + ", ossSpeedingConfiguration=" + this.ossSpeedingConfiguration + ", speedingConfiguration=" + this.speedingConfiguration + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
