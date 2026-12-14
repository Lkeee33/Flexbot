package com.amazon.rabbit.activityhub.challengesV2.widget;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MilestonesProgressBarViewStateUtils.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/widget/PromotionMilestoneStatus;", "", "<init>", "(Ljava/lang/String;I)V", "UPCOMING_NOT_STARTED", "ACTIVE_MILESTONE_LOCKED", "ACTIVE_MILESTONE_IN_PROGRESS", "ACTIVE_MILESTONE_COMPLETED", "PROMOTION_COMPLETED", "EXPIRED_NOT_STARTED", "EXPIRED_IN_PROGRESS", "EXPIRED_PARTIALLY_COMPLETED", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PromotionMilestoneStatus {
    UPCOMING_NOT_STARTED,
    ACTIVE_MILESTONE_LOCKED,
    ACTIVE_MILESTONE_IN_PROGRESS,
    ACTIVE_MILESTONE_COMPLETED,
    PROMOTION_COMPLETED,
    EXPIRED_NOT_STARTED,
    EXPIRED_IN_PROGRESS,
    EXPIRED_PARTIALLY_COMPLETED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<PromotionMilestoneStatus> getEntries() {
        return $ENTRIES;
    }
}
