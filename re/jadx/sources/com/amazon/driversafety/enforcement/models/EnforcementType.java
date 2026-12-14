package com.amazon.driversafety.enforcement.models;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.driversafety.enforcement.R;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'HARD_BRAKING' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: EnforcementType.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001eB1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001f"}, d2 = {"Lcom/amazon/driversafety/enforcement/models/EnforcementType;", "", "label", "", MetricsConstants.DESCRIPTION, "id", "", ExtendedNewsfeedRow.PRIORITY, "<init>", "(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/Integer;)V", "getLabel", "()I", "getDescription", "getId", "()Ljava/lang/String;", "getPriority", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "HARD_ACCELERATION", "HARD_BRAKING", "HARD_CORNERING", "HARSH_HANDLING", "SPEEDING", "SEATBELT_OFF", "DISTRACTION", "SIGN_OR_SIGNAL_VIOLATION", "RISKY_MANEUVERS", "OCCLUSION", "PROPER_PARKING_SEQUENCE_VIOLATION", "SLIDING_DOOR_VIOLATION", "Companion", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EnforcementType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnforcementType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final EnforcementType DISTRACTION;
    public static final EnforcementType HARD_ACCELERATION = new EnforcementType("HARD_ACCELERATION", 0, R.string.enforcement_hardAcceleration_titleLabel, R.string.enforcement_hardAcceleration_descriptionLabel, null, null, 12, null);
    public static final EnforcementType HARD_BRAKING;
    public static final EnforcementType HARD_CORNERING;
    public static final EnforcementType HARSH_HANDLING;
    public static final EnforcementType OCCLUSION;
    public static final EnforcementType PROPER_PARKING_SEQUENCE_VIOLATION;
    public static final EnforcementType RISKY_MANEUVERS;
    public static final EnforcementType SEATBELT_OFF;
    public static final EnforcementType SIGN_OR_SIGNAL_VIOLATION;
    public static final EnforcementType SLIDING_DOOR_VIOLATION;
    public static final EnforcementType SPEEDING;
    private final int description;
    private final String id;
    private final int label;
    private final Integer priority;

    /* JADX INFO: compiled from: EnforcementType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/driversafety/enforcement/models/EnforcementType$Companion;", "", "<init>", "()V", "fromId", "Lcom/amazon/driversafety/enforcement/models/EnforcementType;", "id", "", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnforcementType fromId(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            for (EnforcementType enforcementType : EnforcementType.values()) {
                if (Intrinsics.areEqual(id, enforcementType.getId())) {
                    return enforcementType;
                }
            }
            return null;
        }
    }

    private static final /* synthetic */ EnforcementType[] $values() {
        return new EnforcementType[]{HARD_ACCELERATION, HARD_BRAKING, HARD_CORNERING, HARSH_HANDLING, SPEEDING, SEATBELT_OFF, DISTRACTION, SIGN_OR_SIGNAL_VIOLATION, RISKY_MANEUVERS, OCCLUSION, PROPER_PARKING_SEQUENCE_VIOLATION, SLIDING_DOOR_VIOLATION};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = null == true ? 1 : 0;
        HARD_BRAKING = new EnforcementType("HARD_BRAKING", 1, R.string.enforcement_hardBraking_titleLabel, R.string.enforcement_hardBraking_descriptionLabel, objArr, null, 12, null);
        HARD_CORNERING = new EnforcementType("HARD_CORNERING", 2, R.string.enforcement_hardCornering_titleLabel, R.string.enforcement_hardCornering_descriptionLabel, null == true ? 1 : 0, null, 12, null);
        HARSH_HANDLING = new EnforcementType("HARSH_HANDLING", 3, R.string.enforcement_harshHandling_titleLabel, R.string.enforcement_harshHandling_descriptionLabel, "hasHarshHandling", 1);
        SPEEDING = new EnforcementType("SPEEDING", 4, R.string.enforcement_speeding_titleLabel, R.string.enforcement_speeding_descriptionLabel, "hasSpeeding", 2);
        SEATBELT_OFF = new EnforcementType("SEATBELT_OFF", 5, R.string.enforcement_seatbeltOff_titleLabel, R.string.enforcement_seatbeltOff_descriptionLabel, "hasSeatBeltOff", 3);
        DISTRACTION = new EnforcementType("DISTRACTION", 6, R.string.enforcement_distraction_titleLabel, R.string.enforcement_distraction_descriptionLabel, "hasDistraction", 4);
        SIGN_OR_SIGNAL_VIOLATION = new EnforcementType("SIGN_OR_SIGNAL_VIOLATION", 7, R.string.enforcement_signOrSignalViolation_titleLabel, R.string.enforcement_signOrSignalViolation_descriptionLabel, "hasSignOrSignalViolation", 5);
        RISKY_MANEUVERS = new EnforcementType("RISKY_MANEUVERS", 8, R.string.enforcement_riskyManeuvers_titleLabel, R.string.enforcement_riskyManeuvers_descriptionLabel, "hasRiskyManeuvers", 6);
        OCCLUSION = new EnforcementType("OCCLUSION", 9, R.string.enforcement_occlusion_titleLabel, R.string.enforcement_occlusion_descriptionLabel, "hasOcclusion", 7);
        PROPER_PARKING_SEQUENCE_VIOLATION = new EnforcementType("PROPER_PARKING_SEQUENCE_VIOLATION", 10, R.string.enforcement_properParkingSequenceViolation_titleLabel, R.string.enforcement_properParkingSequenceViolation_descriptionLabel, "hasProperParkingSequenceViolation", 8);
        SLIDING_DOOR_VIOLATION = new EnforcementType("SLIDING_DOOR_VIOLATION", 11, R.string.enforcement_slidingDoorViolation_titleLabel, R.string.enforcement_slidingDoorViolation_descriptionLabel, "hasSlidingDoor", 9);
        EnforcementType[] enforcementTypeArr$values = $values();
        $VALUES = enforcementTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(enforcementTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private EnforcementType(String str, int i2, int i3, int i4, String str2, Integer num) {
        super(str, i2);
        this.label = i3;
        this.description = i4;
        this.id = str2;
        this.priority = num;
    }

    public /* synthetic */ EnforcementType(String str, int i2, int i3, int i4, String str2, Integer num, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, i3, i4, (i5 & 4) != 0 ? null : str2, (i5 & 8) != 0 ? null : num);
    }

    public static EnumEntries<EnforcementType> getEntries() {
        return $ENTRIES;
    }

    public static EnforcementType valueOf(String str) {
        return (EnforcementType) Enum.valueOf(EnforcementType.class, str);
    }

    public static EnforcementType[] values() {
        return (EnforcementType[]) $VALUES.clone();
    }

    public final int getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.id;
    }

    public final int getLabel() {
        return this.label;
    }

    public final Integer getPriority() {
        return this.priority;
    }
}
