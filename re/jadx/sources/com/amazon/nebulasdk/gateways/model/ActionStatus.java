package com.amazon.nebulasdk.gateways.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ActionStatus.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0004\u001a\u00020\u0003J\u0006\u0010\u0002\u001a\u00020\u0003R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/nebulasdk/gateways/model/ActionStatus;", "", "isFailure", "", "isFailureRetryable", "<init>", "(Ljava/lang/String;IZZ)V", "IN_PROGRESS", "SUCCESS", "FAILURE", "FAILURE_RETRYABLE", "FAILURE_LOCK_JAMMED", "FAILURE_NON_TERMINAL", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ActionStatus {
    IN_PROGRESS(false, false),
    SUCCESS(false, false),
    FAILURE(true, false),
    FAILURE_RETRYABLE(true, true),
    FAILURE_LOCK_JAMMED(true, true),
    FAILURE_NON_TERMINAL(true, true);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public final boolean isFailure;
    public final boolean isFailureRetryable;

    ActionStatus(boolean z2, boolean z3) {
        this.isFailure = z2;
        this.isFailureRetryable = z3;
    }

    public static EnumEntries<ActionStatus> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: isFailure, reason: from getter */
    public final boolean getIsFailure() {
        return this.isFailure;
    }

    public final boolean isFailureRetryable() {
        return this.isFailure && this.isFailureRetryable;
    }
}
