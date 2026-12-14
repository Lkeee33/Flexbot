package com.amazon.rabbit.activityhub.statemachine;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.rewards.widget.gateway.TierDefinition;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDetailsChoice.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/activityhub/statemachine/RewardsDetailsChoice;", "", "workflowType", "Lcom/amazon/rabbit/activityhub/statemachine/RewardsDetailsChoiceWorkflowType;", "tierDefinition", "Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/TierDefinition;", "rewardsTierLevel", "", "<init>", "(Lcom/amazon/rabbit/activityhub/statemachine/RewardsDetailsChoiceWorkflowType;Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/TierDefinition;Ljava/lang/String;)V", "getWorkflowType", "()Lcom/amazon/rabbit/activityhub/statemachine/RewardsDetailsChoiceWorkflowType;", "getTierDefinition", "()Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/TierDefinition;", "getRewardsTierLevel", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsDetailsChoice {
    public static final int $stable = 0;
    private final String rewardsTierLevel;
    private final TierDefinition tierDefinition;
    private final RewardsDetailsChoiceWorkflowType workflowType;

    public RewardsDetailsChoice(RewardsDetailsChoiceWorkflowType workflowType, TierDefinition tierDefinition, String str) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.workflowType = workflowType;
        this.tierDefinition = tierDefinition;
        this.rewardsTierLevel = str;
    }

    public /* synthetic */ RewardsDetailsChoice(RewardsDetailsChoiceWorkflowType rewardsDetailsChoiceWorkflowType, TierDefinition tierDefinition, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(rewardsDetailsChoiceWorkflowType, (i2 & 2) != 0 ? null : tierDefinition, (i2 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ RewardsDetailsChoice copy$default(RewardsDetailsChoice rewardsDetailsChoice, RewardsDetailsChoiceWorkflowType rewardsDetailsChoiceWorkflowType, TierDefinition tierDefinition, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rewardsDetailsChoiceWorkflowType = rewardsDetailsChoice.workflowType;
        }
        if ((i2 & 2) != 0) {
            tierDefinition = rewardsDetailsChoice.tierDefinition;
        }
        if ((i2 & 4) != 0) {
            str = rewardsDetailsChoice.rewardsTierLevel;
        }
        return rewardsDetailsChoice.copy(rewardsDetailsChoiceWorkflowType, tierDefinition, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RewardsDetailsChoiceWorkflowType getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TierDefinition getTierDefinition() {
        return this.tierDefinition;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRewardsTierLevel() {
        return this.rewardsTierLevel;
    }

    public final RewardsDetailsChoice copy(RewardsDetailsChoiceWorkflowType workflowType, TierDefinition tierDefinition, String rewardsTierLevel) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new RewardsDetailsChoice(workflowType, tierDefinition, rewardsTierLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsDetailsChoice)) {
            return false;
        }
        RewardsDetailsChoice rewardsDetailsChoice = (RewardsDetailsChoice) other;
        return this.workflowType == rewardsDetailsChoice.workflowType && Intrinsics.areEqual(this.tierDefinition, rewardsDetailsChoice.tierDefinition) && Intrinsics.areEqual(this.rewardsTierLevel, rewardsDetailsChoice.rewardsTierLevel);
    }

    public final String getRewardsTierLevel() {
        return this.rewardsTierLevel;
    }

    public final TierDefinition getTierDefinition() {
        return this.tierDefinition;
    }

    public final RewardsDetailsChoiceWorkflowType getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        int iHashCode = this.workflowType.hashCode() * 31;
        TierDefinition tierDefinition = this.tierDefinition;
        int iHashCode2 = (iHashCode + (tierDefinition == null ? 0 : tierDefinition.hashCode())) * 31;
        String str = this.rewardsTierLevel;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        RewardsDetailsChoiceWorkflowType rewardsDetailsChoiceWorkflowType = this.workflowType;
        TierDefinition tierDefinition = this.tierDefinition;
        String str = this.rewardsTierLevel;
        StringBuilder sb = new StringBuilder("RewardsDetailsChoice(workflowType=");
        sb.append(rewardsDetailsChoiceWorkflowType);
        sb.append(", tierDefinition=");
        sb.append(tierDefinition);
        sb.append(", rewardsTierLevel=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
