package com.amazon.rabbit.android.onroad.core.substops;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SubstopCompletionStatus.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/substops/SubstopCompletionStatus;", "", "isActionable", "", "<init>", "(Ljava/lang/String;IZ)V", "()Z", "PENDING", "REATTEMPTABLE", "SUCCESS", "FAILED", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SubstopCompletionStatus {
    PENDING(true),
    REATTEMPTABLE(true),
    SUCCESS(false),
    FAILED(false);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final boolean isActionable;

    SubstopCompletionStatus(boolean z2) {
        this.isActionable = z2;
    }

    public static EnumEntries<SubstopCompletionStatus> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: isActionable, reason: from getter */
    public final boolean getIsActionable() {
        return this.isActionable;
    }
}
