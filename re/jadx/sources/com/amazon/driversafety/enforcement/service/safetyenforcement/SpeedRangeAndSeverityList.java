package com.amazon.driversafety.enforcement.service.safetyenforcement;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyEnforcementPayload.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SpeedRangeAndSeverityList;", "", "overLimitRange", "Lcom/amazon/driversafety/enforcement/service/safetyenforcement/LimitRange;", "severity", "Lcom/amazon/driversafety/enforcement/service/safetyenforcement/Severity;", "speedLimitRange", "<init>", "(Lcom/amazon/driversafety/enforcement/service/safetyenforcement/LimitRange;Lcom/amazon/driversafety/enforcement/service/safetyenforcement/Severity;Lcom/amazon/driversafety/enforcement/service/safetyenforcement/LimitRange;)V", "getOverLimitRange", "()Lcom/amazon/driversafety/enforcement/service/safetyenforcement/LimitRange;", "getSeverity", "()Lcom/amazon/driversafety/enforcement/service/safetyenforcement/Severity;", "getSpeedLimitRange", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SpeedRangeAndSeverityList {
    private final LimitRange overLimitRange;
    private final Severity severity;
    private final LimitRange speedLimitRange;

    public SpeedRangeAndSeverityList(LimitRange overLimitRange, Severity severity, LimitRange speedLimitRange) {
        Intrinsics.checkNotNullParameter(overLimitRange, "overLimitRange");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(speedLimitRange, "speedLimitRange");
        this.overLimitRange = overLimitRange;
        this.severity = severity;
        this.speedLimitRange = speedLimitRange;
    }

    public static /* synthetic */ SpeedRangeAndSeverityList copy$default(SpeedRangeAndSeverityList speedRangeAndSeverityList, LimitRange limitRange, Severity severity, LimitRange limitRange2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            limitRange = speedRangeAndSeverityList.overLimitRange;
        }
        if ((i2 & 2) != 0) {
            severity = speedRangeAndSeverityList.severity;
        }
        if ((i2 & 4) != 0) {
            limitRange2 = speedRangeAndSeverityList.speedLimitRange;
        }
        return speedRangeAndSeverityList.copy(limitRange, severity, limitRange2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LimitRange getOverLimitRange() {
        return this.overLimitRange;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Severity getSeverity() {
        return this.severity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LimitRange getSpeedLimitRange() {
        return this.speedLimitRange;
    }

    public final SpeedRangeAndSeverityList copy(LimitRange overLimitRange, Severity severity, LimitRange speedLimitRange) {
        Intrinsics.checkNotNullParameter(overLimitRange, "overLimitRange");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(speedLimitRange, "speedLimitRange");
        return new SpeedRangeAndSeverityList(overLimitRange, severity, speedLimitRange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedRangeAndSeverityList)) {
            return false;
        }
        SpeedRangeAndSeverityList speedRangeAndSeverityList = (SpeedRangeAndSeverityList) other;
        return Intrinsics.areEqual(this.overLimitRange, speedRangeAndSeverityList.overLimitRange) && this.severity == speedRangeAndSeverityList.severity && Intrinsics.areEqual(this.speedLimitRange, speedRangeAndSeverityList.speedLimitRange);
    }

    public final LimitRange getOverLimitRange() {
        return this.overLimitRange;
    }

    public final Severity getSeverity() {
        return this.severity;
    }

    public final LimitRange getSpeedLimitRange() {
        return this.speedLimitRange;
    }

    public int hashCode() {
        return this.speedLimitRange.hashCode() + ((this.severity.hashCode() + (this.overLimitRange.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "SpeedRangeAndSeverityList(overLimitRange=" + this.overLimitRange + ", severity=" + this.severity + ", speedLimitRange=" + this.speedLimitRange + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
