package com.amazon.rabbit.activityhub.rewards.levelDetails.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.rewards.widget.gateway.TierDefinition;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsLevelDetailsContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/levelDetails/bric/RewardsLevelDetailsContract;", "", "tierDefinition", "Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/TierDefinition;", "rewardsTierLevel", "", "<init>", "(Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/TierDefinition;Ljava/lang/String;)V", "getTierDefinition", "()Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/TierDefinition;", "getRewardsTierLevel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsLevelDetailsContract {
    public static final int $stable = 0;
    private final String rewardsTierLevel;
    private final TierDefinition tierDefinition;

    public RewardsLevelDetailsContract(TierDefinition tierDefinition, String str) {
        this.tierDefinition = tierDefinition;
        this.rewardsTierLevel = str;
    }

    public static /* synthetic */ RewardsLevelDetailsContract copy$default(RewardsLevelDetailsContract rewardsLevelDetailsContract, TierDefinition tierDefinition, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            tierDefinition = rewardsLevelDetailsContract.tierDefinition;
        }
        if ((i2 & 2) != 0) {
            str = rewardsLevelDetailsContract.rewardsTierLevel;
        }
        return rewardsLevelDetailsContract.copy(tierDefinition, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TierDefinition getTierDefinition() {
        return this.tierDefinition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRewardsTierLevel() {
        return this.rewardsTierLevel;
    }

    public final RewardsLevelDetailsContract copy(TierDefinition tierDefinition, String rewardsTierLevel) {
        return new RewardsLevelDetailsContract(tierDefinition, rewardsTierLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsLevelDetailsContract)) {
            return false;
        }
        RewardsLevelDetailsContract rewardsLevelDetailsContract = (RewardsLevelDetailsContract) other;
        return Intrinsics.areEqual(this.tierDefinition, rewardsLevelDetailsContract.tierDefinition) && Intrinsics.areEqual(this.rewardsTierLevel, rewardsLevelDetailsContract.rewardsTierLevel);
    }

    public final String getRewardsTierLevel() {
        return this.rewardsTierLevel;
    }

    public final TierDefinition getTierDefinition() {
        return this.tierDefinition;
    }

    public int hashCode() {
        TierDefinition tierDefinition = this.tierDefinition;
        int iHashCode = (tierDefinition == null ? 0 : tierDefinition.hashCode()) * 31;
        String str = this.rewardsTierLevel;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "RewardsLevelDetailsContract(tierDefinition=" + this.tierDefinition + ", rewardsTierLevel=" + this.rewardsTierLevel + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
