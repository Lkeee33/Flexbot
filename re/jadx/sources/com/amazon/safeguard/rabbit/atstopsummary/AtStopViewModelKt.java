package com.amazon.safeguard.rabbit.atstopsummary;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.safeguard.enforcement.EnforcementType;
import com.amazon.safeguard.rabbit.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtStopViewModel.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002*\"\u0010\u0004\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¨\u0006\b"}, d2 = {"label", "", "Lcom/amazon/safeguard/enforcement/EnforcementType;", MetricsConstants.DESCRIPTION, "AtStopSummaryLifecycleObserver", "Lkotlin/Function1;", "Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryLifecycleState;", "", "at-stop_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AtStopViewModelKt {

    /* JADX INFO: compiled from: AtStopViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnforcementType.values().length];
            try {
                iArr[EnforcementType.HARSH_HANDLING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnforcementType.SPEEDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnforcementType.SEAT_BELT_OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnforcementType.DISTRACTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnforcementType.SIGN_OR_SIGNAL_VIOLATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnforcementType.RISKY_MANEUVERS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnforcementType.OCCLUSION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnforcementType.PROPER_PARKING_SEQUENCE_VIOLATION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnforcementType.SLIDING_DOOR_VIOLATION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnforcementType.REVERSE_SPEEDING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnforcementType.HARD_TURN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnforcementType.U_TURN.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnforcementType.ROADSIDE_PARKING.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnforcementType.MODERATE_ROLLING_STOP.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int description(EnforcementType enforcementType) {
        Intrinsics.checkNotNullParameter(enforcementType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[enforcementType.ordinal()]) {
            case 1:
                return R.string.enforcement_harshHandling_descriptionLabel;
            case 2:
                return R.string.enforcement_speeding_descriptionLabel;
            case 3:
                return R.string.enforcement_seatbeltOff_descriptionLabel;
            case 4:
                return R.string.enforcement_distraction_descriptionLabel;
            case 5:
                return R.string.enforcement_signOrSignalViolation_descriptionLabel;
            case 6:
                return R.string.enforcement_riskyManeuvers_descriptionLabel;
            case 7:
                return R.string.enforcement_occlusion_descriptionLabel;
            case 8:
                return R.string.enforcement_properParkingSequenceViolation_descriptionLabel;
            case 9:
                return R.string.enforcement_slidingDoorViolation_descriptionLabel;
            case 10:
                return R.string.at_stop_safety_reverse_speeding_body;
            case 11:
                return R.string.enforcement_hardTurn_descriptionLabel;
            case 12:
                return R.string.enforcement_uTurn_descriptionLabel;
            case 13:
                return R.string.enforcement_roadsideParking_descriptionLabel;
            case 14:
                return R.string.enforcement_rollingStop_descriptionLabel;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final int label(EnforcementType enforcementType) {
        Intrinsics.checkNotNullParameter(enforcementType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[enforcementType.ordinal()]) {
            case 1:
                return R.string.enforcement_harshHandling_titleLabel;
            case 2:
                return R.string.enforcement_speeding_titleLabel;
            case 3:
                return R.string.enforcement_seatbeltOff_titleLabel;
            case 4:
                return R.string.enforcement_distraction_titleLabel;
            case 5:
                return R.string.enforcement_signOrSignalViolation_titleLabel;
            case 6:
                return R.string.enforcement_riskyManeuvers_titleLabel;
            case 7:
                return R.string.enforcement_occlusion_titleLabel;
            case 8:
                return R.string.enforcement_properParkingSequenceViolation_titleLabel;
            case 9:
                return R.string.enforcement_slidingDoorViolation_titleLabel;
            case 10:
                return R.string.at_stop_safety_reverse_speeding_title;
            case 11:
                return R.string.enforcement_hardTurn_titleLabel;
            case 12:
                return R.string.enforcement_uTurn_titleLabel;
            case 13:
                return R.string.enforcement_roadsideParking_titleLabel;
            case 14:
                return R.string.enforcement_rollingStop_titleLabel;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
