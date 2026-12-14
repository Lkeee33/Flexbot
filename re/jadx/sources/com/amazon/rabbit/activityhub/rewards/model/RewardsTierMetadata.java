package com.amazon.rabbit.activityhub.rewards.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsTierMetadata.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardsTierMetadata;", "", "builder", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsTierMetadata$Builder;", "<init>", "(Lcom/amazon/rabbit/activityhub/rewards/model/RewardsTierMetadata$Builder;)V", "tier", "", "getTier", "()Ljava/lang/String;", "tierValue", "", "getTierValue", "()J", "tierPointThreshold", "getTierPointThreshold", "Builder", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsTierMetadata {
    public static final int $stable = 0;
    private final String tier;
    private final long tierPointThreshold;
    private final long tierValue;

    /* JADX INFO: compiled from: RewardsTierMetadata.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000bJ\u0006\u0010\u0013\u001a\u00020\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardsTierMetadata$Builder;", "", "<init>", "()V", "tier", "", "getTier$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/lang/String;", "setTier$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/lang/String;)V", "tierValue", "", "getTierValue$FlexDriverPerformanceActivityHub_Kotlin_release", "()J", "setTierValue$FlexDriverPerformanceActivityHub_Kotlin_release", "(J)V", "tierPointThreshold", "getTierPointThreshold$FlexDriverPerformanceActivityHub_Kotlin_release", "setTierPointThreshold$FlexDriverPerformanceActivityHub_Kotlin_release", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsTierMetadata;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        public String tier;
        private long tierPointThreshold;
        private long tierValue;

        public final RewardsTierMetadata build() {
            return new RewardsTierMetadata(this, null);
        }

        public final String getTier$FlexDriverPerformanceActivityHub_Kotlin_release() {
            String str = this.tier;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("tier");
            return null;
        }

        /* JADX INFO: renamed from: getTierPointThreshold$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getTierPointThreshold() {
            return this.tierPointThreshold;
        }

        /* JADX INFO: renamed from: getTierValue$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getTierValue() {
            return this.tierValue;
        }

        public final void setTier$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.tier = str;
        }

        public final void setTierPointThreshold$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.tierPointThreshold = j2;
        }

        public final void setTierValue$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.tierValue = j2;
        }

        public final Builder tier(String tier) {
            Intrinsics.checkNotNullParameter(tier, "tier");
            setTier$FlexDriverPerformanceActivityHub_Kotlin_release(tier);
            return this;
        }

        public final Builder tierPointThreshold(long tierPointThreshold) {
            this.tierPointThreshold = tierPointThreshold;
            return this;
        }

        public final Builder tierValue(long tierValue) {
            this.tierValue = tierValue;
            return this;
        }
    }

    private RewardsTierMetadata(Builder builder) {
        this.tier = builder.getTier$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.tierValue = builder.getTierValue();
        this.tierPointThreshold = builder.getTierPointThreshold();
    }

    public /* synthetic */ RewardsTierMetadata(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final String getTier() {
        return this.tier;
    }

    public final long getTierPointThreshold() {
        return this.tierPointThreshold;
    }

    public final long getTierValue() {
        return this.tierValue;
    }
}
