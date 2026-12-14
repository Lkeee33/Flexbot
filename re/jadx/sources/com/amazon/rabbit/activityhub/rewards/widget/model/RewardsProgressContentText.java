package com.amazon.rabbit.activityhub.rewards.widget.model;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: RewardsDefinition.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003JH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsProgressContentText;", "", "isDisabled", "", "textId", "Lcom/amazon/rabbit/activityhub/resources/StringKey;", "placeholderRemainingPointsToNextTier", "", "placeholderCurrentRewardWindowEndDate", "", "placeholderNextTierDisplayNameId", "<init>", "(ZLcom/amazon/rabbit/activityhub/resources/StringKey;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "getTextId", "()Lcom/amazon/rabbit/activityhub/resources/StringKey;", "getPlaceholderRemainingPointsToNextTier", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPlaceholderCurrentRewardWindowEndDate", "()Ljava/lang/String;", "getPlaceholderNextTierDisplayNameId", "component1", "component2", "component3", "component4", "component5", "copy", "(ZLcom/amazon/rabbit/activityhub/resources/StringKey;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsProgressContentText;", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsProgressContentText {
    public static final int $stable = 0;
    private final boolean isDisabled;
    private final String placeholderCurrentRewardWindowEndDate;
    private final String placeholderNextTierDisplayNameId;
    private final Long placeholderRemainingPointsToNextTier;
    private final StringKey textId;

    public RewardsProgressContentText(boolean z2, StringKey stringKey, Long l2, String str, String str2) {
        this.isDisabled = z2;
        this.textId = stringKey;
        this.placeholderRemainingPointsToNextTier = l2;
        this.placeholderCurrentRewardWindowEndDate = str;
        this.placeholderNextTierDisplayNameId = str2;
    }

    public static /* synthetic */ RewardsProgressContentText copy$default(RewardsProgressContentText rewardsProgressContentText, boolean z2, StringKey stringKey, Long l2, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = rewardsProgressContentText.isDisabled;
        }
        if ((i2 & 2) != 0) {
            stringKey = rewardsProgressContentText.textId;
        }
        if ((i2 & 4) != 0) {
            l2 = rewardsProgressContentText.placeholderRemainingPointsToNextTier;
        }
        if ((i2 & 8) != 0) {
            str = rewardsProgressContentText.placeholderCurrentRewardWindowEndDate;
        }
        if ((i2 & 16) != 0) {
            str2 = rewardsProgressContentText.placeholderNextTierDisplayNameId;
        }
        String str3 = str2;
        Long l3 = l2;
        return rewardsProgressContentText.copy(z2, stringKey, l3, str, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsDisabled() {
        return this.isDisabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StringKey getTextId() {
        return this.textId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getPlaceholderRemainingPointsToNextTier() {
        return this.placeholderRemainingPointsToNextTier;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlaceholderCurrentRewardWindowEndDate() {
        return this.placeholderCurrentRewardWindowEndDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlaceholderNextTierDisplayNameId() {
        return this.placeholderNextTierDisplayNameId;
    }

    public final RewardsProgressContentText copy(boolean isDisabled, StringKey textId, Long placeholderRemainingPointsToNextTier, String placeholderCurrentRewardWindowEndDate, String placeholderNextTierDisplayNameId) {
        return new RewardsProgressContentText(isDisabled, textId, placeholderRemainingPointsToNextTier, placeholderCurrentRewardWindowEndDate, placeholderNextTierDisplayNameId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsProgressContentText)) {
            return false;
        }
        RewardsProgressContentText rewardsProgressContentText = (RewardsProgressContentText) other;
        return this.isDisabled == rewardsProgressContentText.isDisabled && this.textId == rewardsProgressContentText.textId && Intrinsics.areEqual(this.placeholderRemainingPointsToNextTier, rewardsProgressContentText.placeholderRemainingPointsToNextTier) && Intrinsics.areEqual(this.placeholderCurrentRewardWindowEndDate, rewardsProgressContentText.placeholderCurrentRewardWindowEndDate) && Intrinsics.areEqual(this.placeholderNextTierDisplayNameId, rewardsProgressContentText.placeholderNextTierDisplayNameId);
    }

    public final String getPlaceholderCurrentRewardWindowEndDate() {
        return this.placeholderCurrentRewardWindowEndDate;
    }

    public final String getPlaceholderNextTierDisplayNameId() {
        return this.placeholderNextTierDisplayNameId;
    }

    public final Long getPlaceholderRemainingPointsToNextTier() {
        return this.placeholderRemainingPointsToNextTier;
    }

    public final StringKey getTextId() {
        return this.textId;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isDisabled) * 31;
        StringKey stringKey = this.textId;
        int iHashCode2 = (iHashCode + (stringKey == null ? 0 : stringKey.hashCode())) * 31;
        Long l2 = this.placeholderRemainingPointsToNextTier;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.placeholderCurrentRewardWindowEndDate;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.placeholderNextTierDisplayNameId;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isDisabled() {
        return this.isDisabled;
    }

    public String toString() {
        boolean z2 = this.isDisabled;
        StringKey stringKey = this.textId;
        Long l2 = this.placeholderRemainingPointsToNextTier;
        String str = this.placeholderCurrentRewardWindowEndDate;
        String str2 = this.placeholderNextTierDisplayNameId;
        StringBuilder sb = new StringBuilder("RewardsProgressContentText(isDisabled=");
        sb.append(z2);
        sb.append(", textId=");
        sb.append(stringKey);
        sb.append(", placeholderRemainingPointsToNextTier=");
        StringsKt__StringsKt$$ExternalSyntheticOutline1.m(sb, l2, ", placeholderCurrentRewardWindowEndDate=", str, ", placeholderNextTierDisplayNameId=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
