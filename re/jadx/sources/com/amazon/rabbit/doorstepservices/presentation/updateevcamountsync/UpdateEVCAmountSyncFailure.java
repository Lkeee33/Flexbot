package com.amazon.rabbit.doorstepservices.presentation.updateevcamountsync;

import com.amazon.rabbit.doorstepservices.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: UpdateEVCAmountSyncInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncFailure;", "", "messageResource", "", "isRetryable", "", "<init>", "(Ljava/lang/String;IIZ)V", "getMessageResource", "()I", "()Z", "MISSING_REQUIRED_DATA", "SYNC_FAILED", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum UpdateEVCAmountSyncFailure {
    MISSING_REQUIRED_DATA(R.string.update_evc_amount_missing_required_data, false),
    SYNC_FAILED(R.string.update_evc_amount_sync_failed, true);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final boolean isRetryable;
    private final int messageResource;

    UpdateEVCAmountSyncFailure(int i2, boolean z2) {
        this.messageResource = i2;
        this.isRetryable = z2;
    }

    public static EnumEntries<UpdateEVCAmountSyncFailure> getEntries() {
        return $ENTRIES;
    }

    public final int getMessageResource() {
        return this.messageResource;
    }

    /* JADX INFO: renamed from: isRetryable, reason: from getter */
    public final boolean getIsRetryable() {
        return this.isRetryable;
    }
}
