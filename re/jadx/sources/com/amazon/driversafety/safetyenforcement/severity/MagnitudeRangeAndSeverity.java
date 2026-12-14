package com.amazon.driversafety.safetyenforcement.severity;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;

/* JADX INFO: compiled from: MagnitudeRangeAndSeverity.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/severity/MagnitudeRangeAndSeverity;", "", "range", "Lkotlin/ranges/ClosedRange;", "", "severity", "Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;", "<init>", "(Lkotlin/ranges/ClosedRange;Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;)V", "getRange", "()Lkotlin/ranges/ClosedRange;", "getSeverity", "()Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MagnitudeRangeAndSeverity {
    private final ClosedRange<Double> range;
    private final DriverSafetyEventSeverity severity;

    public MagnitudeRangeAndSeverity(ClosedRange<Double> range, DriverSafetyEventSeverity severity) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(severity, "severity");
        this.range = range;
        this.severity = severity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MagnitudeRangeAndSeverity copy$default(MagnitudeRangeAndSeverity magnitudeRangeAndSeverity, ClosedRange closedRange, DriverSafetyEventSeverity driverSafetyEventSeverity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            closedRange = magnitudeRangeAndSeverity.range;
        }
        if ((i2 & 2) != 0) {
            driverSafetyEventSeverity = magnitudeRangeAndSeverity.severity;
        }
        return magnitudeRangeAndSeverity.copy(closedRange, driverSafetyEventSeverity);
    }

    public final ClosedRange<Double> component1() {
        return this.range;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DriverSafetyEventSeverity getSeverity() {
        return this.severity;
    }

    public final MagnitudeRangeAndSeverity copy(ClosedRange<Double> range, DriverSafetyEventSeverity severity) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(severity, "severity");
        return new MagnitudeRangeAndSeverity(range, severity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagnitudeRangeAndSeverity)) {
            return false;
        }
        MagnitudeRangeAndSeverity magnitudeRangeAndSeverity = (MagnitudeRangeAndSeverity) other;
        return Intrinsics.areEqual(this.range, magnitudeRangeAndSeverity.range) && Intrinsics.areEqual(this.severity, magnitudeRangeAndSeverity.severity);
    }

    public final ClosedRange<Double> getRange() {
        return this.range;
    }

    public final DriverSafetyEventSeverity getSeverity() {
        return this.severity;
    }

    public int hashCode() {
        return this.severity.hashCode() + (this.range.hashCode() * 31);
    }

    public String toString() {
        return "MagnitudeRangeAndSeverity(range=" + this.range + ", severity=" + this.severity + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
