package com.amazon.rabbit.activityhub.rewards.widget.gateway;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDefinitionGateway.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/RewardsBodyString;", "", "bannerTextId", "Lcom/amazon/rabbit/activityhub/resources/StringKey;", "headerTitleId", "bodyContentId", "<init>", "(Lcom/amazon/rabbit/activityhub/resources/StringKey;Lcom/amazon/rabbit/activityhub/resources/StringKey;Lcom/amazon/rabbit/activityhub/resources/StringKey;)V", "getBannerTextId", "()Lcom/amazon/rabbit/activityhub/resources/StringKey;", "getHeaderTitleId", "getBodyContentId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsBodyString {
    public static final int $stable = 0;
    private final StringKey bannerTextId;
    private final StringKey bodyContentId;
    private final StringKey headerTitleId;

    public RewardsBodyString(StringKey stringKey, StringKey stringKey2, StringKey bodyContentId) {
        Intrinsics.checkNotNullParameter(bodyContentId, "bodyContentId");
        this.bannerTextId = stringKey;
        this.headerTitleId = stringKey2;
        this.bodyContentId = bodyContentId;
    }

    public static /* synthetic */ RewardsBodyString copy$default(RewardsBodyString rewardsBodyString, StringKey stringKey, StringKey stringKey2, StringKey stringKey3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stringKey = rewardsBodyString.bannerTextId;
        }
        if ((i2 & 2) != 0) {
            stringKey2 = rewardsBodyString.headerTitleId;
        }
        if ((i2 & 4) != 0) {
            stringKey3 = rewardsBodyString.bodyContentId;
        }
        return rewardsBodyString.copy(stringKey, stringKey2, stringKey3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StringKey getBannerTextId() {
        return this.bannerTextId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StringKey getHeaderTitleId() {
        return this.headerTitleId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StringKey getBodyContentId() {
        return this.bodyContentId;
    }

    public final RewardsBodyString copy(StringKey bannerTextId, StringKey headerTitleId, StringKey bodyContentId) {
        Intrinsics.checkNotNullParameter(bodyContentId, "bodyContentId");
        return new RewardsBodyString(bannerTextId, headerTitleId, bodyContentId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsBodyString)) {
            return false;
        }
        RewardsBodyString rewardsBodyString = (RewardsBodyString) other;
        return this.bannerTextId == rewardsBodyString.bannerTextId && this.headerTitleId == rewardsBodyString.headerTitleId && this.bodyContentId == rewardsBodyString.bodyContentId;
    }

    public final StringKey getBannerTextId() {
        return this.bannerTextId;
    }

    public final StringKey getBodyContentId() {
        return this.bodyContentId;
    }

    public final StringKey getHeaderTitleId() {
        return this.headerTitleId;
    }

    public int hashCode() {
        StringKey stringKey = this.bannerTextId;
        int iHashCode = (stringKey == null ? 0 : stringKey.hashCode()) * 31;
        StringKey stringKey2 = this.headerTitleId;
        return this.bodyContentId.hashCode() + ((iHashCode + (stringKey2 != null ? stringKey2.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "RewardsBodyString(bannerTextId=" + this.bannerTextId + ", headerTitleId=" + this.headerTitleId + ", bodyContentId=" + this.bodyContentId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
