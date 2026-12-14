package com.amazon.rabbit.android.bunny.eventhandlers;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PoiEventManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/bunny/eventhandlers/PoiEventType;", "", "<init>", "(Ljava/lang/String;I)V", "START_NAVIGATION_POI", "CANCEL_NAVIGATION_POI", "ARRIVED_AT_POI", "SELECTED_POI", "ENFORCED_BREAK_REMINDER", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PoiEventType {
    START_NAVIGATION_POI,
    CANCEL_NAVIGATION_POI,
    ARRIVED_AT_POI,
    SELECTED_POI,
    ENFORCED_BREAK_REMINDER;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<PoiEventType> getEntries() {
        return $ENTRIES;
    }
}
