package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsMetadata.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u0096\u0080\u0004R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RewardsMetadata;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsMetadata$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/RewardsMetadata$Builder;)V", "rewardsTierMetadata", "", "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsTierMetadata;", "getRewardsTierMetadata", "()Ljava/util/List;", "rewardsPointMetadata", "", "", "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsPointMetadata;", "getRewardsPointMetadata", "()Ljava/util/Map;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsMetadata {
    private final Map<String, RewardsPointMetadata> rewardsPointMetadata;
    private final List<RewardsTierMetadata> rewardsTierMetadata;

    /* JADX INFO: compiled from: RewardsMetadata.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0013\u001a\u00020\u00002\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u001c\u0010\u0014\u001a\u00020\u00002\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fJ\u0006\u0010\u0015\u001a\u00020\u0016R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RewardsMetadata$Builder;", "", "<init>", "()V", "internalrewardsTierMetadata", "", "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsTierMetadata;", "getInternalrewardsTierMetadata$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalrewardsTierMetadata$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalrewardsPointMetadata", "", "", "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsPointMetadata;", "getInternalrewardsPointMetadata$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Map;", "setInternalrewardsPointMetadata$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Map;)V", "rewardsTierMetadata", "rewardsPointMetadata", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsMetadata;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Map<String, RewardsPointMetadata> internalrewardsPointMetadata;
        private List<RewardsTierMetadata> internalrewardsTierMetadata;

        public final RewardsMetadata build() {
            return new RewardsMetadata(this, null);
        }

        public final Map<String, RewardsPointMetadata> getInternalrewardsPointMetadata$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalrewardsPointMetadata;
        }

        public final List<RewardsTierMetadata> getInternalrewardsTierMetadata$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalrewardsTierMetadata;
        }

        public final Builder rewardsPointMetadata(Map<String, RewardsPointMetadata> rewardsPointMetadata) {
            this.internalrewardsPointMetadata = rewardsPointMetadata;
            return this;
        }

        public final Builder rewardsTierMetadata(List<RewardsTierMetadata> rewardsTierMetadata) {
            this.internalrewardsTierMetadata = rewardsTierMetadata;
            return this;
        }

        public final void setInternalrewardsPointMetadata$RabbitInstructionServiceClient_Kotlin_release(Map<String, RewardsPointMetadata> map) {
            this.internalrewardsPointMetadata = map;
        }

        public final void setInternalrewardsTierMetadata$RabbitInstructionServiceClient_Kotlin_release(List<RewardsTierMetadata> list) {
            this.internalrewardsTierMetadata = list;
        }
    }

    private RewardsMetadata(Builder builder) {
        List<RewardsTierMetadata> internalrewardsTierMetadata$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalrewardsTierMetadata$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalrewardsTierMetadata$RabbitInstructionServiceClient_Kotlin_release);
        this.rewardsTierMetadata = internalrewardsTierMetadata$RabbitInstructionServiceClient_Kotlin_release;
        Map<String, RewardsPointMetadata> internalrewardsPointMetadata$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalrewardsPointMetadata$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalrewardsPointMetadata$RabbitInstructionServiceClient_Kotlin_release);
        this.rewardsPointMetadata = internalrewardsPointMetadata$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ RewardsMetadata(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, RewardsMetadata.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.RewardsMetadata");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((RewardsMetadata) other).hashCode()));
    }

    public final Map<String, RewardsPointMetadata> getRewardsPointMetadata() {
        return this.rewardsPointMetadata;
    }

    public final List<RewardsTierMetadata> getRewardsTierMetadata() {
        return this.rewardsTierMetadata;
    }

    public int hashCode() {
        return this.rewardsPointMetadata.toString().hashCode() + (this.rewardsTierMetadata.toString().hashCode() * 31);
    }
}
