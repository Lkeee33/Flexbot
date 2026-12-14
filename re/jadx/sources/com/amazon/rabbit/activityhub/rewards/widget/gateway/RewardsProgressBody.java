package com.amazon.rabbit.activityhub.rewards.widget.gateway;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDefinitionGateway.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/RewardsProgressBody;", "", "bodyTextId", "Lcom/amazon/rabbit/activityhub/resources/StringKey;", "bgColorId", "", "<init>", "(Lcom/amazon/rabbit/activityhub/resources/StringKey;Ljava/lang/Integer;)V", "getBodyTextId", "()Lcom/amazon/rabbit/activityhub/resources/StringKey;", "getBgColorId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/amazon/rabbit/activityhub/resources/StringKey;Ljava/lang/Integer;)Lcom/amazon/rabbit/activityhub/rewards/widget/gateway/RewardsProgressBody;", "equals", "", "other", "hashCode", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsProgressBody {
    public static final int $stable = 0;
    private final Integer bgColorId;
    private final StringKey bodyTextId;

    public RewardsProgressBody(StringKey stringKey, Integer num) {
        this.bodyTextId = stringKey;
        this.bgColorId = num;
    }

    public static /* synthetic */ RewardsProgressBody copy$default(RewardsProgressBody rewardsProgressBody, StringKey stringKey, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stringKey = rewardsProgressBody.bodyTextId;
        }
        if ((i2 & 2) != 0) {
            num = rewardsProgressBody.bgColorId;
        }
        return rewardsProgressBody.copy(stringKey, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StringKey getBodyTextId() {
        return this.bodyTextId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getBgColorId() {
        return this.bgColorId;
    }

    public final RewardsProgressBody copy(StringKey bodyTextId, Integer bgColorId) {
        return new RewardsProgressBody(bodyTextId, bgColorId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsProgressBody)) {
            return false;
        }
        RewardsProgressBody rewardsProgressBody = (RewardsProgressBody) other;
        return this.bodyTextId == rewardsProgressBody.bodyTextId && Intrinsics.areEqual(this.bgColorId, rewardsProgressBody.bgColorId);
    }

    public final Integer getBgColorId() {
        return this.bgColorId;
    }

    public final StringKey getBodyTextId() {
        return this.bodyTextId;
    }

    public int hashCode() {
        StringKey stringKey = this.bodyTextId;
        int iHashCode = (stringKey == null ? 0 : stringKey.hashCode()) * 31;
        Integer num = this.bgColorId;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "RewardsProgressBody(bodyTextId=" + this.bodyTextId + ", bgColorId=" + this.bgColorId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
