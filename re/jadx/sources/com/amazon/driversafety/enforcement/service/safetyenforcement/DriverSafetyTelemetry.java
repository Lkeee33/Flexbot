package com.amazon.driversafety.enforcement.service.safetyenforcement;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyEnforcementPayload.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/driversafety/enforcement/service/safetyenforcement/DriverSafetyTelemetry;", "", "dataCollection", "Lcom/amazon/driversafety/enforcement/service/safetyenforcement/DriverSafetyEnforcement;", "safetyEventsDetection", "Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SafetyEventsDetection;", "<init>", "(Lcom/amazon/driversafety/enforcement/service/safetyenforcement/DriverSafetyEnforcement;Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SafetyEventsDetection;)V", "getDataCollection", "()Lcom/amazon/driversafety/enforcement/service/safetyenforcement/DriverSafetyEnforcement;", "getSafetyEventsDetection", "()Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SafetyEventsDetection;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriverSafetyTelemetry {
    private final DriverSafetyEnforcement dataCollection;
    private final SafetyEventsDetection safetyEventsDetection;

    public DriverSafetyTelemetry(DriverSafetyEnforcement dataCollection, SafetyEventsDetection safetyEventsDetection) {
        Intrinsics.checkNotNullParameter(dataCollection, "dataCollection");
        Intrinsics.checkNotNullParameter(safetyEventsDetection, "safetyEventsDetection");
        this.dataCollection = dataCollection;
        this.safetyEventsDetection = safetyEventsDetection;
    }

    public static /* synthetic */ DriverSafetyTelemetry copy$default(DriverSafetyTelemetry driverSafetyTelemetry, DriverSafetyEnforcement driverSafetyEnforcement, SafetyEventsDetection safetyEventsDetection, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            driverSafetyEnforcement = driverSafetyTelemetry.dataCollection;
        }
        if ((i2 & 2) != 0) {
            safetyEventsDetection = driverSafetyTelemetry.safetyEventsDetection;
        }
        return driverSafetyTelemetry.copy(driverSafetyEnforcement, safetyEventsDetection);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DriverSafetyEnforcement getDataCollection() {
        return this.dataCollection;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SafetyEventsDetection getSafetyEventsDetection() {
        return this.safetyEventsDetection;
    }

    public final DriverSafetyTelemetry copy(DriverSafetyEnforcement dataCollection, SafetyEventsDetection safetyEventsDetection) {
        Intrinsics.checkNotNullParameter(dataCollection, "dataCollection");
        Intrinsics.checkNotNullParameter(safetyEventsDetection, "safetyEventsDetection");
        return new DriverSafetyTelemetry(dataCollection, safetyEventsDetection);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriverSafetyTelemetry)) {
            return false;
        }
        DriverSafetyTelemetry driverSafetyTelemetry = (DriverSafetyTelemetry) other;
        return Intrinsics.areEqual(this.dataCollection, driverSafetyTelemetry.dataCollection) && Intrinsics.areEqual(this.safetyEventsDetection, driverSafetyTelemetry.safetyEventsDetection);
    }

    public final DriverSafetyEnforcement getDataCollection() {
        return this.dataCollection;
    }

    public final SafetyEventsDetection getSafetyEventsDetection() {
        return this.safetyEventsDetection;
    }

    public int hashCode() {
        return this.safetyEventsDetection.hashCode() + (this.dataCollection.hashCode() * 31);
    }

    public String toString() {
        return "DriverSafetyTelemetry(dataCollection=" + this.dataCollection + ", safetyEventsDetection=" + this.safetyEventsDetection + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
