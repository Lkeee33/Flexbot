package com.amazon.driversafety.enforcement.processors;

import com.amazon.driversafety.enforcement.ExtensionsKt;
import com.amazon.driversafety.enforcement.models.EnforcementSeverity;
import com.amazon.driversafety.enforcement.models.EnforcementSeverityLevel;
import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertpayload.TelemetryAlertPayloadKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeedingEnforcementProcessor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/driversafety/enforcement/processors/SpeedingConfiguration;", "", "speedThresholds", "", "Lcom/amazon/driversafety/enforcement/processors/SpeedRangeAndSeverity;", "<init>", "(Ljava/util/List;)V", "getEventSeverity", "Lcom/amazon/driversafety/enforcement/models/EnforcementSeverity;", TelemetryAlertPayloadKey.MAGNITUDE, "", "speedLimit", "minimumOverLimit", "severity", "Lcom/amazon/driversafety/enforcement/models/EnforcementSeverityLevel;", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SpeedingConfiguration {
    private final List<SpeedRangeAndSeverity> speedThresholds;

    public SpeedingConfiguration(List<SpeedRangeAndSeverity> speedThresholds) {
        Intrinsics.checkNotNullParameter(speedThresholds, "speedThresholds");
        this.speedThresholds = speedThresholds;
    }

    public final EnforcementSeverity getEventSeverity(double magnitude, double speedLimit) {
        for (SpeedRangeAndSeverity speedRangeAndSeverity : this.speedThresholds) {
            double dRoundToTwoPlaces = ExtensionsKt.roundToTwoPlaces(speedLimit);
            double dFlootToTwoPlaces = ExtensionsKt.flootToTwoPlaces(magnitude - speedLimit);
            if (dRoundToTwoPlaces >= ((Number) speedRangeAndSeverity.getSpeedLimitRange().getStart()).doubleValue() && dRoundToTwoPlaces <= ((Number) speedRangeAndSeverity.getSpeedLimitRange().getEndInclusive()).doubleValue() && dFlootToTwoPlaces >= ((Number) speedRangeAndSeverity.getOverLimitRange().getStart()).doubleValue() && dFlootToTwoPlaces <= ((Number) speedRangeAndSeverity.getOverLimitRange().getEndInclusive()).doubleValue()) {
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

    public final double minimumOverLimit(EnforcementSeverityLevel severity) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        double dDoubleValue = Double.MAX_VALUE;
        for (SpeedRangeAndSeverity speedRangeAndSeverity : this.speedThresholds) {
            EnforcementSeverity severity2 = speedRangeAndSeverity.getSeverity();
            if ((severity2 != null ? severity2.getSeverityLevel() : null) == severity && ((Number) speedRangeAndSeverity.getOverLimitRange().getStart()).doubleValue() < dDoubleValue) {
                dDoubleValue = ((Number) speedRangeAndSeverity.getOverLimitRange().getStart()).doubleValue();
            }
        }
        return dDoubleValue;
    }
}
