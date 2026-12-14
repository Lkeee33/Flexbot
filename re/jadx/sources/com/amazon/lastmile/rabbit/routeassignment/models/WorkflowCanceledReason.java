package com.amazon.lastmile.rabbit.routeassignment.models;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkflowCanceledReason.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/WorkflowCanceledReason;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", StandardDeliveryMetrics.NONE, "ReArrivalRequired", "LegacyHandoff", "RedirectToHome", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WorkflowCanceledReason {
    None(StandardDeliveryMetrics.NONE),
    ReArrivalRequired("RE_ARRIVAL_REQUIRED"),
    LegacyHandoff("LEGACY_HANDOFF"),
    RedirectToHome("REDIRECT_TO_HOME");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    WorkflowCanceledReason(String str) {
        this.value = str;
    }

    public static EnumEntries<WorkflowCanceledReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
