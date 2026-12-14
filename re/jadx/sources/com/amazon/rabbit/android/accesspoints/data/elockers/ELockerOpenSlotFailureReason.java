package com.amazon.rabbit.android.accesspoints.data.elockers;

import com.amazon.rabbit.breaks.business.rise.RiseTakeBreaksManagerAdapter;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ELockerFailureReasons.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerOpenSlotFailureReason;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", RiseTakeBreaksManagerAdapter.UNKNOWN_ERROR, "BLUETOOTH_NOT_ENABLED", "PACKAGE_TOO_BIG", "NO_FREE_LOCKER", "SKIP_PACKAGE", "SLOT_ALREADY_EMPTY", "MULTIPLE_PACKAGES_INSIDE", "INVALID_REQUEST", "PACKAGE_NOT_FOUND_IN_ITINERARY", "PACKAGE_ALREADY_PICKED", "PACKAGE_ALREADY_DELIVERED", "NO_ACTIVE_SESSION", "PACKAGE_NOT_FOR_THIS_LOCKER", "ELOCKER_ERROR", "FAILED_ITINERARY", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ELockerOpenSlotFailureReason {
    NONE,
    UNKNOWN_ERROR,
    BLUETOOTH_NOT_ENABLED,
    PACKAGE_TOO_BIG,
    NO_FREE_LOCKER,
    SKIP_PACKAGE,
    SLOT_ALREADY_EMPTY,
    MULTIPLE_PACKAGES_INSIDE,
    INVALID_REQUEST,
    PACKAGE_NOT_FOUND_IN_ITINERARY,
    PACKAGE_ALREADY_PICKED,
    PACKAGE_ALREADY_DELIVERED,
    NO_ACTIVE_SESSION,
    PACKAGE_NOT_FOR_THIS_LOCKER,
    ELOCKER_ERROR,
    FAILED_ITINERARY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ELockerOpenSlotFailureReason> getEntries() {
        return $ENTRIES;
    }
}
