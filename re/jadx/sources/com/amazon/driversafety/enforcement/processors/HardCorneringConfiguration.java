package com.amazon.driversafety.enforcement.processors;

import com.amazon.driversafety.enforcement.ExtensionsKt;
import com.amazon.driversafety.enforcement.models.EnforcementKt;
import com.amazon.driversafety.enforcement.models.EnforcementSeverity;
import com.amazon.driversafety.enforcement.models.EnforcementSeverityLevel;
import com.amazon.driversafety.enforcement.models.EnforcementType;
import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertpayload.TelemetryAlertPayloadKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;

/* JADX INFO: compiled from: HardCorneringEnforcementProcessor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/driversafety/enforcement/processors/HardCorneringConfiguration;", "", "magnitudeRangeAndSeverity", "", "Lcom/amazon/driversafety/enforcement/processors/MagnitudeRangeAndSeverity;", "<init>", "(Ljava/util/List;)V", "getEventSeverity", "Lcom/amazon/driversafety/enforcement/models/EnforcementSeverity;", TelemetryAlertPayloadKey.MAGNITUDE, "", "Companion", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HardCorneringConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<MagnitudeRangeAndSeverity> magnitudeRangeAndSeverity;

    /* JADX INFO: compiled from: HardCorneringEnforcementProcessor.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/driversafety/enforcement/processors/HardCorneringConfiguration$Companion;", "", "<init>", "()V", "hardCodedConfiguration", "Lcom/amazon/driversafety/enforcement/processors/HardCorneringConfiguration;", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HardCorneringConfiguration hardCodedConfiguration() {
            ClosedFloatingPointRange<Double> closedFloatingPointRangeRangeTo = RangesKt__RangesKt.rangeTo(0.4d, 0.55d);
            EnforcementType enforcementType = EnforcementType.HARD_CORNERING;
            EnforcementSeverityLevel enforcementSeverityLevel = EnforcementSeverityLevel.MODERATE;
            MagnitudeRangeAndSeverity magnitudeRangeAndSeverity = new MagnitudeRangeAndSeverity(closedFloatingPointRangeRangeTo, new EnforcementSeverity(EnforcementKt.pointsForEnforcementTypeAndSeverity(enforcementType, enforcementSeverityLevel), enforcementSeverityLevel));
            ClosedFloatingPointRange<Double> closedFloatingPointRangeRangeTo2 = RangesKt__RangesKt.rangeTo(0.56d, 5.0d);
            EnforcementSeverityLevel enforcementSeverityLevel2 = EnforcementSeverityLevel.SEVERE;
            return new HardCorneringConfiguration(CollectionsKt__CollectionsKt.listOf((Object[]) new MagnitudeRangeAndSeverity[]{magnitudeRangeAndSeverity, new MagnitudeRangeAndSeverity(closedFloatingPointRangeRangeTo2, new EnforcementSeverity(EnforcementKt.pointsForEnforcementTypeAndSeverity(enforcementType, enforcementSeverityLevel2), enforcementSeverityLevel2))}));
        }
    }

    public HardCorneringConfiguration(List<MagnitudeRangeAndSeverity> magnitudeRangeAndSeverity) {
        Intrinsics.checkNotNullParameter(magnitudeRangeAndSeverity, "magnitudeRangeAndSeverity");
        this.magnitudeRangeAndSeverity = magnitudeRangeAndSeverity;
    }

    public final EnforcementSeverity getEventSeverity(double magnitude) {
        for (MagnitudeRangeAndSeverity magnitudeRangeAndSeverity : this.magnitudeRangeAndSeverity) {
            double dRoundToTwoPlaces = ExtensionsKt.roundToTwoPlaces(Math.abs(magnitude));
            if (dRoundToTwoPlaces >= ((Number) magnitudeRangeAndSeverity.getRange().getStart()).doubleValue() && dRoundToTwoPlaces <= ((Number) magnitudeRangeAndSeverity.getRange().getEndInclusive()).doubleValue()) {
                return magnitudeRangeAndSeverity.getSeverity();
            }
        }
        return null;
    }
}
