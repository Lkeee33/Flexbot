package com.amazon.rabbit.android.geofence;

import com.amazon.transportstops.model.StopType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: GeofenceMetrics.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/geofence/GeofenceLaunchLocation;", "", "attributeValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAttributeValue", "()Ljava/lang/String;", "UNPICKUPABLE", "DELIVERY_SCAN", "SCANLESS_DELIVERY", "SCANLESS_PICKUP", StopType.MFN_PICKUP, "PICKUP_SWIPE_TO_FINISH", "ITEM_VERIFICATION_FAILURE", "CONTINUE_CANCEL_EXCHANGE", "RETURN_REASON_FRAGMENT", "RETURN_REASON_FRAGMENT_ASYNC", "REJECT_REASON_ACTIVITY", "DELIVERY_ACTIVITY_ON_FINISH", "DELIVERY_ACTIVITY_SHOW_FINISH", "DELIVERY_ACTIVITY_ON_REASON", "BULK_PICKUP_STOP_ARRIVAL_FRAGMENT", "PIN_VERIFIED_DELIVERY_ACTIVITY", "WAYFINDING", "SMART_GLASSES_DELIVERY", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum GeofenceLaunchLocation {
    UNPICKUPABLE("unpickupable"),
    DELIVERY_SCAN("delivery_scan"),
    SCANLESS_DELIVERY("scanless_delivery"),
    SCANLESS_PICKUP("scanless_pickup"),
    MFN_PICKUP("mfn_pickup"),
    PICKUP_SWIPE_TO_FINISH("pickup_swipe_to_finish"),
    ITEM_VERIFICATION_FAILURE("item_verification_failure"),
    CONTINUE_CANCEL_EXCHANGE("continue_cancel_exchange"),
    RETURN_REASON_FRAGMENT("return_reason_fragment"),
    RETURN_REASON_FRAGMENT_ASYNC("return_reason_fragment_async"),
    REJECT_REASON_ACTIVITY("reject_reason_activity"),
    DELIVERY_ACTIVITY_ON_FINISH("delivery_activity_on_finish"),
    DELIVERY_ACTIVITY_SHOW_FINISH("delivery_activity_show_finish"),
    DELIVERY_ACTIVITY_ON_REASON("delivery_activity_on_reason"),
    BULK_PICKUP_STOP_ARRIVAL_FRAGMENT("bulk_pickup_stop_arrival_fragment"),
    PIN_VERIFIED_DELIVERY_ACTIVITY("pin_verified_delivery_activity"),
    WAYFINDING("wayfinding"),
    SMART_GLASSES_DELIVERY("smart_glasses_delivery");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String attributeValue;

    GeofenceLaunchLocation(String str) {
        this.attributeValue = str;
    }

    public static EnumEntries<GeofenceLaunchLocation> getEntries() {
        return $ENTRIES;
    }

    public final String getAttributeValue() {
        return this.attributeValue;
    }
}
