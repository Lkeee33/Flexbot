package com.amazon.rabbit.android.accesspoints.data.elockers;

import com.amazon.rabbit.android.thirdpartylockers.model.hes.SlotAccessReasonCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ELockerFailureReasons.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerReattemptOpenReason;", "", "<init>", "(Ljava/lang/String;I)V", "PACKAGE_NOT_DETECTED", "PACKAGE_NOT_PICKEDUP", SlotAccessReasonCode.DOOR_DID_NOT_OPEN, "NEED_LARGER_LOCKER", "MULTI_PACKAGE_IN_SLOT", "SWITCHEROO_CORRECTION", "MANUAL_CONSOLIDATION_CORRECTION", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ELockerReattemptOpenReason {
    PACKAGE_NOT_DETECTED,
    PACKAGE_NOT_PICKEDUP,
    DOOR_DID_NOT_OPEN,
    NEED_LARGER_LOCKER,
    MULTI_PACKAGE_IN_SLOT,
    SWITCHEROO_CORRECTION,
    MANUAL_CONSOLIDATION_CORRECTION;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ELockerReattemptOpenReason> getEntries() {
        return $ENTRIES;
    }
}
