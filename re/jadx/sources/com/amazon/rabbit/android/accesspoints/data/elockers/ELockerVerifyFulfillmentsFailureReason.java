package com.amazon.rabbit.android.accesspoints.data.elockers;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ELockerFailureReasons.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerVerifyFulfillmentsFailureReason;", "", "<init>", "(Ljava/lang/String;I)V", "ELOCKER_ERROR", "INVALID_REQUEST", "FULFILLMENT_NOT_FOUND", "NO_ACTIVE_SESSION", "UNABLE_TO_VERIFY", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ELockerVerifyFulfillmentsFailureReason {
    ELOCKER_ERROR,
    INVALID_REQUEST,
    FULFILLMENT_NOT_FOUND,
    NO_ACTIVE_SESSION,
    UNABLE_TO_VERIFY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ELockerVerifyFulfillmentsFailureReason> getEntries() {
        return $ENTRIES;
    }
}
