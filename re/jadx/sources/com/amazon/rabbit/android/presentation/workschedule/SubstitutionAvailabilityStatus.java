package com.amazon.rabbit.android.presentation.workschedule;

import com.amazon.flex.scheduling.offers.offerexperience.TodayDashboardSnapshotSource;
import com.amazon.transportstops.model.TransportVectorState;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ReservationSubstitutionManager.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/workschedule/SubstitutionAvailabilityStatus;", "", "<init>", "(Ljava/lang/String;I)V", TransportVectorState.OPEN, "PENDING_ON_TIME", "PENDING_GRACE_TIME", "PENDING_EXPIRED", TodayDashboardSnapshotSource.SUBSTITUTED, "SUBSTITUTED_DP2", "UNAVAILABLE", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SubstitutionAvailabilityStatus {
    OPEN,
    PENDING_ON_TIME,
    PENDING_GRACE_TIME,
    PENDING_EXPIRED,
    SUBSTITUTED,
    SUBSTITUTED_DP2,
    UNAVAILABLE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<SubstitutionAvailabilityStatus> getEntries() {
        return $ENTRIES;
    }
}
