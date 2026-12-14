package com.amazon.geo.routingv2.ui.utils;

import com.amazon.geo.client.navigation.ECManeuverDir;
import com.amazon.geo.client.navigation.ECManeuverLead;
import com.amazon.geo.client.navigation.Maneuver;
import com.amazon.geo.client.navigation.ManeuverType;
import com.amazon.geo.routing.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManeuverUtils.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"getImageId", "", "Lcom/amazon/geo/client/navigation/Maneuver;", "GranTorino_ProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ManeuverUtilsKt {

    /* JADX INFO: compiled from: ManeuverUtils.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[ECManeuverLead.values().length];
            try {
                iArr[ECManeuverLead.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ECManeuverLead.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ECManeuverDir.values().length];
            try {
                iArr2[ECManeuverDir.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ECManeuverDir.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ManeuverType.values().length];
            try {
                iArr3[ManeuverType.MVR_DESTINATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[ManeuverType.MVR_DESTINATION_WITH_PLANNED_PARKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[ManeuverType.MVR_ROUNDABOUT_EXIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[ManeuverType.MVR_ROUNDABOUTL.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[ManeuverType.MVR_ROUNDABOUTR.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[ManeuverType.MVR_UTURN.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[ManeuverType.MVR_OFFROUTE_UTURN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[ManeuverType.MVR_PROCEED_TO_PATH.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static final int getImageId(Maneuver maneuver) {
        Intrinsics.checkNotNullParameter(maneuver, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$2[maneuver.getManeuver().ordinal()]) {
            case 1:
                int i2 = WhenMappings.$EnumSwitchMapping$0[maneuver.getLead().ordinal()];
                if (i2 == 1) {
                    return R.drawable.ic_nav_mvr_destination_left;
                }
                if (i2 == 2) {
                    return R.drawable.ic_nav_mvr_destination_right;
                }
                ManeuverUtils.ManeuverInfo maneuverInfo = ManeuverUtils.INSTANCE.getManeuverMap().get(maneuver.getManeuver());
                return maneuverInfo != null ? maneuverInfo.getImageId() : R.drawable.ic_nav_mvr_none;
            case 2:
                int i3 = WhenMappings.$EnumSwitchMapping$0[maneuver.getLead().ordinal()];
                if (i3 == 1) {
                    return R.drawable.ic_nav_mvr_destination_left_with_parking;
                }
                if (i3 == 2) {
                    return R.drawable.ic_nav_mvr_destination_right_with_parking;
                }
                ManeuverUtils.ManeuverInfo maneuverInfo2 = ManeuverUtils.INSTANCE.getManeuverMap().get(maneuver.getManeuver());
                return maneuverInfo2 != null ? maneuverInfo2.getImageId() : R.drawable.ic_nav_mvr_destination_with_parking;
            case 3:
                int i4 = WhenMappings.$EnumSwitchMapping$1[maneuver.getDirection().ordinal()];
                if (i4 == 1) {
                    return ManeuverUtils.INSTANCE.getRoundaboutImageUK(maneuver.getRoundaboutExitNumber());
                }
                if (i4 == 2) {
                    return ManeuverUtils.INSTANCE.getRoundaboutImageUS(maneuver.getRoundaboutExitNumber());
                }
                ManeuverUtils.ManeuverInfo maneuverInfo3 = ManeuverUtils.INSTANCE.getManeuverMap().get(maneuver.getManeuver());
                return maneuverInfo3 != null ? maneuverInfo3.getImageId() : R.drawable.ic_nav_mvr_none;
            case 4:
                return ManeuverUtils.INSTANCE.getRoundaboutImageUK(maneuver.getRoundaboutExitNumber());
            case 5:
                return ManeuverUtils.INSTANCE.getRoundaboutImageUS(maneuver.getRoundaboutExitNumber());
            case 6:
            case 7:
                ManeuverUtils.ManeuverInfo maneuverInfo4 = maneuver.getTurnAngle() <= 0.0d ? ManeuverUtils.INSTANCE.getManeuverMap().get(ManeuverType.MVR_UTURN) : new ManeuverUtils.ManeuverInfo(R.drawable.ic_nav_mvr_uturn_lht);
                return maneuverInfo4 != null ? maneuverInfo4.getImageId() : R.drawable.ic_nav_mvr_none;
            case 8:
                ManeuverUtils.ManeuverInfo maneuverInfo5 = ManeuverUtils.INSTANCE.getManeuverMap().get(ManeuverType.MVR_PROCEED_TO_PATH);
                return maneuverInfo5 != null ? maneuverInfo5.getImageId() : R.drawable.ic_nav_mvr_none;
            default:
                ManeuverUtils.ManeuverInfo maneuverInfo6 = ManeuverUtils.INSTANCE.getManeuverMap().get(maneuver.getManeuver());
                return maneuverInfo6 != null ? maneuverInfo6.getImageId() : R.drawable.ic_nav_mvr_none;
        }
    }
}
