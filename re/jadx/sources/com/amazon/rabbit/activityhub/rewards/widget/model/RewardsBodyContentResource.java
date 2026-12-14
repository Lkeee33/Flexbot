package com.amazon.rabbit.activityhub.rewards.widget.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDefinition.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JD\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBodyContentResource;", "", "isDisabled", "", "rewardsBillboardHeader", "Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBillboardHeader;", "rewardsTitleTextId", "Lcom/amazon/rabbit/activityhub/resources/StringKey;", "rewardsIconId", "", "rewardsBodyContentText", "Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBodyContentText;", "<init>", "(ZLcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBillboardHeader;Lcom/amazon/rabbit/activityhub/resources/StringKey;Ljava/lang/Integer;Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBodyContentText;)V", "()Z", "getRewardsBillboardHeader", "()Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBillboardHeader;", "getRewardsTitleTextId", "()Lcom/amazon/rabbit/activityhub/resources/StringKey;", "getRewardsIconId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRewardsBodyContentText", "()Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBodyContentText;", "component1", "component2", "component3", "component4", "component5", "copy", "(ZLcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBillboardHeader;Lcom/amazon/rabbit/activityhub/resources/StringKey;Ljava/lang/Integer;Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBodyContentText;)Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBodyContentResource;", "equals", "other", "hashCode", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsBodyContentResource {
    public static final int $stable = 0;
    private final boolean isDisabled;
    private final RewardsBillboardHeader rewardsBillboardHeader;
    private final RewardsBodyContentText rewardsBodyContentText;
    private final Integer rewardsIconId;
    private final StringKey rewardsTitleTextId;

    public RewardsBodyContentResource(boolean z2, RewardsBillboardHeader rewardsBillboardHeader, StringKey stringKey, Integer num, RewardsBodyContentText rewardsBodyContentText) {
        Intrinsics.checkNotNullParameter(rewardsBillboardHeader, "rewardsBillboardHeader");
        Intrinsics.checkNotNullParameter(rewardsBodyContentText, "rewardsBodyContentText");
        this.isDisabled = z2;
        this.rewardsBillboardHeader = rewardsBillboardHeader;
        this.rewardsTitleTextId = stringKey;
        this.rewardsIconId = num;
        this.rewardsBodyContentText = rewardsBodyContentText;
    }

    public static /* synthetic */ RewardsBodyContentResource copy$default(RewardsBodyContentResource rewardsBodyContentResource, boolean z2, RewardsBillboardHeader rewardsBillboardHeader, StringKey stringKey, Integer num, RewardsBodyContentText rewardsBodyContentText, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = rewardsBodyContentResource.isDisabled;
        }
        if ((i2 & 2) != 0) {
            rewardsBillboardHeader = rewardsBodyContentResource.rewardsBillboardHeader;
        }
        if ((i2 & 4) != 0) {
            stringKey = rewardsBodyContentResource.rewardsTitleTextId;
        }
        if ((i2 & 8) != 0) {
            num = rewardsBodyContentResource.rewardsIconId;
        }
        if ((i2 & 16) != 0) {
            rewardsBodyContentText = rewardsBodyContentResource.rewardsBodyContentText;
        }
        RewardsBodyContentText rewardsBodyContentText2 = rewardsBodyContentText;
        StringKey stringKey2 = stringKey;
        return rewardsBodyContentResource.copy(z2, rewardsBillboardHeader, stringKey2, num, rewardsBodyContentText2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsDisabled() {
        return this.isDisabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RewardsBillboardHeader getRewardsBillboardHeader() {
        return this.rewardsBillboardHeader;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StringKey getRewardsTitleTextId() {
        return this.rewardsTitleTextId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getRewardsIconId() {
        return this.rewardsIconId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RewardsBodyContentText getRewardsBodyContentText() {
        return this.rewardsBodyContentText;
    }

    public final RewardsBodyContentResource copy(boolean isDisabled, RewardsBillboardHeader rewardsBillboardHeader, StringKey rewardsTitleTextId, Integer rewardsIconId, RewardsBodyContentText rewardsBodyContentText) {
        Intrinsics.checkNotNullParameter(rewardsBillboardHeader, "rewardsBillboardHeader");
        Intrinsics.checkNotNullParameter(rewardsBodyContentText, "rewardsBodyContentText");
        return new RewardsBodyContentResource(isDisabled, rewardsBillboardHeader, rewardsTitleTextId, rewardsIconId, rewardsBodyContentText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsBodyContentResource)) {
            return false;
        }
        RewardsBodyContentResource rewardsBodyContentResource = (RewardsBodyContentResource) other;
        return this.isDisabled == rewardsBodyContentResource.isDisabled && Intrinsics.areEqual(this.rewardsBillboardHeader, rewardsBodyContentResource.rewardsBillboardHeader) && this.rewardsTitleTextId == rewardsBodyContentResource.rewardsTitleTextId && Intrinsics.areEqual(this.rewardsIconId, rewardsBodyContentResource.rewardsIconId) && Intrinsics.areEqual(this.rewardsBodyContentText, rewardsBodyContentResource.rewardsBodyContentText);
    }

    public final RewardsBillboardHeader getRewardsBillboardHeader() {
        return this.rewardsBillboardHeader;
    }

    public final RewardsBodyContentText getRewardsBodyContentText() {
        return this.rewardsBodyContentText;
    }

    public final Integer getRewardsIconId() {
        return this.rewardsIconId;
    }

    public final StringKey getRewardsTitleTextId() {
        return this.rewardsTitleTextId;
    }

    public int hashCode() {
        int iHashCode = (this.rewardsBillboardHeader.hashCode() + (Boolean.hashCode(this.isDisabled) * 31)) * 31;
        StringKey stringKey = this.rewardsTitleTextId;
        int iHashCode2 = (iHashCode + (stringKey == null ? 0 : stringKey.hashCode())) * 31;
        Integer num = this.rewardsIconId;
        return this.rewardsBodyContentText.hashCode() + ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final boolean isDisabled() {
        return this.isDisabled;
    }

    public String toString() {
        return "RewardsBodyContentResource(isDisabled=" + this.isDisabled + ", rewardsBillboardHeader=" + this.rewardsBillboardHeader + ", rewardsTitleTextId=" + this.rewardsTitleTextId + ", rewardsIconId=" + this.rewardsIconId + ", rewardsBodyContentText=" + this.rewardsBodyContentText + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
