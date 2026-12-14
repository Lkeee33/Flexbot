package com.amazon.rabbit.activityhub.rewards.levelDetails.gateway;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsLevelDetailsDefinitionGateway.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/levelDetails/gateway/TierIconLabelDefinition;", "", "lockedTierIconLabelId", "Lcom/amazon/rabbit/activityhub/resources/StringKey;", "unlockedTierIconLabelId", "atRiskTierIconLabelId", "<init>", "(Lcom/amazon/rabbit/activityhub/resources/StringKey;Lcom/amazon/rabbit/activityhub/resources/StringKey;Lcom/amazon/rabbit/activityhub/resources/StringKey;)V", "getLockedTierIconLabelId", "()Lcom/amazon/rabbit/activityhub/resources/StringKey;", "getUnlockedTierIconLabelId", "getAtRiskTierIconLabelId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TierIconLabelDefinition {
    public static final int $stable = 0;
    private final StringKey atRiskTierIconLabelId;
    private final StringKey lockedTierIconLabelId;
    private final StringKey unlockedTierIconLabelId;

    public TierIconLabelDefinition(StringKey lockedTierIconLabelId, StringKey unlockedTierIconLabelId, StringKey atRiskTierIconLabelId) {
        Intrinsics.checkNotNullParameter(lockedTierIconLabelId, "lockedTierIconLabelId");
        Intrinsics.checkNotNullParameter(unlockedTierIconLabelId, "unlockedTierIconLabelId");
        Intrinsics.checkNotNullParameter(atRiskTierIconLabelId, "atRiskTierIconLabelId");
        this.lockedTierIconLabelId = lockedTierIconLabelId;
        this.unlockedTierIconLabelId = unlockedTierIconLabelId;
        this.atRiskTierIconLabelId = atRiskTierIconLabelId;
    }

    public static /* synthetic */ TierIconLabelDefinition copy$default(TierIconLabelDefinition tierIconLabelDefinition, StringKey stringKey, StringKey stringKey2, StringKey stringKey3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stringKey = tierIconLabelDefinition.lockedTierIconLabelId;
        }
        if ((i2 & 2) != 0) {
            stringKey2 = tierIconLabelDefinition.unlockedTierIconLabelId;
        }
        if ((i2 & 4) != 0) {
            stringKey3 = tierIconLabelDefinition.atRiskTierIconLabelId;
        }
        return tierIconLabelDefinition.copy(stringKey, stringKey2, stringKey3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StringKey getLockedTierIconLabelId() {
        return this.lockedTierIconLabelId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StringKey getUnlockedTierIconLabelId() {
        return this.unlockedTierIconLabelId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StringKey getAtRiskTierIconLabelId() {
        return this.atRiskTierIconLabelId;
    }

    public final TierIconLabelDefinition copy(StringKey lockedTierIconLabelId, StringKey unlockedTierIconLabelId, StringKey atRiskTierIconLabelId) {
        Intrinsics.checkNotNullParameter(lockedTierIconLabelId, "lockedTierIconLabelId");
        Intrinsics.checkNotNullParameter(unlockedTierIconLabelId, "unlockedTierIconLabelId");
        Intrinsics.checkNotNullParameter(atRiskTierIconLabelId, "atRiskTierIconLabelId");
        return new TierIconLabelDefinition(lockedTierIconLabelId, unlockedTierIconLabelId, atRiskTierIconLabelId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TierIconLabelDefinition)) {
            return false;
        }
        TierIconLabelDefinition tierIconLabelDefinition = (TierIconLabelDefinition) other;
        return this.lockedTierIconLabelId == tierIconLabelDefinition.lockedTierIconLabelId && this.unlockedTierIconLabelId == tierIconLabelDefinition.unlockedTierIconLabelId && this.atRiskTierIconLabelId == tierIconLabelDefinition.atRiskTierIconLabelId;
    }

    public final StringKey getAtRiskTierIconLabelId() {
        return this.atRiskTierIconLabelId;
    }

    public final StringKey getLockedTierIconLabelId() {
        return this.lockedTierIconLabelId;
    }

    public final StringKey getUnlockedTierIconLabelId() {
        return this.unlockedTierIconLabelId;
    }

    public int hashCode() {
        return this.atRiskTierIconLabelId.hashCode() + ((this.unlockedTierIconLabelId.hashCode() + (this.lockedTierIconLabelId.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "TierIconLabelDefinition(lockedTierIconLabelId=" + this.lockedTierIconLabelId + ", unlockedTierIconLabelId=" + this.unlockedTierIconLabelId + ", atRiskTierIconLabelId=" + this.atRiskTierIconLabelId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
