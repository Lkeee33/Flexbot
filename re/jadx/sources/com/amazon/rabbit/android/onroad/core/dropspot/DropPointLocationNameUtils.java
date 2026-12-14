package com.amazon.rabbit.android.onroad.core.dropspot;

import androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.onroad.core.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DropPointLocationNameUtils.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/dropspot/DropPointLocationNameUtils;", "", "<init>", "()V", "Companion", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DropPointLocationNameUtils {
    private static final String BUSINESS_CENTER = "BUSINESS_CENTER";
    private static final String COMMUNITY_CENTER = "COMMUNITY_CENTER";
    private static final String COMMUNITY_ROOM = "COMMUNITY_ROOM";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String LEASING_OFFICE = "LEASING_OFFICE";
    private static final String LOADING_DOCK = "LOADING_DOCK";
    private static final String MAILROOM = "MAILROOM";
    private static final String MANAGEMENT_OFFICE = "MANAGEMENT_OFFICE";
    private static final String PACKAGE_PICK_UP = "PACKAGE_PICK_UP";
    private static final String RECEPTION = "RECEPTION";
    private static final String SECURITY_ROOM = "SECURITY_ROOM";

    /* JADX INFO: compiled from: DropPointLocationNameUtils.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/dropspot/DropPointLocationNameUtils$Companion;", "", "<init>", "()V", DropPointLocationNameUtils.MAILROOM, "", DropPointLocationNameUtils.RECEPTION, DropPointLocationNameUtils.LEASING_OFFICE, DropPointLocationNameUtils.LOADING_DOCK, DropPointLocationNameUtils.MANAGEMENT_OFFICE, DropPointLocationNameUtils.SECURITY_ROOM, DropPointLocationNameUtils.BUSINESS_CENTER, DropPointLocationNameUtils.COMMUNITY_CENTER, DropPointLocationNameUtils.COMMUNITY_ROOM, DropPointLocationNameUtils.PACKAGE_PICK_UP, "getDropPointLocationNameRes", "", "locationTag", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final int getDropPointLocationNameRes(String locationTag) {
            if (locationTag != null) {
                switch (locationTag.hashCode()) {
                    case -1945105864:
                        if (locationTag.equals(DropPointLocationNameUtils.MANAGEMENT_OFFICE)) {
                            return R.string.row_drop_point_management_office_title;
                        }
                        break;
                    case -1853402502:
                        if (locationTag.equals(DropPointLocationNameUtils.SECURITY_ROOM)) {
                            return R.string.row_drop_point_security_room_title;
                        }
                        break;
                    case -1309579375:
                        if (locationTag.equals(DropPointLocationNameUtils.COMMUNITY_ROOM)) {
                            return R.string.row_drop_point_community_room_title;
                        }
                        break;
                    case -1128671820:
                        if (locationTag.equals(DropPointLocationNameUtils.BUSINESS_CENTER)) {
                            return R.string.row_drop_point_business_center_title;
                        }
                        break;
                    case -802476369:
                        if (locationTag.equals(DropPointLocationNameUtils.RECEPTION)) {
                            return R.string.row_drop_point_reception_title;
                        }
                        break;
                    case -536725642:
                        if (locationTag.equals(DropPointLocationNameUtils.LOADING_DOCK)) {
                            return R.string.row_drop_point_loading_dock_title;
                        }
                        break;
                    case -519054965:
                        if (locationTag.equals(DropPointLocationNameUtils.COMMUNITY_CENTER)) {
                            return R.string.row_drop_point_community_center_title;
                        }
                        break;
                    case 773243666:
                        if (locationTag.equals(DropPointLocationNameUtils.MAILROOM)) {
                            return R.string.row_drop_point_mailroom_title;
                        }
                        break;
                    case 889247840:
                        if (locationTag.equals(DropPointLocationNameUtils.PACKAGE_PICK_UP)) {
                            return R.string.row_drop_point_package_pickup_title;
                        }
                        break;
                    case 1658995588:
                        if (locationTag.equals(DropPointLocationNameUtils.LEASING_OFFICE)) {
                            return R.string.row_drop_point_leasing_office_title;
                        }
                        break;
                }
            }
            TextInclusionStrategy$Companion$$ExternalSyntheticLambda0.m("Unknown location tag [", locationTag, "]", (Throwable) null, Companion.class.getSimpleName());
            return R.string.row_drop_point_mailroom_title;
        }
    }
}
