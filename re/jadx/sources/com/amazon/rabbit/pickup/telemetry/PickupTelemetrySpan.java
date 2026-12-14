package com.amazon.rabbit.pickup.telemetry;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PickupTelemetry.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/pickup/telemetry/PickupTelemetrySpan;", "", "<init>", "(Ljava/lang/String;I)V", "UTR_ROUTE_OVERVIEW_SCREEN", "UTR_LOADING_GUIDANCE_SCREEN", "UTR_BULK_PICKUP_SCAN_SCREEN", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PickupTelemetrySpan {
    UTR_ROUTE_OVERVIEW_SCREEN,
    UTR_LOADING_GUIDANCE_SCREEN,
    UTR_BULK_PICKUP_SCAN_SCREEN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<PickupTelemetrySpan> getEntries() {
        return $ENTRIES;
    }
}
