package com.amazon.driversafety.safetyenforcement.severity.config;

import com.amazon.driversafety.safetyenforcement.ExtensionsKt;
import com.amazon.driversafety.safetyenforcement.UtilsKt;
import com.amazon.driversafety.safetyenforcement.severity.DriverSafetyEventSeverity;
import com.amazon.driversafety.safetyenforcement.severity.DriverSafetyEventSeverityLevel;
import com.amazon.driversafety.safetyenforcement.severity.MagnitudeRangeAndSeverity;
import com.amazon.driversafety.telematics.event.SafetyEventType;
import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertpayload.TelemetryAlertPayloadKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt__RangesKt;

/* JADX INFO: compiled from: HardCorneringSeverityConfiguration.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000bR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/severity/config/HardCorneringSeverityConfiguration;", "", "magnitudeRangeAndSeverity", "", "Lcom/amazon/driversafety/safetyenforcement/severity/MagnitudeRangeAndSeverity;", "<init>", "(Ljava/util/List;)V", "getEventSeverity", "Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;", TelemetryAlertPayloadKey.MAGNITUDE, "", "getEventSeverity$DriverSafetyEnforcement_Android_release", "Companion", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HardCorneringSeverityConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<MagnitudeRangeAndSeverity> magnitudeRangeAndSeverity;

    /* JADX INFO: compiled from: HardCorneringSeverityConfiguration.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/severity/config/HardCorneringSeverityConfiguration$Companion;", "", "<init>", "()V", "hardCodedConfiguration", "Lcom/amazon/driversafety/safetyenforcement/severity/config/HardCorneringSeverityConfiguration;", "hardCodedConfiguration$DriverSafetyEnforcement_Android_release", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HardCorneringSeverityConfiguration hardCodedConfiguration$DriverSafetyEnforcement_Android_release() {
            SafetyEventType safetyEventType = SafetyEventType.HardCornering;
            DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel = DriverSafetyEventSeverityLevel.MODERATE;
            int iPointsForTypeAndSeverity = UtilsKt.pointsForTypeAndSeverity(safetyEventType, driverSafetyEventSeverityLevel);
            DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel2 = DriverSafetyEventSeverityLevel.SEVERE;
            return new HardCorneringSeverityConfiguration(CollectionsKt__CollectionsKt.listOf((Object[]) new MagnitudeRangeAndSeverity[]{new MagnitudeRangeAndSeverity(RangesKt__RangesKt.rangeTo(0.4d, 0.55d), new DriverSafetyEventSeverity(Integer.valueOf(iPointsForTypeAndSeverity), driverSafetyEventSeverityLevel)), new MagnitudeRangeAndSeverity(RangesKt__RangesKt.rangeTo(0.56d, 5.0d), new DriverSafetyEventSeverity(Integer.valueOf(UtilsKt.pointsForTypeAndSeverity(safetyEventType, driverSafetyEventSeverityLevel2)), driverSafetyEventSeverityLevel2))}));
        }
    }

    public HardCorneringSeverityConfiguration(List<MagnitudeRangeAndSeverity> magnitudeRangeAndSeverity) {
        Intrinsics.checkNotNullParameter(magnitudeRangeAndSeverity, "magnitudeRangeAndSeverity");
        this.magnitudeRangeAndSeverity = magnitudeRangeAndSeverity;
    }

    public final DriverSafetyEventSeverity getEventSeverity$DriverSafetyEnforcement_Android_release(double magnitude) {
        for (MagnitudeRangeAndSeverity magnitudeRangeAndSeverity : this.magnitudeRangeAndSeverity) {
            double dRound = ExtensionsKt.round(Math.abs(magnitude), 2);
            if (dRound >= ((Number) magnitudeRangeAndSeverity.getRange().getStart()).doubleValue() && dRound <= ((Number) magnitudeRangeAndSeverity.getRange().getEndInclusive()).doubleValue()) {
                return magnitudeRangeAndSeverity.getSeverity();
            }
        }
        return null;
    }
}
