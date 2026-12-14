package com.amazon.rabbit.doorstepservices.metrics.exchange;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ExchangeMetricsHelper.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/metrics/exchange/UpdateEVCAmountSyncOutcome;", "", "isSuccess", "", "<init>", "(Ljava/lang/String;IZ)V", "()Z", "ACTION_ACCEPTED", "MISSING_REQUIRED_DATA", "ACTION_REJECTED", "ACTION_PREPARATION_FAILED", "ACTION_SUBMISSION_FAILED", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum UpdateEVCAmountSyncOutcome {
    ACTION_ACCEPTED(true),
    MISSING_REQUIRED_DATA(false),
    ACTION_REJECTED(false),
    ACTION_PREPARATION_FAILED(false),
    ACTION_SUBMISSION_FAILED(false);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final boolean isSuccess;

    UpdateEVCAmountSyncOutcome(boolean z2) {
        this.isSuccess = z2;
    }

    public static EnumEntries<UpdateEVCAmountSyncOutcome> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: isSuccess, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }
}
