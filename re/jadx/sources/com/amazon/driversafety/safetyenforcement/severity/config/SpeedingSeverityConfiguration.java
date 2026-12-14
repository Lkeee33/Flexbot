package com.amazon.driversafety.safetyenforcement.severity.config;

import com.amazon.driversafety.safetyenforcement.ExtensionsKt;
import com.amazon.driversafety.safetyenforcement.UtilsKt;
import com.amazon.driversafety.safetyenforcement.severity.DriverSafetyEventSeverity;
import com.amazon.driversafety.safetyenforcement.severity.DriverSafetyEventSeverityLevel;
import com.amazon.driversafety.safetyenforcement.severity.SpeedRangeAndSeverity;
import com.amazon.driversafety.telematics.event.SafetyEventType;
import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertpayload.TelemetryAlertPayloadKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt__RangesKt;

/* JADX INFO: compiled from: SpeedingSeverityConfiguration.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0002\b\fJ\u0006\u0010\r\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/severity/config/SpeedingSeverityConfiguration;", "", "speedThresholds", "", "Lcom/amazon/driversafety/safetyenforcement/severity/SpeedRangeAndSeverity;", "<init>", "(Ljava/util/List;)V", "getEventSeverity", "Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;", TelemetryAlertPayloadKey.MAGNITUDE, "", "speedLimit", "getEventSeverity$DriverSafetyEnforcement_Android_release", "minimumOverLimit", "severity", "Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverityLevel;", "Companion", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SpeedingSeverityConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<SpeedRangeAndSeverity> speedThresholds;

    /* JADX INFO: compiled from: SpeedingSeverityConfiguration.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/severity/config/SpeedingSeverityConfiguration$Companion;", "", "<init>", "()V", "hardCodedConfiguration", "Lcom/amazon/driversafety/safetyenforcement/severity/config/SpeedingSeverityConfiguration;", "ossConfiguration", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SpeedingSeverityConfiguration hardCodedConfiguration() {
            SafetyEventType safetyEventType = SafetyEventType.AbsoluteSpeed;
            DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel = DriverSafetyEventSeverityLevel.LOW;
            int iPointsForTypeAndSeverity = UtilsKt.pointsForTypeAndSeverity(safetyEventType, driverSafetyEventSeverityLevel);
            DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel2 = DriverSafetyEventSeverityLevel.MODERATE;
            int iPointsForTypeAndSeverity2 = UtilsKt.pointsForTypeAndSeverity(safetyEventType, driverSafetyEventSeverityLevel2);
            DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel3 = DriverSafetyEventSeverityLevel.SEVERE;
            int iPointsForTypeAndSeverity3 = UtilsKt.pointsForTypeAndSeverity(safetyEventType, driverSafetyEventSeverityLevel3);
            return new SpeedingSeverityConfiguration(CollectionsKt__CollectionsKt.listOf((Object[]) new SpeedRangeAndSeverity[]{new SpeedRangeAndSeverity(RangesKt__RangesKt.rangeTo(2.24d, 17.87d), RangesKt__RangesKt.rangeTo(0.45d, 2.67d), new DriverSafetyEventSeverity(Integer.valueOf(iPointsForTypeAndSeverity), driverSafetyEventSeverityLevel)), new SpeedRangeAndSeverity(RangesKt__RangesKt.rangeTo(17.88d, Double.MAX_VALUE), RangesKt__RangesKt.rangeTo(0.45d, 4.91d), new DriverSafetyEventSeverity(Integer.valueOf(iPointsForTypeAndSeverity), driverSafetyEventSeverityLevel)), new SpeedRangeAndSeverity(RangesKt__RangesKt.rangeTo(2.24d, 8.93d), RangesKt__RangesKt.rangeTo(2.68d, 4.46d), new DriverSafetyEventSeverity(Integer.valueOf(iPointsForTypeAndSeverity2), driverSafetyEventSeverityLevel2)), new SpeedRangeAndSeverity(RangesKt__RangesKt.rangeTo(8.94d, 17.87d), RangesKt__RangesKt.rangeTo(2.68d, 6.69d), new DriverSafetyEventSeverity(Integer.valueOf(iPointsForTypeAndSeverity2), driverSafetyEventSeverityLevel2)), new SpeedRangeAndSeverity(RangesKt__RangesKt.rangeTo(17.88d, Double.MAX_VALUE), RangesKt__RangesKt.rangeTo(4.92d, 6.69d), new DriverSafetyEventSeverity(Integer.valueOf(iPointsForTypeAndSeverity2), driverSafetyEventSeverityLevel2)), new SpeedRangeAndSeverity(RangesKt__RangesKt.rangeTo(2.24d, 8.93d), RangesKt__RangesKt.rangeTo(4.47d, Double.MAX_VALUE), new DriverSafetyEventSeverity(Integer.valueOf(iPointsForTypeAndSeverity3), driverSafetyEventSeverityLevel3)), new SpeedRangeAndSeverity(RangesKt__RangesKt.rangeTo(8.94d, Double.MAX_VALUE), RangesKt__RangesKt.rangeTo(6.7d, Double.MAX_VALUE), new DriverSafetyEventSeverity(Integer.valueOf(iPointsForTypeAndSeverity3), driverSafetyEventSeverityLevel3))}));
        }

        public final SpeedingSeverityConfiguration ossConfiguration() {
            SafetyEventType safetyEventType = SafetyEventType.AbsoluteSpeed;
            DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel = DriverSafetyEventSeverityLevel.LOW;
            int iPointsForTypeAndSeverity = UtilsKt.pointsForTypeAndSeverity(safetyEventType, driverSafetyEventSeverityLevel);
            DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel2 = DriverSafetyEventSeverityLevel.MODERATE;
            int iPointsForTypeAndSeverity2 = UtilsKt.pointsForTypeAndSeverity(safetyEventType, driverSafetyEventSeverityLevel2);
            DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel3 = DriverSafetyEventSeverityLevel.SEVERE;
            return new SpeedingSeverityConfiguration(CollectionsKt__CollectionsKt.listOf((Object[]) new SpeedRangeAndSeverity[]{new SpeedRangeAndSeverity(RangesKt__RangesKt.rangeTo(0.0d, Double.MAX_VALUE), RangesKt__RangesKt.rangeTo(2.24d, 4.46d), new DriverSafetyEventSeverity(Integer.valueOf(iPointsForTypeAndSeverity), driverSafetyEventSeverityLevel)), new SpeedRangeAndSeverity(RangesKt__RangesKt.rangeTo(0.0d, Double.MAX_VALUE), RangesKt__RangesKt.rangeTo(4.47d, 6.69d), new DriverSafetyEventSeverity(Integer.valueOf(iPointsForTypeAndSeverity2), driverSafetyEventSeverityLevel2)), new SpeedRangeAndSeverity(RangesKt__RangesKt.rangeTo(0.0d, Double.MAX_VALUE), RangesKt__RangesKt.rangeTo(6.7d, Double.MAX_VALUE), new DriverSafetyEventSeverity(Integer.valueOf(UtilsKt.pointsForTypeAndSeverity(safetyEventType, driverSafetyEventSeverityLevel3)), driverSafetyEventSeverityLevel3))}));
        }
    }

    public SpeedingSeverityConfiguration(List<SpeedRangeAndSeverity> speedThresholds) {
        Intrinsics.checkNotNullParameter(speedThresholds, "speedThresholds");
        this.speedThresholds = speedThresholds;
    }

    public final DriverSafetyEventSeverity getEventSeverity$DriverSafetyEnforcement_Android_release(double magnitude, double speedLimit) {
        for (SpeedRangeAndSeverity speedRangeAndSeverity : this.speedThresholds) {
            double dRound = ExtensionsKt.round(speedLimit, 2);
            double dFloor = ExtensionsKt.floor(magnitude - dRound, 2);
            if (dRound >= ((Number) speedRangeAndSeverity.getSpeedLimitRange().getStart()).doubleValue() && dRound <= ((Number) speedRangeAndSeverity.getSpeedLimitRange().getEndInclusive()).doubleValue() && dFloor >= ((Number) speedRangeAndSeverity.getOverLimitRange().getStart()).doubleValue() && dFloor <= ((Number) speedRangeAndSeverity.getOverLimitRange().getEndInclusive()).doubleValue()) {
                return speedRangeAndSeverity.getSeverity();
            }
        }
        return null;
    }

    public final double minimumOverLimit() {
        double dDoubleValue = Double.MAX_VALUE;
        for (SpeedRangeAndSeverity speedRangeAndSeverity : this.speedThresholds) {
            if (((Number) speedRangeAndSeverity.getOverLimitRange().getStart()).doubleValue() < dDoubleValue) {
                dDoubleValue = ((Number) speedRangeAndSeverity.getOverLimitRange().getStart()).doubleValue();
            }
        }
        return dDoubleValue;
    }

    public final double minimumOverLimit(DriverSafetyEventSeverityLevel severity) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        double dDoubleValue = Double.MAX_VALUE;
        for (SpeedRangeAndSeverity speedRangeAndSeverity : this.speedThresholds) {
            if (speedRangeAndSeverity.getSeverity().getSeverityLevel() == severity && ((Number) speedRangeAndSeverity.getOverLimitRange().getStart()).doubleValue() < dDoubleValue) {
                dDoubleValue = ((Number) speedRangeAndSeverity.getOverLimitRange().getStart()).doubleValue();
            }
        }
        return dDoubleValue;
    }
}
