package com.amazon.driversafety.enforcement.service.safetyenforcement;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyEnforcementPayload.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SafeguardConfig;", "", "driverSafetyEnforcement", "Lcom/amazon/driversafety/enforcement/service/safetyenforcement/DriverSafetyEnforcement;", "driverSafetyTelemetry", "Lcom/amazon/driversafety/enforcement/service/safetyenforcement/DriverSafetyTelemetry;", "stationConfig", "Lcom/amazon/driversafety/enforcement/service/safetyenforcement/StationConfig;", "version", "", "<init>", "(Lcom/amazon/driversafety/enforcement/service/safetyenforcement/DriverSafetyEnforcement;Lcom/amazon/driversafety/enforcement/service/safetyenforcement/DriverSafetyTelemetry;Lcom/amazon/driversafety/enforcement/service/safetyenforcement/StationConfig;Ljava/lang/String;)V", "getDriverSafetyEnforcement", "()Lcom/amazon/driversafety/enforcement/service/safetyenforcement/DriverSafetyEnforcement;", "getDriverSafetyTelemetry", "()Lcom/amazon/driversafety/enforcement/service/safetyenforcement/DriverSafetyTelemetry;", "getStationConfig", "()Lcom/amazon/driversafety/enforcement/service/safetyenforcement/StationConfig;", "getVersion", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SafeguardConfig {
    private final DriverSafetyEnforcement driverSafetyEnforcement;
    private final DriverSafetyTelemetry driverSafetyTelemetry;
    private final StationConfig stationConfig;
    private final String version;

    public SafeguardConfig(DriverSafetyEnforcement driverSafetyEnforcement, DriverSafetyTelemetry driverSafetyTelemetry, StationConfig stationConfig, String version) {
        Intrinsics.checkNotNullParameter(driverSafetyEnforcement, "driverSafetyEnforcement");
        Intrinsics.checkNotNullParameter(driverSafetyTelemetry, "driverSafetyTelemetry");
        Intrinsics.checkNotNullParameter(stationConfig, "stationConfig");
        Intrinsics.checkNotNullParameter(version, "version");
        this.driverSafetyEnforcement = driverSafetyEnforcement;
        this.driverSafetyTelemetry = driverSafetyTelemetry;
        this.stationConfig = stationConfig;
        this.version = version;
    }

    public static /* synthetic */ SafeguardConfig copy$default(SafeguardConfig safeguardConfig, DriverSafetyEnforcement driverSafetyEnforcement, DriverSafetyTelemetry driverSafetyTelemetry, StationConfig stationConfig, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            driverSafetyEnforcement = safeguardConfig.driverSafetyEnforcement;
        }
        if ((i2 & 2) != 0) {
            driverSafetyTelemetry = safeguardConfig.driverSafetyTelemetry;
        }
        if ((i2 & 4) != 0) {
            stationConfig = safeguardConfig.stationConfig;
        }
        if ((i2 & 8) != 0) {
            str = safeguardConfig.version;
        }
        return safeguardConfig.copy(driverSafetyEnforcement, driverSafetyTelemetry, stationConfig, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DriverSafetyEnforcement getDriverSafetyEnforcement() {
        return this.driverSafetyEnforcement;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DriverSafetyTelemetry getDriverSafetyTelemetry() {
        return this.driverSafetyTelemetry;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StationConfig getStationConfig() {
        return this.stationConfig;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final SafeguardConfig copy(DriverSafetyEnforcement driverSafetyEnforcement, DriverSafetyTelemetry driverSafetyTelemetry, StationConfig stationConfig, String version) {
        Intrinsics.checkNotNullParameter(driverSafetyEnforcement, "driverSafetyEnforcement");
        Intrinsics.checkNotNullParameter(driverSafetyTelemetry, "driverSafetyTelemetry");
        Intrinsics.checkNotNullParameter(stationConfig, "stationConfig");
        Intrinsics.checkNotNullParameter(version, "version");
        return new SafeguardConfig(driverSafetyEnforcement, driverSafetyTelemetry, stationConfig, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SafeguardConfig)) {
            return false;
        }
        SafeguardConfig safeguardConfig = (SafeguardConfig) other;
        return Intrinsics.areEqual(this.driverSafetyEnforcement, safeguardConfig.driverSafetyEnforcement) && Intrinsics.areEqual(this.driverSafetyTelemetry, safeguardConfig.driverSafetyTelemetry) && Intrinsics.areEqual(this.stationConfig, safeguardConfig.stationConfig) && Intrinsics.areEqual(this.version, safeguardConfig.version);
    }

    public final DriverSafetyEnforcement getDriverSafetyEnforcement() {
        return this.driverSafetyEnforcement;
    }

    public final DriverSafetyTelemetry getDriverSafetyTelemetry() {
        return this.driverSafetyTelemetry;
    }

    public final StationConfig getStationConfig() {
        return this.stationConfig;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.version.hashCode() + ((this.stationConfig.hashCode() + ((this.driverSafetyTelemetry.hashCode() + (this.driverSafetyEnforcement.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "SafeguardConfig(driverSafetyEnforcement=" + this.driverSafetyEnforcement + ", driverSafetyTelemetry=" + this.driverSafetyTelemetry + ", stationConfig=" + this.stationConfig + ", version=" + this.version + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
