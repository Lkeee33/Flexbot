package com.amazon.safeguard.enforcement;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Enforcement.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Lcom/amazon/safeguard/enforcement/EnforcementType;", "", "id", "", ExtendedNewsfeedRow.PRIORITY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "getPriority", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "HARSH_HANDLING", "SPEEDING", "SEAT_BELT_OFF", "DISTRACTION", "SIGN_OR_SIGNAL_VIOLATION", "RISKY_MANEUVERS", "OCCLUSION", "PROPER_PARKING_SEQUENCE_VIOLATION", "SLIDING_DOOR_VIOLATION", "REVERSE_SPEEDING", "U_TURN", "HARD_TURN", "ROADSIDE_PARKING", "MODERATE_ROLLING_STOP", "enforcement-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum EnforcementType {
    HARSH_HANDLING("hasHarshHandling", 1),
    SPEEDING("hasSpeeding", 2),
    SEAT_BELT_OFF("hasSeatBeltOff", 3),
    DISTRACTION("hasDistraction", 4),
    SIGN_OR_SIGNAL_VIOLATION("hasSignOrSignalViolation", 5),
    RISKY_MANEUVERS("hasRiskyManeuvers", 6),
    OCCLUSION("hasOcclusion", 7),
    PROPER_PARKING_SEQUENCE_VIOLATION("hasProperParkingSequenceViolation", 8),
    SLIDING_DOOR_VIOLATION("hasSlidingDoor", 10),
    REVERSE_SPEEDING("hasReverseSpeeding", 11),
    U_TURN("hasUTurn", 12),
    HARD_TURN("hasHardTurn", 13),
    ROADSIDE_PARKING("hasRoadsideParking", 14),
    MODERATE_ROLLING_STOP("hasModerateRollingStop", 15);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String id;
    private final Integer priority;

    EnforcementType(String str, Integer num) {
        this.id = str;
        this.priority = num;
    }

    /* synthetic */ EnforcementType(String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : num);
    }

    public static EnumEntries<EnforcementType> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getPriority() {
        return this.priority;
    }
}
