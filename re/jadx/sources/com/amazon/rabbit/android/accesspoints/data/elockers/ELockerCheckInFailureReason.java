package com.amazon.rabbit.android.accesspoints.data.elockers;

import com.amazon.rabbit.breaks.business.rise.RiseTakeBreaksManagerAdapter;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ELockerFailureReasons.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerCheckInFailureReason;", "", "<init>", "(Ljava/lang/String;I)V", RiseTakeBreaksManagerAdapter.UNKNOWN_ERROR, "INVALID_REQUEST", "LOCKER_ALREADY_FULL", "ELOCKER_ERROR", "BLUETOOTH_NOT_ENABLED", "LOCKER_NOT_DISCOVERABLE", "LOCKER_BUSY", "SESSION_ALREADY_ACTIVE", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ELockerCheckInFailureReason {
    UNKNOWN_ERROR,
    INVALID_REQUEST,
    LOCKER_ALREADY_FULL,
    ELOCKER_ERROR,
    BLUETOOTH_NOT_ENABLED,
    LOCKER_NOT_DISCOVERABLE,
    LOCKER_BUSY,
    SESSION_ALREADY_ACTIVE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ELockerCheckInFailureReason> getEntries() {
        return $ENTRIES;
    }
}
