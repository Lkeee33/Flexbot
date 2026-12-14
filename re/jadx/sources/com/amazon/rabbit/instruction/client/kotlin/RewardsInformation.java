package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsInformation.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001#B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010!\u001a\u00020\"H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0011\u0010\u001a\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0011\u0010\u001c\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\r¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RewardsInformation;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsInformation$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/RewardsInformation$Builder;)V", "currentWindowRewardTier", "", "getCurrentWindowRewardTier", "()Ljava/lang/String;", "currentWindowRewardTierValue", "", "getCurrentWindowRewardTierValue", "()J", "previousWindowRewardTier", "getPreviousWindowRewardTier", "previousWindowRewardTierValue", "getPreviousWindowRewardTierValue", "actualRewardTier", "getActualRewardTier", "actualRewardTierValue", "getActualRewardTierValue", "currentEarningWindowStartTime", "getCurrentEarningWindowStartTime", "currentEarningWindowEndTime", "getCurrentEarningWindowEndTime", "rewardTierExpiryTime", "getRewardTierExpiryTime", "totalPointsEarnedInWindow", "getTotalPointsEarnedInWindow", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsInformation {
    private final String actualRewardTier;
    private final long actualRewardTierValue;
    private final String currentEarningWindowEndTime;
    private final String currentEarningWindowStartTime;
    private final String currentWindowRewardTier;
    private final long currentWindowRewardTierValue;
    private final String previousWindowRewardTier;
    private final long previousWindowRewardTierValue;
    private final String rewardTierExpiryTime;
    private final long totalPointsEarnedInWindow;

    /* JADX INFO: compiled from: RewardsInformation.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b)\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010)\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0005J\u0015\u0010*\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010+J\u0010\u0010,\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0005J\u0015\u0010-\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010+J\u0010\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u0005J\u0015\u0010/\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010+J\u0010\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0010\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0005J\u0010\u00102\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u00010\u0005J\u0015\u00103\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010+J\u0006\u00104\u001a\u000205R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u000fR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\tR\u001c\u0010 \u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR\u001c\u0010#\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR\u001e\u0010&\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010\u000f¨\u00066"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RewardsInformation$Builder;", "", "<init>", "()V", "internalcurrentWindowRewardTier", "", "getInternalcurrentWindowRewardTier$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalcurrentWindowRewardTier$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalcurrentWindowRewardTierValue", "", "getInternalcurrentWindowRewardTierValue$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternalcurrentWindowRewardTierValue$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "internalpreviousWindowRewardTier", "getInternalpreviousWindowRewardTier$RabbitInstructionServiceClient_Kotlin_release", "setInternalpreviousWindowRewardTier$RabbitInstructionServiceClient_Kotlin_release", "internalpreviousWindowRewardTierValue", "getInternalpreviousWindowRewardTierValue$RabbitInstructionServiceClient_Kotlin_release", "setInternalpreviousWindowRewardTierValue$RabbitInstructionServiceClient_Kotlin_release", "internalactualRewardTier", "getInternalactualRewardTier$RabbitInstructionServiceClient_Kotlin_release", "setInternalactualRewardTier$RabbitInstructionServiceClient_Kotlin_release", "internalactualRewardTierValue", "getInternalactualRewardTierValue$RabbitInstructionServiceClient_Kotlin_release", "setInternalactualRewardTierValue$RabbitInstructionServiceClient_Kotlin_release", "internalcurrentEarningWindowStartTime", "getInternalcurrentEarningWindowStartTime$RabbitInstructionServiceClient_Kotlin_release", "setInternalcurrentEarningWindowStartTime$RabbitInstructionServiceClient_Kotlin_release", "internalcurrentEarningWindowEndTime", "getInternalcurrentEarningWindowEndTime$RabbitInstructionServiceClient_Kotlin_release", "setInternalcurrentEarningWindowEndTime$RabbitInstructionServiceClient_Kotlin_release", "internalrewardTierExpiryTime", "getInternalrewardTierExpiryTime$RabbitInstructionServiceClient_Kotlin_release", "setInternalrewardTierExpiryTime$RabbitInstructionServiceClient_Kotlin_release", "internaltotalPointsEarnedInWindow", "getInternaltotalPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release", "setInternaltotalPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release", "currentWindowRewardTier", "currentWindowRewardTierValue", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/RewardsInformation$Builder;", "previousWindowRewardTier", "previousWindowRewardTierValue", "actualRewardTier", "actualRewardTierValue", "currentEarningWindowStartTime", "currentEarningWindowEndTime", "rewardTierExpiryTime", "totalPointsEarnedInWindow", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsInformation;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalactualRewardTier;
        private Long internalactualRewardTierValue;
        private String internalcurrentEarningWindowEndTime;
        private String internalcurrentEarningWindowStartTime;
        private String internalcurrentWindowRewardTier;
        private Long internalcurrentWindowRewardTierValue;
        private String internalpreviousWindowRewardTier;
        private Long internalpreviousWindowRewardTierValue;
        private String internalrewardTierExpiryTime;
        private Long internaltotalPointsEarnedInWindow;

        public final Builder actualRewardTier(String actualRewardTier) {
            this.internalactualRewardTier = actualRewardTier;
            return this;
        }

        public final Builder actualRewardTierValue(Long actualRewardTierValue) {
            this.internalactualRewardTierValue = actualRewardTierValue;
            return this;
        }

        public final RewardsInformation build() {
            return new RewardsInformation(this, null);
        }

        public final Builder currentEarningWindowEndTime(String currentEarningWindowEndTime) {
            this.internalcurrentEarningWindowEndTime = currentEarningWindowEndTime;
            return this;
        }

        public final Builder currentEarningWindowStartTime(String currentEarningWindowStartTime) {
            this.internalcurrentEarningWindowStartTime = currentEarningWindowStartTime;
            return this;
        }

        public final Builder currentWindowRewardTier(String currentWindowRewardTier) {
            this.internalcurrentWindowRewardTier = currentWindowRewardTier;
            return this;
        }

        public final Builder currentWindowRewardTierValue(Long currentWindowRewardTierValue) {
            this.internalcurrentWindowRewardTierValue = currentWindowRewardTierValue;
            return this;
        }

        /* JADX INFO: renamed from: getInternalactualRewardTier$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalactualRewardTier() {
            return this.internalactualRewardTier;
        }

        /* JADX INFO: renamed from: getInternalactualRewardTierValue$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalactualRewardTierValue() {
            return this.internalactualRewardTierValue;
        }

        /* JADX INFO: renamed from: getInternalcurrentEarningWindowEndTime$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcurrentEarningWindowEndTime() {
            return this.internalcurrentEarningWindowEndTime;
        }

        /* JADX INFO: renamed from: getInternalcurrentEarningWindowStartTime$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcurrentEarningWindowStartTime() {
            return this.internalcurrentEarningWindowStartTime;
        }

        /* JADX INFO: renamed from: getInternalcurrentWindowRewardTier$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcurrentWindowRewardTier() {
            return this.internalcurrentWindowRewardTier;
        }

        /* JADX INFO: renamed from: getInternalcurrentWindowRewardTierValue$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalcurrentWindowRewardTierValue() {
            return this.internalcurrentWindowRewardTierValue;
        }

        /* JADX INFO: renamed from: getInternalpreviousWindowRewardTier$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalpreviousWindowRewardTier() {
            return this.internalpreviousWindowRewardTier;
        }

        /* JADX INFO: renamed from: getInternalpreviousWindowRewardTierValue$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalpreviousWindowRewardTierValue() {
            return this.internalpreviousWindowRewardTierValue;
        }

        /* JADX INFO: renamed from: getInternalrewardTierExpiryTime$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalrewardTierExpiryTime() {
            return this.internalrewardTierExpiryTime;
        }

        /* JADX INFO: renamed from: getInternaltotalPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternaltotalPointsEarnedInWindow() {
            return this.internaltotalPointsEarnedInWindow;
        }

        public final Builder previousWindowRewardTier(String previousWindowRewardTier) {
            this.internalpreviousWindowRewardTier = previousWindowRewardTier;
            return this;
        }

        public final Builder previousWindowRewardTierValue(Long previousWindowRewardTierValue) {
            this.internalpreviousWindowRewardTierValue = previousWindowRewardTierValue;
            return this;
        }

        public final Builder rewardTierExpiryTime(String rewardTierExpiryTime) {
            this.internalrewardTierExpiryTime = rewardTierExpiryTime;
            return this;
        }

        public final void setInternalactualRewardTier$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalactualRewardTier = str;
        }

        public final void setInternalactualRewardTierValue$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalactualRewardTierValue = l2;
        }

        public final void setInternalcurrentEarningWindowEndTime$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcurrentEarningWindowEndTime = str;
        }

        public final void setInternalcurrentEarningWindowStartTime$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcurrentEarningWindowStartTime = str;
        }

        public final void setInternalcurrentWindowRewardTier$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcurrentWindowRewardTier = str;
        }

        public final void setInternalcurrentWindowRewardTierValue$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalcurrentWindowRewardTierValue = l2;
        }

        public final void setInternalpreviousWindowRewardTier$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalpreviousWindowRewardTier = str;
        }

        public final void setInternalpreviousWindowRewardTierValue$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalpreviousWindowRewardTierValue = l2;
        }

        public final void setInternalrewardTierExpiryTime$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalrewardTierExpiryTime = str;
        }

        public final void setInternaltotalPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internaltotalPointsEarnedInWindow = l2;
        }

        public final Builder totalPointsEarnedInWindow(Long totalPointsEarnedInWindow) {
            this.internaltotalPointsEarnedInWindow = totalPointsEarnedInWindow;
            return this;
        }
    }

    private RewardsInformation(Builder builder) {
        String internalcurrentWindowRewardTier = builder.getInternalcurrentWindowRewardTier();
        Intrinsics.checkNotNull(internalcurrentWindowRewardTier);
        this.currentWindowRewardTier = internalcurrentWindowRewardTier;
        Long internalcurrentWindowRewardTierValue = builder.getInternalcurrentWindowRewardTierValue();
        Intrinsics.checkNotNull(internalcurrentWindowRewardTierValue);
        this.currentWindowRewardTierValue = internalcurrentWindowRewardTierValue.longValue();
        String internalpreviousWindowRewardTier = builder.getInternalpreviousWindowRewardTier();
        Intrinsics.checkNotNull(internalpreviousWindowRewardTier);
        this.previousWindowRewardTier = internalpreviousWindowRewardTier;
        Long internalpreviousWindowRewardTierValue = builder.getInternalpreviousWindowRewardTierValue();
        Intrinsics.checkNotNull(internalpreviousWindowRewardTierValue);
        this.previousWindowRewardTierValue = internalpreviousWindowRewardTierValue.longValue();
        String internalactualRewardTier = builder.getInternalactualRewardTier();
        Intrinsics.checkNotNull(internalactualRewardTier);
        this.actualRewardTier = internalactualRewardTier;
        Long internalactualRewardTierValue = builder.getInternalactualRewardTierValue();
        Intrinsics.checkNotNull(internalactualRewardTierValue);
        this.actualRewardTierValue = internalactualRewardTierValue.longValue();
        String internalcurrentEarningWindowStartTime = builder.getInternalcurrentEarningWindowStartTime();
        Intrinsics.checkNotNull(internalcurrentEarningWindowStartTime);
        this.currentEarningWindowStartTime = internalcurrentEarningWindowStartTime;
        String internalcurrentEarningWindowEndTime = builder.getInternalcurrentEarningWindowEndTime();
        Intrinsics.checkNotNull(internalcurrentEarningWindowEndTime);
        this.currentEarningWindowEndTime = internalcurrentEarningWindowEndTime;
        String internalrewardTierExpiryTime = builder.getInternalrewardTierExpiryTime();
        Intrinsics.checkNotNull(internalrewardTierExpiryTime);
        this.rewardTierExpiryTime = internalrewardTierExpiryTime;
        Long internaltotalPointsEarnedInWindow = builder.getInternaltotalPointsEarnedInWindow();
        Intrinsics.checkNotNull(internaltotalPointsEarnedInWindow);
        this.totalPointsEarnedInWindow = internaltotalPointsEarnedInWindow.longValue();
    }

    public /* synthetic */ RewardsInformation(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, RewardsInformation.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.RewardsInformation");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((RewardsInformation) other).hashCode()));
    }

    public final String getActualRewardTier() {
        return this.actualRewardTier;
    }

    public final long getActualRewardTierValue() {
        return this.actualRewardTierValue;
    }

    public final String getCurrentEarningWindowEndTime() {
        return this.currentEarningWindowEndTime;
    }

    public final String getCurrentEarningWindowStartTime() {
        return this.currentEarningWindowStartTime;
    }

    public final String getCurrentWindowRewardTier() {
        return this.currentWindowRewardTier;
    }

    public final long getCurrentWindowRewardTierValue() {
        return this.currentWindowRewardTierValue;
    }

    public final String getPreviousWindowRewardTier() {
        return this.previousWindowRewardTier;
    }

    public final long getPreviousWindowRewardTierValue() {
        return this.previousWindowRewardTierValue;
    }

    public final String getRewardTierExpiryTime() {
        return this.rewardTierExpiryTime;
    }

    public final long getTotalPointsEarnedInWindow() {
        return this.totalPointsEarnedInWindow;
    }

    public int hashCode() {
        return Long.hashCode(this.totalPointsEarnedInWindow) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(this.currentWindowRewardTier.hashCode() * 31, 31, this.currentWindowRewardTierValue), 31, this.previousWindowRewardTier), 31, this.previousWindowRewardTierValue), 31, this.actualRewardTier), 31, this.actualRewardTierValue), 31, this.currentEarningWindowStartTime), 31, this.currentEarningWindowEndTime), 31, this.rewardTierExpiryTime);
    }
}
