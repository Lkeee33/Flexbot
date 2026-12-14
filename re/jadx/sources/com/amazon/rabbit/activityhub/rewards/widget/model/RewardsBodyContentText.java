package com.amazon.rabbit.activityhub.rewards.widget.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.activityhub.rewards.widget.gateway.TierDefinition;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDefinition.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBodyContentText;", "", "isDisabled", "", "textId", "Lcom/amazon/rabbit/activityhub/resources/StringKey;", "tierDisplayNameId", "", "textRewardExpiryDate", "toastInfoTextId", "hyperlinkTierDefinition", "Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/TierDefinition;", "<init>", "(ZLcom/amazon/rabbit/activityhub/resources/StringKey;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/resources/StringKey;Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/TierDefinition;)V", "()Z", "getTextId", "()Lcom/amazon/rabbit/activityhub/resources/StringKey;", "getTierDisplayNameId", "()Ljava/lang/String;", "getTextRewardExpiryDate", "getToastInfoTextId", "getHyperlinkTierDefinition", "()Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/TierDefinition;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsBodyContentText {
    public static final int $stable = 0;
    private final TierDefinition hyperlinkTierDefinition;
    private final boolean isDisabled;
    private final StringKey textId;
    private final String textRewardExpiryDate;
    private final String tierDisplayNameId;
    private final StringKey toastInfoTextId;

    public RewardsBodyContentText(boolean z2, StringKey stringKey, String str, String str2, StringKey stringKey2, TierDefinition tierDefinition) {
        this.isDisabled = z2;
        this.textId = stringKey;
        this.tierDisplayNameId = str;
        this.textRewardExpiryDate = str2;
        this.toastInfoTextId = stringKey2;
        this.hyperlinkTierDefinition = tierDefinition;
    }

    public static /* synthetic */ RewardsBodyContentText copy$default(RewardsBodyContentText rewardsBodyContentText, boolean z2, StringKey stringKey, String str, String str2, StringKey stringKey2, TierDefinition tierDefinition, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = rewardsBodyContentText.isDisabled;
        }
        if ((i2 & 2) != 0) {
            stringKey = rewardsBodyContentText.textId;
        }
        if ((i2 & 4) != 0) {
            str = rewardsBodyContentText.tierDisplayNameId;
        }
        if ((i2 & 8) != 0) {
            str2 = rewardsBodyContentText.textRewardExpiryDate;
        }
        if ((i2 & 16) != 0) {
            stringKey2 = rewardsBodyContentText.toastInfoTextId;
        }
        if ((i2 & 32) != 0) {
            tierDefinition = rewardsBodyContentText.hyperlinkTierDefinition;
        }
        StringKey stringKey3 = stringKey2;
        TierDefinition tierDefinition2 = tierDefinition;
        return rewardsBodyContentText.copy(z2, stringKey, str, str2, stringKey3, tierDefinition2);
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
    public final String getTierDisplayNameId() {
        return this.tierDisplayNameId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextRewardExpiryDate() {
        return this.textRewardExpiryDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final StringKey getToastInfoTextId() {
        return this.toastInfoTextId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TierDefinition getHyperlinkTierDefinition() {
        return this.hyperlinkTierDefinition;
    }

    public final RewardsBodyContentText copy(boolean isDisabled, StringKey textId, String tierDisplayNameId, String textRewardExpiryDate, StringKey toastInfoTextId, TierDefinition hyperlinkTierDefinition) {
        return new RewardsBodyContentText(isDisabled, textId, tierDisplayNameId, textRewardExpiryDate, toastInfoTextId, hyperlinkTierDefinition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsBodyContentText)) {
            return false;
        }
        RewardsBodyContentText rewardsBodyContentText = (RewardsBodyContentText) other;
        return this.isDisabled == rewardsBodyContentText.isDisabled && this.textId == rewardsBodyContentText.textId && Intrinsics.areEqual(this.tierDisplayNameId, rewardsBodyContentText.tierDisplayNameId) && Intrinsics.areEqual(this.textRewardExpiryDate, rewardsBodyContentText.textRewardExpiryDate) && this.toastInfoTextId == rewardsBodyContentText.toastInfoTextId && Intrinsics.areEqual(this.hyperlinkTierDefinition, rewardsBodyContentText.hyperlinkTierDefinition);
    }

    public final TierDefinition getHyperlinkTierDefinition() {
        return this.hyperlinkTierDefinition;
    }

    public final StringKey getTextId() {
        return this.textId;
    }

    public final String getTextRewardExpiryDate() {
        return this.textRewardExpiryDate;
    }

    public final String getTierDisplayNameId() {
        return this.tierDisplayNameId;
    }

    public final StringKey getToastInfoTextId() {
        return this.toastInfoTextId;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isDisabled) * 31;
        StringKey stringKey = this.textId;
        int iHashCode2 = (iHashCode + (stringKey == null ? 0 : stringKey.hashCode())) * 31;
        String str = this.tierDisplayNameId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textRewardExpiryDate;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        StringKey stringKey2 = this.toastInfoTextId;
        int iHashCode5 = (iHashCode4 + (stringKey2 == null ? 0 : stringKey2.hashCode())) * 31;
        TierDefinition tierDefinition = this.hyperlinkTierDefinition;
        return iHashCode5 + (tierDefinition != null ? tierDefinition.hashCode() : 0);
    }

    public final boolean isDisabled() {
        return this.isDisabled;
    }

    public String toString() {
        boolean z2 = this.isDisabled;
        StringKey stringKey = this.textId;
        String str = this.tierDisplayNameId;
        String str2 = this.textRewardExpiryDate;
        StringKey stringKey2 = this.toastInfoTextId;
        TierDefinition tierDefinition = this.hyperlinkTierDefinition;
        StringBuilder sb = new StringBuilder("RewardsBodyContentText(isDisabled=");
        sb.append(z2);
        sb.append(", textId=");
        sb.append(stringKey);
        sb.append(", tierDisplayNameId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str, ", textRewardExpiryDate=", str2, ", toastInfoTextId=");
        sb.append(stringKey2);
        sb.append(", hyperlinkTierDefinition=");
        sb.append(tierDefinition);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
