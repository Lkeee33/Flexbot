package com.amazon.driversafety.rabbit.enforcement.models;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.driversafety.rabbit.enforcement.R;
import com.amazon.driversafety.safetyenforcement.enforcement.DriverSafetyEnforcementType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnforcementType.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, d2 = {"label", "", "Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcementType;", MetricsConstants.DESCRIPTION, "RabbitSafetyEnforcementIntegration-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EnforcementTypeKt {

    /* JADX INFO: compiled from: EnforcementType.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DriverSafetyEnforcementType.values().length];
            try {
                iArr[DriverSafetyEnforcementType.HARD_ACCELERATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DriverSafetyEnforcementType.HARD_BRAKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DriverSafetyEnforcementType.HARD_CORNERING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DriverSafetyEnforcementType.HARSH_HANDLING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DriverSafetyEnforcementType.SPEEDING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DriverSafetyEnforcementType.SEAT_BELT_OFF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DriverSafetyEnforcementType.DISTRACTION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[DriverSafetyEnforcementType.SIGN_OR_SIGNAL_VIOLATION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[DriverSafetyEnforcementType.RISKY_MANEUVERS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[DriverSafetyEnforcementType.OCCLUSION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[DriverSafetyEnforcementType.PROPER_PARKING_SEQUENCE_VIOLATION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[DriverSafetyEnforcementType.REAL_TIME_PROPER_PARKING_SEQUENCE_VIOLATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[DriverSafetyEnforcementType.SLIDING_DOOR_VIOLATION.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int description(DriverSafetyEnforcementType driverSafetyEnforcementType) {
        Intrinsics.checkNotNullParameter(driverSafetyEnforcementType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[driverSafetyEnforcementType.ordinal()]) {
            case 1:
                return R.string.enforcement_hardAcceleration_descriptionLabel;
            case 2:
                return R.string.enforcement_hardBraking_descriptionLabel;
            case 3:
                return R.string.enforcement_hardCornering_descriptionLabel;
            case 4:
                return R.string.enforcement_harshHandling_descriptionLabel;
            case 5:
                return R.string.enforcement_speeding_descriptionLabel;
            case 6:
                return R.string.enforcement_seatbeltOff_descriptionLabel;
            case 7:
                return R.string.enforcement_distraction_descriptionLabel;
            case 8:
                return R.string.enforcement_signOrSignalViolation_descriptionLabel;
            case 9:
                return R.string.enforcement_riskyManeuvers_descriptionLabel;
            case 10:
                return R.string.enforcement_occlusion_descriptionLabel;
            case 11:
                return R.string.enforcement_properParkingSequenceViolation_descriptionLabel;
            case 12:
                return R.string.enforcement_properParkingSequenceViolation_descriptionLabel;
            case 13:
                return R.string.enforcement_slidingDoorViolation_descriptionLabel;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final int label(DriverSafetyEnforcementType driverSafetyEnforcementType) {
        Intrinsics.checkNotNullParameter(driverSafetyEnforcementType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[driverSafetyEnforcementType.ordinal()]) {
            case 1:
                return R.string.enforcement_hardAcceleration_titleLabel;
            case 2:
                return R.string.enforcement_hardBraking_titleLabel;
            case 3:
                return R.string.enforcement_hardCornering_titleLabel;
            case 4:
                return R.string.enforcement_harshHandling_titleLabel;
            case 5:
                return R.string.enforcement_speeding_titleLabel;
            case 6:
                return R.string.enforcement_seatbeltOff_titleLabel;
            case 7:
                return R.string.enforcement_distraction_titleLabel;
            case 8:
                return R.string.enforcement_signOrSignalViolation_titleLabel;
            case 9:
                return R.string.enforcement_riskyManeuvers_titleLabel;
            case 10:
                return R.string.enforcement_occlusion_titleLabel;
            case 11:
                return R.string.enforcement_properParkingSequenceViolation_titleLabel;
            case 12:
                return R.string.enforcement_properParkingSequenceViolation_titleLabel;
            case 13:
                return R.string.enforcement_slidingDoorViolation_titleLabel;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
