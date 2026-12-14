package com.amazon.rabbit.android.geofence.statemachineutil;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: GeofenceMetricsUtility.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/geofence/statemachineutil/GeofenceActionSource;", "", "attributeValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAttributeValue", "()Ljava/lang/String;", "RETURN_REASON", "UNDELIVERABLE_REASON", "DELIVERY_ON_REASON_SELECTION", "DELIVERY_ON_SWIPE_TO_FINISH", "SUBSTOP_SELECTION", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum GeofenceActionSource {
    RETURN_REASON("return_reason"),
    UNDELIVERABLE_REASON("undeliverable_reason"),
    DELIVERY_ON_REASON_SELECTION("delivery_on_reason_selection"),
    DELIVERY_ON_SWIPE_TO_FINISH("delivery_on_swipe_to_finish"),
    SUBSTOP_SELECTION("substop_selection");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String attributeValue;

    GeofenceActionSource(String str) {
        this.attributeValue = str;
    }

    public static EnumEntries<GeofenceActionSource> getEntries() {
        return $ENTRIES;
    }

    public final String getAttributeValue() {
        return this.attributeValue;
    }
}
