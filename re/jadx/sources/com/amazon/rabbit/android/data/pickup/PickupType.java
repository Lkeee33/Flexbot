package com.amazon.rabbit.android.data.pickup;

import com.amazon.rabbit.metrics.RouteAssignmentMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PickupType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/data/pickup/PickupType;", "", "metricName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMetricName", "()Ljava/lang/String;", "BULK_PICKUP", "IHS_PICKUP", RouteAssignmentMetricsDelegateImpl.UIELEMENT.MANUAL_PICKUP, "ASSIGNED_NON_BULK_PICKUP", "ROUTE_EXPRESS_PICKUP", "ROUTE_VALIDATION_PICKUP", RouteAssignmentMetricsDelegateImpl.UNIFIED_PICKUP_MODE, "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PickupType {
    BULK_PICKUP("bulk_pickup"),
    IHS_PICKUP("ihs_pickup"),
    MANUAL_PICKUP("manual_pickup"),
    ASSIGNED_NON_BULK_PICKUP("assigned_non_bulk_pickup"),
    ROUTE_EXPRESS_PICKUP("route_express_pickup"),
    ROUTE_VALIDATION_PICKUP("route_validation_pickup"),
    UNIFIED_PICKUP("unified_pickup");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String metricName;

    PickupType(String str) {
        this.metricName = str;
    }

    public static EnumEntries<PickupType> getEntries() {
        return $ENTRIES;
    }

    public final String getMetricName() {
        return this.metricName;
    }
}
