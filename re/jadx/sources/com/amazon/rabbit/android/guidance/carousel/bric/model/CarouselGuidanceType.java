package com.amazon.rabbit.android.guidance.carousel.bric.model;

import com.amazon.rabbit.android.geofence.statemachineutil.GeofenceMetricsUtility;
import com.amazon.rabbit.android.guidance.cReturnGuidance.CReturnGuidanceFragment;
import com.amazon.rabbit.android.onroad.core.scanpackages.ScanOverlayProvider;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: CarouselGuidanceType.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/model/CarouselGuidanceType;", "", "<init>", "(Ljava/lang/String;I)V", "GARAGE_DELIVERY", "IN_HOME_DELIVERY", "VEHICLE_DELIVERY", "LOCKER_PICKUP", "STORE_PICKUP", "AGE_VERIFIED_DELIVERY", "UNABLE_TO_DELIVER_GUIDANCE", "LOADING_VEHICLE", "PACKAGE_SORT", "GROUPED_STOPS", GeofenceMetricsUtility.WORKFLOW_NAME, "REMOVE_PACKAGING", CReturnGuidanceFragment.GENERIC, "COUNTER_HANDSHAKE_COMMINGLED", "COUNTER_HANDSHAKE_SYNC", ScanOverlayProvider.COUNTER_PICKUP_WORKFLOW_KEY, "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CarouselGuidanceType {
    GARAGE_DELIVERY,
    IN_HOME_DELIVERY,
    VEHICLE_DELIVERY,
    LOCKER_PICKUP,
    STORE_PICKUP,
    AGE_VERIFIED_DELIVERY,
    UNABLE_TO_DELIVER_GUIDANCE,
    LOADING_VEHICLE,
    PACKAGE_SORT,
    GROUPED_STOPS,
    GEOFENCE,
    REMOVE_PACKAGING,
    GENERIC,
    COUNTER_HANDSHAKE_COMMINGLED,
    COUNTER_HANDSHAKE_SYNC,
    COUNTER_PICKUP;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<CarouselGuidanceType> getEntries() {
        return $ENTRIES;
    }
}
