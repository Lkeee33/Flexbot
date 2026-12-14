package com.amazon.rabbit.android.geofence.experiments;

import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceBehavior.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, d2 = {"isPickup", "", "Lcom/amazon/rabbit/android/geofence/experiments/GeofenceWorkflowType;", "(Lcom/amazon/rabbit/android/geofence/experiments/GeofenceWorkflowType;)Z", "RabbitAndroidGeofence-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class GeofenceBehaviorKt {
    public static final boolean isPickup(GeofenceWorkflowType geofenceWorkflowType) {
        Intrinsics.checkNotNullParameter(geofenceWorkflowType, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new GeofenceWorkflowType[]{GeofenceWorkflowType.PICK_UP, GeofenceWorkflowType.MFN_PICK_UP}).contains(geofenceWorkflowType);
    }
}
