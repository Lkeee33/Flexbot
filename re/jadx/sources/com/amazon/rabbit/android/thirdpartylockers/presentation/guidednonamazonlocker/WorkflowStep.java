package com.amazon.rabbit.android.thirdpartylockers.presentation.guidednonamazonlocker;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: GuidedNonAmazonLockerShimState.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/WorkflowStep;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "SCAN_LOCKER_QR", "ENTER_LOCKER_QR_MANUAL", "VALIDATING_LOCKER", "OVERVIEW", "PACKAGE_SCAN", "GETTING_SLOT_ACCESS", "SHOWING_SLOT_ASSIGNED", "SHOWING_SLOT_ACCESS", "DID_YOU_OPEN_LOCKER", "DRIVER_NOTIFICATION", "REVIEW_SUMMARY", "TERMINATED", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WorkflowStep {
    LOADING,
    SCAN_LOCKER_QR,
    ENTER_LOCKER_QR_MANUAL,
    VALIDATING_LOCKER,
    OVERVIEW,
    PACKAGE_SCAN,
    GETTING_SLOT_ACCESS,
    SHOWING_SLOT_ASSIGNED,
    SHOWING_SLOT_ACCESS,
    DID_YOU_OPEN_LOCKER,
    DRIVER_NOTIFICATION,
    REVIEW_SUMMARY,
    TERMINATED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<WorkflowStep> getEntries() {
        return $ENTRIES;
    }
}
