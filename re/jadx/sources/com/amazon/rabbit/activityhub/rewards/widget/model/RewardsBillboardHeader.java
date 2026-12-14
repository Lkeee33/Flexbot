package com.amazon.rabbit.activityhub.rewards.widget.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: RewardsDefinition.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBillboardHeader;", "", "isDisabled", "", "textId", "Lcom/amazon/rabbit/activityhub/resources/StringKey;", "<init>", "(ZLcom/amazon/rabbit/activityhub/resources/StringKey;)V", "()Z", "getTextId", "()Lcom/amazon/rabbit/activityhub/resources/StringKey;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsBillboardHeader {
    public static final int $stable = 0;
    private final boolean isDisabled;
    private final StringKey textId;

    public RewardsBillboardHeader(boolean z2, StringKey stringKey) {
        this.isDisabled = z2;
        this.textId = stringKey;
    }

    public static /* synthetic */ RewardsBillboardHeader copy$default(RewardsBillboardHeader rewardsBillboardHeader, boolean z2, StringKey stringKey, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = rewardsBillboardHeader.isDisabled;
        }
        if ((i2 & 2) != 0) {
            stringKey = rewardsBillboardHeader.textId;
        }
        return rewardsBillboardHeader.copy(z2, stringKey);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsDisabled() {
        return this.isDisabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StringKey getTextId() {
        return this.textId;
    }

    public final RewardsBillboardHeader copy(boolean isDisabled, StringKey textId) {
        return new RewardsBillboardHeader(isDisabled, textId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsBillboardHeader)) {
            return false;
        }
        RewardsBillboardHeader rewardsBillboardHeader = (RewardsBillboardHeader) other;
        return this.isDisabled == rewardsBillboardHeader.isDisabled && this.textId == rewardsBillboardHeader.textId;
    }

    public final StringKey getTextId() {
        return this.textId;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isDisabled) * 31;
        StringKey stringKey = this.textId;
        return iHashCode + (stringKey == null ? 0 : stringKey.hashCode());
    }

    public final boolean isDisabled() {
        return this.isDisabled;
    }

    public String toString() {
        return "RewardsBillboardHeader(isDisabled=" + this.isDisabled + ", textId=" + this.textId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
