package com.amazon.rabbit.activityhub.rewards.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsMetadata.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardsMetadata;", "", "builder", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsMetadata$Builder;", "<init>", "(Lcom/amazon/rabbit/activityhub/rewards/model/RewardsMetadata$Builder;)V", "rewardsTierMetadata", "", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsTierMetadata;", "getRewardsTierMetadata", "()Ljava/util/List;", "rewardsPointMetadata", "", "", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsPointMetadata;", "getRewardsPointMetadata", "()Ljava/util/Map;", "Builder", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsMetadata {
    public static final int $stable = 8;
    private final Map<String, RewardsPointMetadata> rewardsPointMetadata;
    private final List<RewardsTierMetadata> rewardsTierMetadata;

    /* JADX INFO: compiled from: RewardsMetadata.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u001a\u0010\u000b\u001a\u00020\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fJ\u0006\u0010\u0013\u001a\u00020\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardsMetadata$Builder;", "", "<init>", "()V", "rewardsTierMetadata", "", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsTierMetadata;", "getRewardsTierMetadata$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/util/List;", "setRewardsTierMetadata$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/util/List;)V", "rewardsPointMetadata", "", "", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsPointMetadata;", "getRewardsPointMetadata$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/util/Map;", "setRewardsPointMetadata$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/util/Map;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsMetadata;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        public Map<String, RewardsPointMetadata> rewardsPointMetadata;
        public List<RewardsTierMetadata> rewardsTierMetadata;

        public final RewardsMetadata build() {
            return new RewardsMetadata(this, null);
        }

        public final Map<String, RewardsPointMetadata> getRewardsPointMetadata$FlexDriverPerformanceActivityHub_Kotlin_release() {
            Map<String, RewardsPointMetadata> map = this.rewardsPointMetadata;
            if (map != null) {
                return map;
            }
            Intrinsics.throwUninitializedPropertyAccessException("rewardsPointMetadata");
            return null;
        }

        public final List<RewardsTierMetadata> getRewardsTierMetadata$FlexDriverPerformanceActivityHub_Kotlin_release() {
            List<RewardsTierMetadata> list = this.rewardsTierMetadata;
            if (list != null) {
                return list;
            }
            Intrinsics.throwUninitializedPropertyAccessException("rewardsTierMetadata");
            return null;
        }

        public final Builder rewardsPointMetadata(Map<String, RewardsPointMetadata> rewardsPointMetadata) {
            Intrinsics.checkNotNullParameter(rewardsPointMetadata, "rewardsPointMetadata");
            setRewardsPointMetadata$FlexDriverPerformanceActivityHub_Kotlin_release(rewardsPointMetadata);
            return this;
        }

        public final Builder rewardsTierMetadata(List<RewardsTierMetadata> rewardsTierMetadata) {
            Intrinsics.checkNotNullParameter(rewardsTierMetadata, "rewardsTierMetadata");
            setRewardsTierMetadata$FlexDriverPerformanceActivityHub_Kotlin_release(rewardsTierMetadata);
            return this;
        }

        public final void setRewardsPointMetadata$FlexDriverPerformanceActivityHub_Kotlin_release(Map<String, RewardsPointMetadata> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.rewardsPointMetadata = map;
        }

        public final void setRewardsTierMetadata$FlexDriverPerformanceActivityHub_Kotlin_release(List<RewardsTierMetadata> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.rewardsTierMetadata = list;
        }
    }

    private RewardsMetadata(Builder builder) {
        this.rewardsTierMetadata = builder.getRewardsTierMetadata$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.rewardsPointMetadata = builder.getRewardsPointMetadata$FlexDriverPerformanceActivityHub_Kotlin_release();
    }

    public /* synthetic */ RewardsMetadata(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final Map<String, RewardsPointMetadata> getRewardsPointMetadata() {
        return this.rewardsPointMetadata;
    }

    public final List<RewardsTierMetadata> getRewardsTierMetadata() {
        return this.rewardsTierMetadata;
    }
}
