package com.amazon.driversafety.safetyenforcement.severity;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;

/* JADX INFO: compiled from: SpeedRangeAndSeverity.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/severity/SpeedRangeAndSeverity;", "", "speedLimitRange", "Lkotlin/ranges/ClosedRange;", "", "overLimitRange", "severity", "Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;", "<init>", "(Lkotlin/ranges/ClosedRange;Lkotlin/ranges/ClosedRange;Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;)V", "getSpeedLimitRange", "()Lkotlin/ranges/ClosedRange;", "getOverLimitRange", "getSeverity", "()Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SpeedRangeAndSeverity {
    private final ClosedRange<Double> overLimitRange;
    private final DriverSafetyEventSeverity severity;
    private final ClosedRange<Double> speedLimitRange;

    public SpeedRangeAndSeverity(ClosedRange<Double> speedLimitRange, ClosedRange<Double> overLimitRange, DriverSafetyEventSeverity severity) {
        Intrinsics.checkNotNullParameter(speedLimitRange, "speedLimitRange");
        Intrinsics.checkNotNullParameter(overLimitRange, "overLimitRange");
        Intrinsics.checkNotNullParameter(severity, "severity");
        this.speedLimitRange = speedLimitRange;
        this.overLimitRange = overLimitRange;
        this.severity = severity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpeedRangeAndSeverity copy$default(SpeedRangeAndSeverity speedRangeAndSeverity, ClosedRange closedRange, ClosedRange closedRange2, DriverSafetyEventSeverity driverSafetyEventSeverity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            closedRange = speedRangeAndSeverity.speedLimitRange;
        }
        if ((i2 & 2) != 0) {
            closedRange2 = speedRangeAndSeverity.overLimitRange;
        }
        if ((i2 & 4) != 0) {
            driverSafetyEventSeverity = speedRangeAndSeverity.severity;
        }
        return speedRangeAndSeverity.copy(closedRange, closedRange2, driverSafetyEventSeverity);
    }

    public final ClosedRange<Double> component1() {
        return this.speedLimitRange;
    }

    public final ClosedRange<Double> component2() {
        return this.overLimitRange;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DriverSafetyEventSeverity getSeverity() {
        return this.severity;
    }

    public final SpeedRangeAndSeverity copy(ClosedRange<Double> speedLimitRange, ClosedRange<Double> overLimitRange, DriverSafetyEventSeverity severity) {
        Intrinsics.checkNotNullParameter(speedLimitRange, "speedLimitRange");
        Intrinsics.checkNotNullParameter(overLimitRange, "overLimitRange");
        Intrinsics.checkNotNullParameter(severity, "severity");
        return new SpeedRangeAndSeverity(speedLimitRange, overLimitRange, severity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedRangeAndSeverity)) {
            return false;
        }
        SpeedRangeAndSeverity speedRangeAndSeverity = (SpeedRangeAndSeverity) other;
        return Intrinsics.areEqual(this.speedLimitRange, speedRangeAndSeverity.speedLimitRange) && Intrinsics.areEqual(this.overLimitRange, speedRangeAndSeverity.overLimitRange) && Intrinsics.areEqual(this.severity, speedRangeAndSeverity.severity);
    }

    public final ClosedRange<Double> getOverLimitRange() {
        return this.overLimitRange;
    }

    public final DriverSafetyEventSeverity getSeverity() {
        return this.severity;
    }

    public final ClosedRange<Double> getSpeedLimitRange() {
        return this.speedLimitRange;
    }

    public int hashCode() {
        return this.severity.hashCode() + ((this.overLimitRange.hashCode() + (this.speedLimitRange.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "SpeedRangeAndSeverity(speedLimitRange=" + this.speedLimitRange + ", overLimitRange=" + this.overLimitRange + ", severity=" + this.severity + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
