package com.amazon.driversafety.safetyenforcement;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyEnforcementPayload.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/SafetyEventsDetection;", "", "ossSpeedingConfiguration", "Lcom/amazon/driversafety/safetyenforcement/SpeedingConfiguration;", "speedingConfiguration", "<init>", "(Lcom/amazon/driversafety/safetyenforcement/SpeedingConfiguration;Lcom/amazon/driversafety/safetyenforcement/SpeedingConfiguration;)V", "getOssSpeedingConfiguration", "()Lcom/amazon/driversafety/safetyenforcement/SpeedingConfiguration;", "getSpeedingConfiguration", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SafetyEventsDetection {
    private final SpeedingConfiguration ossSpeedingConfiguration;
    private final SpeedingConfiguration speedingConfiguration;

    public SafetyEventsDetection(SpeedingConfiguration ossSpeedingConfiguration, SpeedingConfiguration speedingConfiguration) {
        Intrinsics.checkNotNullParameter(ossSpeedingConfiguration, "ossSpeedingConfiguration");
        Intrinsics.checkNotNullParameter(speedingConfiguration, "speedingConfiguration");
        this.ossSpeedingConfiguration = ossSpeedingConfiguration;
        this.speedingConfiguration = speedingConfiguration;
    }

    public static /* synthetic */ SafetyEventsDetection copy$default(SafetyEventsDetection safetyEventsDetection, SpeedingConfiguration speedingConfiguration, SpeedingConfiguration speedingConfiguration2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            speedingConfiguration = safetyEventsDetection.ossSpeedingConfiguration;
        }
        if ((i2 & 2) != 0) {
            speedingConfiguration2 = safetyEventsDetection.speedingConfiguration;
        }
        return safetyEventsDetection.copy(speedingConfiguration, speedingConfiguration2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SpeedingConfiguration getOssSpeedingConfiguration() {
        return this.ossSpeedingConfiguration;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SpeedingConfiguration getSpeedingConfiguration() {
        return this.speedingConfiguration;
    }

    public final SafetyEventsDetection copy(SpeedingConfiguration ossSpeedingConfiguration, SpeedingConfiguration speedingConfiguration) {
        Intrinsics.checkNotNullParameter(ossSpeedingConfiguration, "ossSpeedingConfiguration");
        Intrinsics.checkNotNullParameter(speedingConfiguration, "speedingConfiguration");
        return new SafetyEventsDetection(ossSpeedingConfiguration, speedingConfiguration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SafetyEventsDetection)) {
            return false;
        }
        SafetyEventsDetection safetyEventsDetection = (SafetyEventsDetection) other;
        return Intrinsics.areEqual(this.ossSpeedingConfiguration, safetyEventsDetection.ossSpeedingConfiguration) && Intrinsics.areEqual(this.speedingConfiguration, safetyEventsDetection.speedingConfiguration);
    }

    public final SpeedingConfiguration getOssSpeedingConfiguration() {
        return this.ossSpeedingConfiguration;
    }

    public final SpeedingConfiguration getSpeedingConfiguration() {
        return this.speedingConfiguration;
    }

    public int hashCode() {
        return this.speedingConfiguration.hashCode() + (this.ossSpeedingConfiguration.hashCode() * 31);
    }

    public String toString() {
        return "SafetyEventsDetection(ossSpeedingConfiguration=" + this.ossSpeedingConfiguration + ", speedingConfiguration=" + this.speedingConfiguration + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
