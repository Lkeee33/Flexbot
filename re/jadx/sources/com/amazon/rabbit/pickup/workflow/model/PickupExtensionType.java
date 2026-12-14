package com.amazon.rabbit.pickup.workflow.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PickupExtension.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/pickup/workflow/model/PickupExtensionType;", "", "extensionName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getExtensionName", "()Ljava/lang/String;", "BEACONS", "WAIT_FOR_DISPATCH", "PICKUP_SUMMARY", "CART_SCAN_PICKUP_LOADING_GUIDANCE", "PICKUP_COMPLETE_ITINERARY_UPDATE", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PickupExtensionType {
    BEACONS("beaconsExtension"),
    WAIT_FOR_DISPATCH("waitForDispatchExtension"),
    PICKUP_SUMMARY("pickupSummaryExtension"),
    CART_SCAN_PICKUP_LOADING_GUIDANCE("cartScanPickupLoadingGuidanceExtension"),
    PICKUP_COMPLETE_ITINERARY_UPDATE("pickupCompleteItineraryUpdateExtension");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String extensionName;

    PickupExtensionType(String str) {
        this.extensionName = str;
    }

    public static EnumEntries<PickupExtensionType> getEntries() {
        return $ENTRIES;
    }

    public final String getExtensionName() {
        return this.extensionName;
    }
}
