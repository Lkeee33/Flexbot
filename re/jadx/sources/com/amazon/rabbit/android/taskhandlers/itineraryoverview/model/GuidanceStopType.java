package com.amazon.rabbit.android.taskhandlers.itineraryoverview.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: GuidanceItineraryStopModel.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/taskhandlers/itineraryoverview/model/GuidanceStopType;", "", "<init>", "(Ljava/lang/String;I)V", "DELIVERY", "LOCKER_DELIVERY", "GARAGE_DELIVERY", "IN_HOME_DELIVERY", "VEHICLE_DELIVERY", "IN_BOX_DELIVERY", "RabbitAndroidGuidanceTaskHandlers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum GuidanceStopType {
    DELIVERY,
    LOCKER_DELIVERY,
    GARAGE_DELIVERY,
    IN_HOME_DELIVERY,
    VEHICLE_DELIVERY,
    IN_BOX_DELIVERY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<GuidanceStopType> getEntries() {
        return $ENTRIES;
    }
}
