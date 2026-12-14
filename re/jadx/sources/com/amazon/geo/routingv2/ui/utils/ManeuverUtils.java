package com.amazon.geo.routingv2.ui.utils;

import com.amazon.geo.client.navigation.Maneuver;
import com.amazon.geo.client.navigation.ManeuverType;
import com.amazon.geo.routing.R;
import java.util.EnumMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManeuverUtils.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/amazon/geo/routingv2/ui/utils/ManeuverUtils;", "", "<init>", "()V", "shouldZoomManeuver", "", "maneuver", "Lcom/amazon/geo/client/navigation/Maneuver;", "notZoomableManeuver", "", "Lcom/amazon/geo/client/navigation/ManeuverType;", "maneuverMap", "Ljava/util/EnumMap;", "Lcom/amazon/geo/routingv2/ui/utils/ManeuverUtils$ManeuverInfo;", "getManeuverMap", "()Ljava/util/EnumMap;", "getRoundaboutImageUK", "", "exitNumber", "", "getRoundaboutImageUS", "ManeuverInfo", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ManeuverUtils {
    public static final ManeuverUtils INSTANCE = new ManeuverUtils();
    private static final EnumMap<ManeuverType, ManeuverInfo> maneuverMap;
    private static final List<ManeuverType> notZoomableManeuver;

    /* JADX INFO: compiled from: ManeuverUtils.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geo/routingv2/ui/utils/ManeuverUtils$ManeuverInfo;", "", "imageId", "", "<init>", "(I)V", "getImageId", "()I", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ManeuverInfo {
        private final int imageId;

        public ManeuverInfo(int i2) {
            this.imageId = i2;
        }

        public final int getImageId() {
            return this.imageId;
        }
    }

    static {
        ManeuverType maneuverType = ManeuverType.MVR_NONE;
        ManeuverType maneuverType2 = ManeuverType.EC_NOT_FOUND;
        ManeuverType maneuverType3 = ManeuverType.MVR_CONTINUE_ON;
        notZoomableManeuver = CollectionsKt__CollectionsKt.listOf((Object[]) new ManeuverType[]{maneuverType, maneuverType2, maneuverType3});
        EnumMap<ManeuverType, ManeuverInfo> enumMap = new EnumMap<>(ManeuverType.class);
        maneuverMap = enumMap;
        enumMap.put(maneuverType, new ManeuverInfo(R.drawable.ic_nav_mvr_none));
        enumMap.put(ManeuverType.MVR_TURN_RIGHT, new ManeuverInfo(R.drawable.ic_nav_mvr_turn_right));
        enumMap.put(ManeuverType.MVR_TURN_LEFT, new ManeuverInfo(R.drawable.ic_nav_mvr_turn_left));
        enumMap.put(ManeuverType.MVR_UTURN, new ManeuverInfo(R.drawable.ic_nav_mvr_uturn));
        enumMap.put(ManeuverType.MVR_EXIT_RIGHT, new ManeuverInfo(R.drawable.ic_nav_mvr_exit_right));
        enumMap.put(ManeuverType.MVR_EXIT_LEFT, new ManeuverInfo(R.drawable.ic_nav_mvr_exit_left));
        enumMap.put(ManeuverType.MVR_EXIT_STRAIGHT, new ManeuverInfo(R.drawable.ic_nav_mvr_exit_straight));
        enumMap.put(ManeuverType.MVR_DESTINATION, new ManeuverInfo(R.drawable.ic_nav_mvr_destination));
        enumMap.put(ManeuverType.MVR_DESTINATION_WITH_PLANNED_PARKING, new ManeuverInfo(R.drawable.ic_nav_mvr_destination_with_parking));
        enumMap.put(ManeuverType.MVR_ROUNDABOUTR, new ManeuverInfo(R.drawable.ic_nav_mvr_roundaboutr1));
        enumMap.put(ManeuverType.MVR_ROUNDABOUTL, new ManeuverInfo(R.drawable.ic_nav_mvr_roundaboutl1));
        enumMap.put(ManeuverType.MVR_ROUNDABOUT_EXIT, new ManeuverInfo(R.drawable.ic_nav_mvr_continue_on));
        enumMap.put(ManeuverType.MVR_ENTER_HIGHWAY, new ManeuverInfo(R.drawable.ic_nav_mvr_enter_highway));
        enumMap.put(ManeuverType.MVR_ENTER_HIGHWAY_RIGHT, new ManeuverInfo(R.drawable.ic_nav_mvr_enter_highway_right));
        enumMap.put(ManeuverType.MVR_ENTER_HIGHWAY_LEFT, new ManeuverInfo(R.drawable.ic_nav_mvr_enter_highway_left));
        enumMap.put(ManeuverType.MVR_OFFROUTE_UTURN, new ManeuverInfo(R.drawable.ic_nav_mvr_offroute_uturn));
        enumMap.put(ManeuverType.MVR_TUNNEL, new ManeuverInfo(R.drawable.ic_nav_mvr_enter_tunnel));
        enumMap.put(ManeuverType.MVR_EXIT_TUNNEL, new ManeuverInfo(R.drawable.ic_nav_mvr_exit_straight));
        enumMap.put(ManeuverType.MVR_ENTER_BRIDGE, new ManeuverInfo(R.drawable.ic_nav_mvr_enter_bridge));
        enumMap.put(ManeuverType.MVR_THROUGH_RA, new ManeuverInfo(R.drawable.ic_nav_mvr_exit_straight));
        enumMap.put(ManeuverType.MVR_RAMP_TO_ROADWAY, new ManeuverInfo(R.drawable.ic_nav_mvr_enter_highway));
        enumMap.put(ManeuverType.MVR_RAMP_TO_ROADWAY_R, new ManeuverInfo(R.drawable.ic_nav_mvr_enter_highway_right));
        enumMap.put(ManeuverType.MVR_RAMP_TO_ROADWAY_L, new ManeuverInfo(R.drawable.ic_nav_mvr_enter_highway_left));
        enumMap.put(ManeuverType.MVR_ENTER_PRIVATE, new ManeuverInfo(R.drawable.ic_nav_mvr_enter_private));
        enumMap.put(ManeuverType.MVR_ENTER_PRIVATE_R, new ManeuverInfo(R.drawable.ic_nav_mvr_enter_private_right));
        enumMap.put(ManeuverType.MVR_ENTER_PRIVATE_L, new ManeuverInfo(R.drawable.ic_nav_mvr_enter_private_left));
        enumMap.put(ManeuverType.MVR_ENTER_COUNTRY, new ManeuverInfo(R.drawable.ic_nav_mvr_enter_country));
        enumMap.put(ManeuverType.MVR_MERGE_INTO_RIGHT, new ManeuverInfo(R.drawable.ic_nav_mvr_merge_into_right));
        enumMap.put(ManeuverType.MVR_MERGE_INTO_LEFT, new ManeuverInfo(R.drawable.ic_nav_mvr_merge_into_left));
        enumMap.put(ManeuverType.MVR_TURN_HARD_RIGHT, new ManeuverInfo(R.drawable.ic_nav_mvr_turn_hard_right));
        enumMap.put(ManeuverType.MVR_TURN_SLIGHT_RIGHT, new ManeuverInfo(R.drawable.ic_nav_mvr_turn_slight_right));
        enumMap.put(ManeuverType.MVR_TURN_HARD_LEFT, new ManeuverInfo(R.drawable.ic_nav_mvr_turn_hard_left));
        enumMap.put(ManeuverType.MVR_TURN_SLIGHT_LEFT, new ManeuverInfo(R.drawable.ic_nav_mvr_turn_slight_left));
        enumMap.put(ManeuverType.MVR_KEEP_HWY_RIGHT, new ManeuverInfo(R.drawable.ic_nav_mvr_keep_hwy_right));
        enumMap.put(ManeuverType.MVR_KEEP_HWY_LEFT, new ManeuverInfo(R.drawable.ic_nav_mvr_keep_hwy_left));
        enumMap.put(ManeuverType.MVR_KEEP_HWY, new ManeuverInfo(R.drawable.ic_nav_mvr_keep_hwy));
        enumMap.put(ManeuverType.MVR_KEEP_SUR_RIGHT, new ManeuverInfo(R.drawable.ic_nav_mvr_keep_sur_right));
        enumMap.put(ManeuverType.MVR_KEEP_SUR_LEFT, new ManeuverInfo(R.drawable.ic_nav_mvr_keep_sur_left));
        enumMap.put(ManeuverType.MVR_KEEP_SUR, new ManeuverInfo(R.drawable.ic_nav_mvr_stay_sur));
        enumMap.put(ManeuverType.MVR_STAY_HWY_RIGHT, new ManeuverInfo(R.drawable.ic_nav_mvr_stay_hwy_right));
        enumMap.put(ManeuverType.MVR_STAY_HWY_LEFT, new ManeuverInfo(R.drawable.ic_nav_mvr_stay_hwy_left));
        enumMap.put(ManeuverType.MVR_STAY_HWY, new ManeuverInfo(R.drawable.ic_nav_mvr_stay_hwy));
        enumMap.put(ManeuverType.MVR_STAY_SUR_RIGHT, new ManeuverInfo(R.drawable.ic_nav_mvr_stay_sur_right));
        enumMap.put(ManeuverType.MVR_STAY_SUR_LEFT, new ManeuverInfo(R.drawable.ic_nav_mvr_stay_sur_left));
        enumMap.put(ManeuverType.MVR_STAY_SUR, new ManeuverInfo(R.drawable.ic_nav_mvr_stay_sur));
        enumMap.put(maneuverType3, new ManeuverInfo(R.drawable.ic_nav_mvr_continue_on));
        enumMap.put(ManeuverType.MVR_AMBIGUOUS_DESTINATION, new ManeuverInfo(R.drawable.ic_nav_mvr_anbg_destination));
        enumMap.put(ManeuverType.MVR_PROCEED_TO_PATH, new ManeuverInfo(R.drawable.ic_nav_mvr_proceed_to_path));
        enumMap.put(maneuverType2, new ManeuverInfo(R.drawable.ic_nav_mvr_none));
    }

    private ManeuverUtils() {
    }

    public final EnumMap<ManeuverType, ManeuverInfo> getManeuverMap() {
        return maneuverMap;
    }

    public final int getRoundaboutImageUK(long exitNumber) {
        if (exitNumber == 1) {
            return R.drawable.ic_nav_roundabout_generic1_uk;
        }
        if (exitNumber == 2) {
            return R.drawable.ic_nav_roundabout_generic2_uk;
        }
        if (exitNumber == 3) {
            return R.drawable.ic_nav_roundabout_generic3_uk;
        }
        if (exitNumber == 4) {
            return R.drawable.ic_nav_roundabout_generic4_uk;
        }
        if (exitNumber == 5) {
            return R.drawable.ic_nav_roundabout_generic5_uk;
        }
        if (exitNumber == 6) {
            return R.drawable.ic_nav_roundabout_generic6_uk;
        }
        if (exitNumber == 7) {
            return R.drawable.ic_nav_roundabout_generic7_uk;
        }
        if (exitNumber == 8) {
            return R.drawable.ic_nav_roundabout_generic8_uk;
        }
        if (exitNumber == 9) {
            return R.drawable.ic_nav_roundabout_generic9_uk;
        }
        if (exitNumber == 10) {
            return R.drawable.ic_nav_roundabout_generic10_uk;
        }
        ManeuverInfo maneuverInfo = maneuverMap.get(ManeuverType.MVR_CONTINUE_ON);
        Intrinsics.checkNotNull(maneuverInfo);
        return maneuverInfo.getImageId();
    }

    public final int getRoundaboutImageUS(long exitNumber) {
        if (exitNumber == 1) {
            return R.drawable.ic_nav_roundabout_generic1_us;
        }
        if (exitNumber == 2) {
            return R.drawable.ic_nav_roundabout_generic2_us;
        }
        if (exitNumber == 3) {
            return R.drawable.ic_nav_roundabout_generic3_us;
        }
        if (exitNumber == 4) {
            return R.drawable.ic_nav_roundabout_generic4_us;
        }
        if (exitNumber == 5) {
            return R.drawable.ic_nav_roundabout_generic5_us;
        }
        if (exitNumber == 6) {
            return R.drawable.ic_nav_roundabout_generic6_us;
        }
        if (exitNumber == 7) {
            return R.drawable.ic_nav_roundabout_generic7_us;
        }
        if (exitNumber == 8) {
            return R.drawable.ic_nav_roundabout_generic8_us;
        }
        if (exitNumber == 9) {
            return R.drawable.ic_nav_roundabout_generic9_us;
        }
        if (exitNumber == 10) {
            return R.drawable.ic_nav_roundabout_generic10_us;
        }
        ManeuverInfo maneuverInfo = maneuverMap.get(ManeuverType.MVR_CONTINUE_ON);
        Intrinsics.checkNotNull(maneuverInfo);
        return maneuverInfo.getImageId();
    }

    public final boolean shouldZoomManeuver(Maneuver maneuver) {
        Intrinsics.checkNotNullParameter(maneuver, "maneuver");
        return !notZoomableManeuver.contains(maneuver.getManeuver());
    }
}
