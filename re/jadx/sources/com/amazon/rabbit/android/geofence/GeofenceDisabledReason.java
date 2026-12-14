package com.amazon.rabbit.android.geofence;

import com.amazon.rabbit.android.log.metrics.AttributeValues;
import com.amazon.transportstops.model.TransportVectorInstruction;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: GeofenceMetrics.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/geofence/GeofenceDisabledReason;", "", "attributeValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAttributeValue", "()Ljava/lang/String;", "NO_TOLERANCE", "NO_CONNECTIVITY", "GROUP_DELIVERY", "REMOTE_OVERRIDE", TransportVectorInstruction.SECURE_DELIVERY, "NO_GPS", "SOFTBLOCK_OVERRIDE", "NO_ASSIGNED_TRS", "PICKUP_TRS_SCANNED", "NO_GEOCODE", "NO_ADDRESS", "NON_SCOPE_GEOCODE", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum GeofenceDisabledReason {
    NO_TOLERANCE("no_tolerance"),
    NO_CONNECTIVITY("no_connectivity"),
    GROUP_DELIVERY(AttributeValues.DeliveryType.GROUP_DELIVERY),
    REMOTE_OVERRIDE("override"),
    SECURE_DELIVERY("secure_delivery"),
    NO_GPS("no_gps"),
    SOFTBLOCK_OVERRIDE("softblock_override"),
    NO_ASSIGNED_TRS("no_assigned_trs"),
    PICKUP_TRS_SCANNED("pickup_trs_scanned"),
    NO_GEOCODE("no_geocode"),
    NO_ADDRESS("no_address"),
    NON_SCOPE_GEOCODE("non_scope_geocode");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String attributeValue;

    GeofenceDisabledReason(String str) {
        this.attributeValue = str;
    }

    public static EnumEntries<GeofenceDisabledReason> getEntries() {
        return $ENTRIES;
    }

    public final String getAttributeValue() {
        return this.attributeValue;
    }
}
