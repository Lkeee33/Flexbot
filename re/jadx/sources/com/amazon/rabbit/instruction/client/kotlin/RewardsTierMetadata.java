package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline1;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsTierMetadata.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RewardsTierMetadata;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsTierMetadata$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/RewardsTierMetadata$Builder;)V", "tier", "", "getTier", "()Ljava/lang/String;", "tierValue", "", "getTierValue", "()J", "tierPointThreshold", "getTierPointThreshold", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsTierMetadata {
    private final String tier;
    private final long tierPointThreshold;
    private final long tierValue;

    /* JADX INFO: compiled from: RewardsTierMetadata.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0015\u0010\u0015\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0016J\u0006\u0010\u0018\u001a\u00020\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RewardsTierMetadata$Builder;", "", "<init>", "()V", "internaltier", "", "getInternaltier$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltier$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaltierValue", "", "getInternaltierValue$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternaltierValue$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "internaltierPointThreshold", "getInternaltierPointThreshold$RabbitInstructionServiceClient_Kotlin_release", "setInternaltierPointThreshold$RabbitInstructionServiceClient_Kotlin_release", "tier", "tierValue", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/RewardsTierMetadata$Builder;", "tierPointThreshold", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsTierMetadata;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internaltier;
        private Long internaltierPointThreshold;
        private Long internaltierValue;

        public final RewardsTierMetadata build() {
            return new RewardsTierMetadata(this, null);
        }

        /* JADX INFO: renamed from: getInternaltier$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltier() {
            return this.internaltier;
        }

        /* JADX INFO: renamed from: getInternaltierPointThreshold$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternaltierPointThreshold() {
            return this.internaltierPointThreshold;
        }

        /* JADX INFO: renamed from: getInternaltierValue$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternaltierValue() {
            return this.internaltierValue;
        }

        public final void setInternaltier$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltier = str;
        }

        public final void setInternaltierPointThreshold$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internaltierPointThreshold = l2;
        }

        public final void setInternaltierValue$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internaltierValue = l2;
        }

        public final Builder tier(String tier) {
            this.internaltier = tier;
            return this;
        }

        public final Builder tierPointThreshold(Long tierPointThreshold) {
            this.internaltierPointThreshold = tierPointThreshold;
            return this;
        }

        public final Builder tierValue(Long tierValue) {
            this.internaltierValue = tierValue;
            return this;
        }
    }

    private RewardsTierMetadata(Builder builder) {
        String internaltier = builder.getInternaltier();
        Intrinsics.checkNotNull(internaltier);
        this.tier = internaltier;
        Long internaltierValue = builder.getInternaltierValue();
        Intrinsics.checkNotNull(internaltierValue);
        this.tierValue = internaltierValue.longValue();
        Long internaltierPointThreshold = builder.getInternaltierPointThreshold();
        Intrinsics.checkNotNull(internaltierPointThreshold);
        this.tierPointThreshold = internaltierPointThreshold.longValue();
    }

    public /* synthetic */ RewardsTierMetadata(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, RewardsTierMetadata.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.RewardsTierMetadata");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((RewardsTierMetadata) other).hashCode()));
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

    public int hashCode() {
        return Long.hashCode(this.tierPointThreshold) + F$$ExternalSyntheticOutline1.m(this.tier.hashCode() * 31, 31, this.tierValue);
    }
}
