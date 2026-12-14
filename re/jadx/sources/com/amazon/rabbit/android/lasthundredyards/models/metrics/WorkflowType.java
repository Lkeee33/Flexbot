package com.amazon.rabbit.android.lasthundredyards.models.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkflowType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/models/metrics/WorkflowType;", "", "workflowType", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWorkflowType", "()Ljava/lang/String;", "LEGACY", "BRIC", "TBAR_SPECIALTY", "TBAR_FIPS", "TBAR_LOCAL", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WorkflowType {
    LEGACY("legacy"),
    BRIC("bric"),
    TBAR_SPECIALTY("tbar_specialty"),
    TBAR_FIPS("tbar_fips"),
    TBAR_LOCAL("tbar_local");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String workflowType;

    WorkflowType(String str) {
        this.workflowType = str;
    }

    public static EnumEntries<WorkflowType> getEntries() {
        return $ENTRIES;
    }

    public final String getWorkflowType() {
        return this.workflowType;
    }
}
