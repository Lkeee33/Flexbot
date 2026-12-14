package com.amazon.driversafety.safetyenforcement.enforcement;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverSafetyEnforcementType.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB!\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcementType;", "", "id", "", ExtendedNewsfeedRow.PRIORITY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "getPriority", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "HARD_ACCELERATION", "HARD_BRAKING", "HARD_CORNERING", "HARSH_HANDLING", "SPEEDING", "SEAT_BELT_OFF", "DISTRACTION", "SIGN_OR_SIGNAL_VIOLATION", "RISKY_MANEUVERS", "OCCLUSION", "PROPER_PARKING_SEQUENCE_VIOLATION", "SLIDING_DOOR_VIOLATION", "REAL_TIME_PROPER_PARKING_SEQUENCE_VIOLATION", "Companion", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DriverSafetyEnforcementType {
    HARD_ACCELERATION("SafeguardHardAcceleration", 99),
    HARD_BRAKING("SafeguardHardBraking", 99),
    HARD_CORNERING("SafeguardHardCornering", 99),
    HARSH_HANDLING("hasHarshHandling", 1),
    SPEEDING("hasSpeeding", 2),
    SEAT_BELT_OFF("hasSeatBeltOff", 3),
    DISTRACTION("hasDistraction", 4),
    SIGN_OR_SIGNAL_VIOLATION("hasSignOrSignalViolation", 5),
    RISKY_MANEUVERS("hasRiskyManeuvers", 6),
    OCCLUSION("hasOcclusion", 7),
    PROPER_PARKING_SEQUENCE_VIOLATION("hasProperParkingSequenceViolation", 8),
    SLIDING_DOOR_VIOLATION("hasSlidingDoor", 10),
    REAL_TIME_PROPER_PARKING_SEQUENCE_VIOLATION("hasRealTimeProperParkingSequenceViolation", 9);

    private final String id;
    private final Integer priority;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: DriverSafetyEnforcementType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcementType$Companion;", "", "<init>", "()V", "fromId", "Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcementType;", "id", "", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DriverSafetyEnforcementType fromId(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            for (DriverSafetyEnforcementType driverSafetyEnforcementType : DriverSafetyEnforcementType.values()) {
                if (Intrinsics.areEqual(id, driverSafetyEnforcementType.getId())) {
                    return driverSafetyEnforcementType;
                }
            }
            return null;
        }
    }

    DriverSafetyEnforcementType(String str, Integer num) {
        this.id = str;
        this.priority = num;
    }

    /* synthetic */ DriverSafetyEnforcementType(String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : num);
    }

    public static EnumEntries<DriverSafetyEnforcementType> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getPriority() {
        return this.priority;
    }
}
