package com.amazon.rabbitjjandroid.interfaces;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ConnectedDevicesDeliveryEventHub.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/VehicleNavigationState;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "NAVIGATING", "ARRIVING", "PARKED_AT_STOP", "OTHER", "INITIALIZING", "READY", "BREAK", "SELECTED", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VehicleNavigationState {
    UNKNOWN,
    NAVIGATING,
    ARRIVING,
    PARKED_AT_STOP,
    OTHER,
    INITIALIZING,
    READY,
    BREAK,
    SELECTED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<VehicleNavigationState> getEntries() {
        return $ENTRIES;
    }
}
