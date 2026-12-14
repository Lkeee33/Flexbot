package com.amazon.rabbit.androidPokedexLibrary.model.alm.enums;

import com.amazon.rabbit.pickup.multicyclepickup.metrics.MultiCyclePickupMetricsDelegate;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: EnrollmentState.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u000b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/EnrollmentState;", "", "<init>", "(Ljava/lang/String;I)V", MultiCyclePickupMetricsDelegate.METRICS_DESCRIPTION_TYPE.STARTED, "COMPLETED", "ENROLLED", "PENDING_APPROVAL", "isCompleted", "", "()Z", "isInProgress", "isAlreadyStarted", "isPendingApproval", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum EnrollmentState {
    STARTED,
    COMPLETED,
    ENROLLED,
    PENDING_APPROVAL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<EnrollmentState> getEntries() {
        return $ENTRIES;
    }

    public final boolean isAlreadyStarted() {
        return SetsKt__SetsKt.setOf((Object[]) new EnrollmentState[]{STARTED, COMPLETED}).contains(this);
    }

    public final boolean isCompleted() {
        return this == COMPLETED;
    }

    public final boolean isInProgress() {
        return this == STARTED;
    }

    public final boolean isPendingApproval() {
        return this == PENDING_APPROVAL;
    }
}
