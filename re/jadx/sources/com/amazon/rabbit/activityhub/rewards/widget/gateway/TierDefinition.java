package com.amazon.rabbit.activityhub.rewards.widget.gateway;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDefinitionGateway.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016Jr\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010&J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0016R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001a\u0010\u0016R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001b\u0010\u0016¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/TierDefinition;", "", "tierId", "", "tierDisplayNameId", "tierDescription", "tierUnlockedRewardIconId", "", "tierLockedRewardIconId", "tierDisabledRewardIconId", "tierNumUnlockedSpotGraphicsId", "tierNumLockedSpotGraphicsId", "tierNumDisabledSpotGraphicsId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getTierId", "()Ljava/lang/String;", "getTierDisplayNameId", "getTierDescription", "getTierUnlockedRewardIconId", "()I", "getTierLockedRewardIconId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTierDisabledRewardIconId", "getTierNumUnlockedSpotGraphicsId", "getTierNumLockedSpotGraphicsId", "getTierNumDisabledSpotGraphicsId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/TierDefinition;", "equals", "", "other", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TierDefinition {
    public static final int $stable = 0;
    private final String tierDescription;
    private final Integer tierDisabledRewardIconId;
    private final String tierDisplayNameId;
    private final String tierId;
    private final Integer tierLockedRewardIconId;
    private final Integer tierNumDisabledSpotGraphicsId;
    private final Integer tierNumLockedSpotGraphicsId;
    private final Integer tierNumUnlockedSpotGraphicsId;
    private final int tierUnlockedRewardIconId;

    public TierDefinition(String tierId, String tierDisplayNameId, String tierDescription, int i2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        Intrinsics.checkNotNullParameter(tierId, "tierId");
        Intrinsics.checkNotNullParameter(tierDisplayNameId, "tierDisplayNameId");
        Intrinsics.checkNotNullParameter(tierDescription, "tierDescription");
        this.tierId = tierId;
        this.tierDisplayNameId = tierDisplayNameId;
        this.tierDescription = tierDescription;
        this.tierUnlockedRewardIconId = i2;
        this.tierLockedRewardIconId = num;
        this.tierDisabledRewardIconId = num2;
        this.tierNumUnlockedSpotGraphicsId = num3;
        this.tierNumLockedSpotGraphicsId = num4;
        this.tierNumDisabledSpotGraphicsId = num5;
    }

    public /* synthetic */ TierDefinition(String str, String str2, String str3, int i2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i2, (i3 & 16) != 0 ? null : num, (i3 & 32) != 0 ? null : num2, (i3 & 64) != 0 ? null : num3, (i3 & 128) != 0 ? null : num4, (i3 & 256) != 0 ? null : num5);
    }

    public static /* synthetic */ TierDefinition copy$default(TierDefinition tierDefinition, String str, String str2, String str3, int i2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = tierDefinition.tierId;
        }
        if ((i3 & 2) != 0) {
            str2 = tierDefinition.tierDisplayNameId;
        }
        if ((i3 & 4) != 0) {
            str3 = tierDefinition.tierDescription;
        }
        if ((i3 & 8) != 0) {
            i2 = tierDefinition.tierUnlockedRewardIconId;
        }
        if ((i3 & 16) != 0) {
            num = tierDefinition.tierLockedRewardIconId;
        }
        if ((i3 & 32) != 0) {
            num2 = tierDefinition.tierDisabledRewardIconId;
        }
        if ((i3 & 64) != 0) {
            num3 = tierDefinition.tierNumUnlockedSpotGraphicsId;
        }
        if ((i3 & 128) != 0) {
            num4 = tierDefinition.tierNumLockedSpotGraphicsId;
        }
        if ((i3 & 256) != 0) {
            num5 = tierDefinition.tierNumDisabledSpotGraphicsId;
        }
        Integer num6 = num4;
        Integer num7 = num5;
        Integer num8 = num2;
        Integer num9 = num3;
        Integer num10 = num;
        String str4 = str3;
        return tierDefinition.copy(str, str2, str4, i2, num10, num8, num9, num6, num7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTierId() {
        return this.tierId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTierDisplayNameId() {
        return this.tierDisplayNameId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTierDescription() {
        return this.tierDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTierUnlockedRewardIconId() {
        return this.tierUnlockedRewardIconId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTierLockedRewardIconId() {
        return this.tierLockedRewardIconId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getTierDisabledRewardIconId() {
        return this.tierDisabledRewardIconId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getTierNumUnlockedSpotGraphicsId() {
        return this.tierNumUnlockedSpotGraphicsId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getTierNumLockedSpotGraphicsId() {
        return this.tierNumLockedSpotGraphicsId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getTierNumDisabledSpotGraphicsId() {
        return this.tierNumDisabledSpotGraphicsId;
    }

    public final TierDefinition copy(String tierId, String tierDisplayNameId, String tierDescription, int tierUnlockedRewardIconId, Integer tierLockedRewardIconId, Integer tierDisabledRewardIconId, Integer tierNumUnlockedSpotGraphicsId, Integer tierNumLockedSpotGraphicsId, Integer tierNumDisabledSpotGraphicsId) {
        Intrinsics.checkNotNullParameter(tierId, "tierId");
        Intrinsics.checkNotNullParameter(tierDisplayNameId, "tierDisplayNameId");
        Intrinsics.checkNotNullParameter(tierDescription, "tierDescription");
        return new TierDefinition(tierId, tierDisplayNameId, tierDescription, tierUnlockedRewardIconId, tierLockedRewardIconId, tierDisabledRewardIconId, tierNumUnlockedSpotGraphicsId, tierNumLockedSpotGraphicsId, tierNumDisabledSpotGraphicsId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TierDefinition)) {
            return false;
        }
        TierDefinition tierDefinition = (TierDefinition) other;
        return Intrinsics.areEqual(this.tierId, tierDefinition.tierId) && Intrinsics.areEqual(this.tierDisplayNameId, tierDefinition.tierDisplayNameId) && Intrinsics.areEqual(this.tierDescription, tierDefinition.tierDescription) && this.tierUnlockedRewardIconId == tierDefinition.tierUnlockedRewardIconId && Intrinsics.areEqual(this.tierLockedRewardIconId, tierDefinition.tierLockedRewardIconId) && Intrinsics.areEqual(this.tierDisabledRewardIconId, tierDefinition.tierDisabledRewardIconId) && Intrinsics.areEqual(this.tierNumUnlockedSpotGraphicsId, tierDefinition.tierNumUnlockedSpotGraphicsId) && Intrinsics.areEqual(this.tierNumLockedSpotGraphicsId, tierDefinition.tierNumLockedSpotGraphicsId) && Intrinsics.areEqual(this.tierNumDisabledSpotGraphicsId, tierDefinition.tierNumDisabledSpotGraphicsId);
    }

    public final String getTierDescription() {
        return this.tierDescription;
    }

    public final Integer getTierDisabledRewardIconId() {
        return this.tierDisabledRewardIconId;
    }

    public final String getTierDisplayNameId() {
        return this.tierDisplayNameId;
    }

    public final String getTierId() {
        return this.tierId;
    }

    public final Integer getTierLockedRewardIconId() {
        return this.tierLockedRewardIconId;
    }

    public final Integer getTierNumDisabledSpotGraphicsId() {
        return this.tierNumDisabledSpotGraphicsId;
    }

    public final Integer getTierNumLockedSpotGraphicsId() {
        return this.tierNumLockedSpotGraphicsId;
    }

    public final Integer getTierNumUnlockedSpotGraphicsId() {
        return this.tierNumUnlockedSpotGraphicsId;
    }

    public final int getTierUnlockedRewardIconId() {
        return this.tierUnlockedRewardIconId;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.tierUnlockedRewardIconId, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.tierId.hashCode() * 31, 31, this.tierDisplayNameId), 31, this.tierDescription), 31);
        Integer num = this.tierLockedRewardIconId;
        int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.tierDisabledRewardIconId;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.tierNumUnlockedSpotGraphicsId;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.tierNumLockedSpotGraphicsId;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.tierNumDisabledSpotGraphicsId;
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public String toString() {
        String str = this.tierId;
        String str2 = this.tierDisplayNameId;
        String str3 = this.tierDescription;
        int i2 = this.tierUnlockedRewardIconId;
        Integer num = this.tierLockedRewardIconId;
        Integer num2 = this.tierDisabledRewardIconId;
        Integer num3 = this.tierNumUnlockedSpotGraphicsId;
        Integer num4 = this.tierNumLockedSpotGraphicsId;
        Integer num5 = this.tierNumDisabledSpotGraphicsId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("TierDefinition(tierId=", str, ", tierDisplayNameId=", str2, ", tierDescription=");
        F$$ExternalSyntheticOutline3.m(i2, str3, ", tierUnlockedRewardIconId=", ", tierLockedRewardIconId=", sbM);
        Util$$ExternalSyntheticOutline0.m(sbM, num, ", tierDisabledRewardIconId=", num2, ", tierNumUnlockedSpotGraphicsId=");
        Util$$ExternalSyntheticOutline0.m(sbM, num3, ", tierNumLockedSpotGraphicsId=", num4, ", tierNumDisabledSpotGraphicsId=");
        return Transition$$ExternalSyntheticLambda2.m(sbM, num5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
