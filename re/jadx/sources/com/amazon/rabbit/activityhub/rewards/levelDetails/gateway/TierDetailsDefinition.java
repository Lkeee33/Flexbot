package com.amazon.rabbit.activityhub.rewards.levelDetails.gateway;

import a.D$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsLevelDetailsDefinitionGateway.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/levelDetails/gateway/TierDetailsDefinition;", "", "tierIconLabelId", "Lcom/amazon/rabbit/activityhub/rewards/levelDetails/gateway/TierIconLabelDefinition;", "tierDetailsGeneralIcon", "", "tierDetailsTexts", "", "Lcom/amazon/rabbit/activityhub/rewards/levelDetails/gateway/TextDefinition;", "<init>", "(Lcom/amazon/rabbit/activityhub/rewards/levelDetails/gateway/TierIconLabelDefinition;ILjava/util/List;)V", "getTierIconLabelId", "()Lcom/amazon/rabbit/activityhub/rewards/levelDetails/gateway/TierIconLabelDefinition;", "getTierDetailsGeneralIcon", "()I", "getTierDetailsTexts", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TierDetailsDefinition {
    public static final int $stable = 8;
    private final int tierDetailsGeneralIcon;
    private final List<TextDefinition> tierDetailsTexts;
    private final TierIconLabelDefinition tierIconLabelId;

    public TierDetailsDefinition(TierIconLabelDefinition tierIconLabelId, int i2, List<TextDefinition> tierDetailsTexts) {
        Intrinsics.checkNotNullParameter(tierIconLabelId, "tierIconLabelId");
        Intrinsics.checkNotNullParameter(tierDetailsTexts, "tierDetailsTexts");
        this.tierIconLabelId = tierIconLabelId;
        this.tierDetailsGeneralIcon = i2;
        this.tierDetailsTexts = tierDetailsTexts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TierDetailsDefinition copy$default(TierDetailsDefinition tierDetailsDefinition, TierIconLabelDefinition tierIconLabelDefinition, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            tierIconLabelDefinition = tierDetailsDefinition.tierIconLabelId;
        }
        if ((i3 & 2) != 0) {
            i2 = tierDetailsDefinition.tierDetailsGeneralIcon;
        }
        if ((i3 & 4) != 0) {
            list = tierDetailsDefinition.tierDetailsTexts;
        }
        return tierDetailsDefinition.copy(tierIconLabelDefinition, i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TierIconLabelDefinition getTierIconLabelId() {
        return this.tierIconLabelId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTierDetailsGeneralIcon() {
        return this.tierDetailsGeneralIcon;
    }

    public final List<TextDefinition> component3() {
        return this.tierDetailsTexts;
    }

    public final TierDetailsDefinition copy(TierIconLabelDefinition tierIconLabelId, int tierDetailsGeneralIcon, List<TextDefinition> tierDetailsTexts) {
        Intrinsics.checkNotNullParameter(tierIconLabelId, "tierIconLabelId");
        Intrinsics.checkNotNullParameter(tierDetailsTexts, "tierDetailsTexts");
        return new TierDetailsDefinition(tierIconLabelId, tierDetailsGeneralIcon, tierDetailsTexts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TierDetailsDefinition)) {
            return false;
        }
        TierDetailsDefinition tierDetailsDefinition = (TierDetailsDefinition) other;
        return Intrinsics.areEqual(this.tierIconLabelId, tierDetailsDefinition.tierIconLabelId) && this.tierDetailsGeneralIcon == tierDetailsDefinition.tierDetailsGeneralIcon && Intrinsics.areEqual(this.tierDetailsTexts, tierDetailsDefinition.tierDetailsTexts);
    }

    public final int getTierDetailsGeneralIcon() {
        return this.tierDetailsGeneralIcon;
    }

    public final List<TextDefinition> getTierDetailsTexts() {
        return this.tierDetailsTexts;
    }

    public final TierIconLabelDefinition getTierIconLabelId() {
        return this.tierIconLabelId;
    }

    public int hashCode() {
        return this.tierDetailsTexts.hashCode() + F$$ExternalSyntheticOutline0.m(this.tierDetailsGeneralIcon, this.tierIconLabelId.hashCode() * 31, 31);
    }

    public String toString() {
        TierIconLabelDefinition tierIconLabelDefinition = this.tierIconLabelId;
        int i2 = this.tierDetailsGeneralIcon;
        List<TextDefinition> list = this.tierDetailsTexts;
        StringBuilder sb = new StringBuilder("TierDetailsDefinition(tierIconLabelId=");
        sb.append(tierIconLabelDefinition);
        sb.append(", tierDetailsGeneralIcon=");
        sb.append(i2);
        sb.append(", tierDetailsTexts=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
