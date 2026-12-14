package com.amazon.lastmile.rabbit.routeassignment.models;

import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: TransporterSession.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/SessionRouteAssignmentStatus;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/BaseProviderModel;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Unknown", "Active", "Blocked", "PendingArrival", "Ineligible", "OffDuty", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SessionRouteAssignmentStatus implements BaseProviderModel {
    Unknown("UNKNOWN"),
    Active("ACTIVE"),
    Blocked("BLOCKED"),
    PendingArrival("PENDING_ARRIVAL"),
    Ineligible(EarningsConstants.INELIGIBLE),
    OffDuty("OFF_DUTY");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    SessionRouteAssignmentStatus(String str) {
        this.value = str;
    }

    public static EnumEntries<SessionRouteAssignmentStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
