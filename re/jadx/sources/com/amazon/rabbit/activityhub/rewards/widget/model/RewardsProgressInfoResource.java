package com.amazon.rabbit.activityhub.rewards.widget.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDefinition.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016JR\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\nHÖ\u0081\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsProgressInfoResource;", "", "isDisabled", "", "rewardsProgressContentText", "Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsProgressContentText;", "rewardsProgress", "", "rewardsMaxProgress", "bgColorId", "", "nextTierNumberIconId", "<init>", "(ZLcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsProgressContentText;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)V", "()Z", "getRewardsProgressContentText", "()Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsProgressContentText;", "getRewardsProgress", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRewardsMaxProgress", "getBgColorId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNextTierNumberIconId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ZLcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsProgressContentText;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsProgressInfoResource;", "equals", "other", "hashCode", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsProgressInfoResource {
    public static final int $stable = 0;
    private final Integer bgColorId;
    private final boolean isDisabled;
    private final Integer nextTierNumberIconId;
    private final Long rewardsMaxProgress;
    private final Long rewardsProgress;
    private final RewardsProgressContentText rewardsProgressContentText;

    public RewardsProgressInfoResource(boolean z2, RewardsProgressContentText rewardsProgressContentText, Long l2, Long l3, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(rewardsProgressContentText, "rewardsProgressContentText");
        this.isDisabled = z2;
        this.rewardsProgressContentText = rewardsProgressContentText;
        this.rewardsProgress = l2;
        this.rewardsMaxProgress = l3;
        this.bgColorId = num;
        this.nextTierNumberIconId = num2;
    }

    public static /* synthetic */ RewardsProgressInfoResource copy$default(RewardsProgressInfoResource rewardsProgressInfoResource, boolean z2, RewardsProgressContentText rewardsProgressContentText, Long l2, Long l3, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = rewardsProgressInfoResource.isDisabled;
        }
        if ((i2 & 2) != 0) {
            rewardsProgressContentText = rewardsProgressInfoResource.rewardsProgressContentText;
        }
        if ((i2 & 4) != 0) {
            l2 = rewardsProgressInfoResource.rewardsProgress;
        }
        if ((i2 & 8) != 0) {
            l3 = rewardsProgressInfoResource.rewardsMaxProgress;
        }
        if ((i2 & 16) != 0) {
            num = rewardsProgressInfoResource.bgColorId;
        }
        if ((i2 & 32) != 0) {
            num2 = rewardsProgressInfoResource.nextTierNumberIconId;
        }
        Integer num3 = num;
        Integer num4 = num2;
        return rewardsProgressInfoResource.copy(z2, rewardsProgressContentText, l2, l3, num3, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsDisabled() {
        return this.isDisabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RewardsProgressContentText getRewardsProgressContentText() {
        return this.rewardsProgressContentText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getRewardsProgress() {
        return this.rewardsProgress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getRewardsMaxProgress() {
        return this.rewardsMaxProgress;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getBgColorId() {
        return this.bgColorId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getNextTierNumberIconId() {
        return this.nextTierNumberIconId;
    }

    public final RewardsProgressInfoResource copy(boolean isDisabled, RewardsProgressContentText rewardsProgressContentText, Long rewardsProgress, Long rewardsMaxProgress, Integer bgColorId, Integer nextTierNumberIconId) {
        Intrinsics.checkNotNullParameter(rewardsProgressContentText, "rewardsProgressContentText");
        return new RewardsProgressInfoResource(isDisabled, rewardsProgressContentText, rewardsProgress, rewardsMaxProgress, bgColorId, nextTierNumberIconId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsProgressInfoResource)) {
            return false;
        }
        RewardsProgressInfoResource rewardsProgressInfoResource = (RewardsProgressInfoResource) other;
        return this.isDisabled == rewardsProgressInfoResource.isDisabled && Intrinsics.areEqual(this.rewardsProgressContentText, rewardsProgressInfoResource.rewardsProgressContentText) && Intrinsics.areEqual(this.rewardsProgress, rewardsProgressInfoResource.rewardsProgress) && Intrinsics.areEqual(this.rewardsMaxProgress, rewardsProgressInfoResource.rewardsMaxProgress) && Intrinsics.areEqual(this.bgColorId, rewardsProgressInfoResource.bgColorId) && Intrinsics.areEqual(this.nextTierNumberIconId, rewardsProgressInfoResource.nextTierNumberIconId);
    }

    public final Integer getBgColorId() {
        return this.bgColorId;
    }

    public final Integer getNextTierNumberIconId() {
        return this.nextTierNumberIconId;
    }

    public final Long getRewardsMaxProgress() {
        return this.rewardsMaxProgress;
    }

    public final Long getRewardsProgress() {
        return this.rewardsProgress;
    }

    public final RewardsProgressContentText getRewardsProgressContentText() {
        return this.rewardsProgressContentText;
    }

    public int hashCode() {
        int iHashCode = (this.rewardsProgressContentText.hashCode() + (Boolean.hashCode(this.isDisabled) * 31)) * 31;
        Long l2 = this.rewardsProgress;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.rewardsMaxProgress;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.bgColorId;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.nextTierNumberIconId;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final boolean isDisabled() {
        return this.isDisabled;
    }

    public String toString() {
        return "RewardsProgressInfoResource(isDisabled=" + this.isDisabled + ", rewardsProgressContentText=" + this.rewardsProgressContentText + ", rewardsProgress=" + this.rewardsProgress + ", rewardsMaxProgress=" + this.rewardsMaxProgress + ", bgColorId=" + this.bgColorId + ", nextTierNumberIconId=" + this.nextTierNumberIconId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
