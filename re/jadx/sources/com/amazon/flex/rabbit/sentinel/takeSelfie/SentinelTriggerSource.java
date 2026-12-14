package com.amazon.flex.rabbit.sentinel.takeSelfie;

import com.amazon.rabbit.android.business.pickup.RefreshItineraryNotificationHandler;
import com.amazon.rabbit.android.presentation.CheckInStateMachineStates;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SentinelTriggerSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/takeSelfie/SentinelTriggerSource;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SYNC_MANAGER", "SCHEDULE_REPOSITORY", "START_SESSION", "ON_DUTY", RefreshItineraryNotificationHandler.MESSAGE_TYPE, "PICK_UP", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SentinelTriggerSource {
    SYNC_MANAGER("SyncManager"),
    SCHEDULE_REPOSITORY("ScheduleRepository"),
    START_SESSION(CheckInStateMachineStates.START_SESSION),
    ON_DUTY("OnDuty"),
    REFRESH_ITINERARY("RefreshItinerary"),
    PICK_UP("PickUp");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    SentinelTriggerSource(String str) {
        this.value = str;
    }

    public static EnumEntries<SentinelTriggerSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
