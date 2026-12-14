package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveredNotReceivedStrings.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/DeliveredNotReceivedStrings;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/DeliveredNotReceivedStrings$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/DeliveredNotReceivedStrings$Builder;)V", "deliveredNotReceivedCategoryTitle", "", "getDeliveredNotReceivedCategoryTitle", "()Ljava/lang/String;", "deliveredNotReceived", "getDeliveredNotReceived", "deliveredNotReceivedPlural", "getDeliveredNotReceivedPlural", "atRiskBlurb", "getAtRiskBlurb", "goodBlurb", "getGoodBlurb", "greatBlurb", "getGreatBlurb", "improvementTips", "getImprovementTips", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliveredNotReceivedStrings {
    private final String atRiskBlurb;
    private final String deliveredNotReceived;
    private final String deliveredNotReceivedCategoryTitle;
    private final String deliveredNotReceivedPlural;
    private final String goodBlurb;
    private final String greatBlurb;
    private final String improvementTips;

    /* JADX INFO: compiled from: DeliveredNotReceivedStrings.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0005J\u0010\u0010!\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\"\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0005J\u0006\u0010#\u001a\u00020$R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\t¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/DeliveredNotReceivedStrings$Builder;", "", "<init>", "()V", "internaldeliveredNotReceivedCategoryTitle", "", "getInternaldeliveredNotReceivedCategoryTitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaldeliveredNotReceivedCategoryTitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaldeliveredNotReceived", "getInternaldeliveredNotReceived$RabbitInstructionServiceClient_Kotlin_release", "setInternaldeliveredNotReceived$RabbitInstructionServiceClient_Kotlin_release", "internaldeliveredNotReceivedPlural", "getInternaldeliveredNotReceivedPlural$RabbitInstructionServiceClient_Kotlin_release", "setInternaldeliveredNotReceivedPlural$RabbitInstructionServiceClient_Kotlin_release", "internalatRiskBlurb", "getInternalatRiskBlurb$RabbitInstructionServiceClient_Kotlin_release", "setInternalatRiskBlurb$RabbitInstructionServiceClient_Kotlin_release", "internalgoodBlurb", "getInternalgoodBlurb$RabbitInstructionServiceClient_Kotlin_release", "setInternalgoodBlurb$RabbitInstructionServiceClient_Kotlin_release", "internalgreatBlurb", "getInternalgreatBlurb$RabbitInstructionServiceClient_Kotlin_release", "setInternalgreatBlurb$RabbitInstructionServiceClient_Kotlin_release", "internalimprovementTips", "getInternalimprovementTips$RabbitInstructionServiceClient_Kotlin_release", "setInternalimprovementTips$RabbitInstructionServiceClient_Kotlin_release", "deliveredNotReceivedCategoryTitle", "deliveredNotReceived", "deliveredNotReceivedPlural", "atRiskBlurb", "goodBlurb", "greatBlurb", "improvementTips", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/DeliveredNotReceivedStrings;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalatRiskBlurb;
        private String internaldeliveredNotReceived;
        private String internaldeliveredNotReceivedCategoryTitle;
        private String internaldeliveredNotReceivedPlural;
        private String internalgoodBlurb;
        private String internalgreatBlurb;
        private String internalimprovementTips;

        public final Builder atRiskBlurb(String atRiskBlurb) {
            this.internalatRiskBlurb = atRiskBlurb;
            return this;
        }

        public final DeliveredNotReceivedStrings build() {
            return new DeliveredNotReceivedStrings(this, null);
        }

        public final Builder deliveredNotReceived(String deliveredNotReceived) {
            this.internaldeliveredNotReceived = deliveredNotReceived;
            return this;
        }

        public final Builder deliveredNotReceivedCategoryTitle(String deliveredNotReceivedCategoryTitle) {
            this.internaldeliveredNotReceivedCategoryTitle = deliveredNotReceivedCategoryTitle;
            return this;
        }

        public final Builder deliveredNotReceivedPlural(String deliveredNotReceivedPlural) {
            this.internaldeliveredNotReceivedPlural = deliveredNotReceivedPlural;
            return this;
        }

        /* JADX INFO: renamed from: getInternalatRiskBlurb$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalatRiskBlurb() {
            return this.internalatRiskBlurb;
        }

        /* JADX INFO: renamed from: getInternaldeliveredNotReceived$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldeliveredNotReceived() {
            return this.internaldeliveredNotReceived;
        }

        /* JADX INFO: renamed from: getInternaldeliveredNotReceivedCategoryTitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldeliveredNotReceivedCategoryTitle() {
            return this.internaldeliveredNotReceivedCategoryTitle;
        }

        /* JADX INFO: renamed from: getInternaldeliveredNotReceivedPlural$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldeliveredNotReceivedPlural() {
            return this.internaldeliveredNotReceivedPlural;
        }

        /* JADX INFO: renamed from: getInternalgoodBlurb$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalgoodBlurb() {
            return this.internalgoodBlurb;
        }

        /* JADX INFO: renamed from: getInternalgreatBlurb$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalgreatBlurb() {
            return this.internalgreatBlurb;
        }

        /* JADX INFO: renamed from: getInternalimprovementTips$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalimprovementTips() {
            return this.internalimprovementTips;
        }

        public final Builder goodBlurb(String goodBlurb) {
            this.internalgoodBlurb = goodBlurb;
            return this;
        }

        public final Builder greatBlurb(String greatBlurb) {
            this.internalgreatBlurb = greatBlurb;
            return this;
        }

        public final Builder improvementTips(String improvementTips) {
            this.internalimprovementTips = improvementTips;
            return this;
        }

        public final void setInternalatRiskBlurb$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalatRiskBlurb = str;
        }

        public final void setInternaldeliveredNotReceived$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldeliveredNotReceived = str;
        }

        public final void setInternaldeliveredNotReceivedCategoryTitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldeliveredNotReceivedCategoryTitle = str;
        }

        public final void setInternaldeliveredNotReceivedPlural$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldeliveredNotReceivedPlural = str;
        }

        public final void setInternalgoodBlurb$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalgoodBlurb = str;
        }

        public final void setInternalgreatBlurb$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalgreatBlurb = str;
        }

        public final void setInternalimprovementTips$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalimprovementTips = str;
        }
    }

    private DeliveredNotReceivedStrings(Builder builder) {
        this.deliveredNotReceivedCategoryTitle = builder.getInternaldeliveredNotReceivedCategoryTitle();
        this.deliveredNotReceived = builder.getInternaldeliveredNotReceived();
        this.deliveredNotReceivedPlural = builder.getInternaldeliveredNotReceivedPlural();
        this.atRiskBlurb = builder.getInternalatRiskBlurb();
        this.goodBlurb = builder.getInternalgoodBlurb();
        this.greatBlurb = builder.getInternalgreatBlurb();
        this.improvementTips = builder.getInternalimprovementTips();
    }

    public /* synthetic */ DeliveredNotReceivedStrings(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, DeliveredNotReceivedStrings.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.DeliveredNotReceivedStrings");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((DeliveredNotReceivedStrings) other).hashCode()));
    }

    public final String getAtRiskBlurb() {
        return this.atRiskBlurb;
    }

    public final String getDeliveredNotReceived() {
        return this.deliveredNotReceived;
    }

    public final String getDeliveredNotReceivedCategoryTitle() {
        return this.deliveredNotReceivedCategoryTitle;
    }

    public final String getDeliveredNotReceivedPlural() {
        return this.deliveredNotReceivedPlural;
    }

    public final String getGoodBlurb() {
        return this.goodBlurb;
    }

    public final String getGreatBlurb() {
        return this.greatBlurb;
    }

    public final String getImprovementTips() {
        return this.improvementTips;
    }

    public int hashCode() {
        String str = this.deliveredNotReceivedCategoryTitle;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.deliveredNotReceived;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.deliveredNotReceivedPlural;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.atRiskBlurb;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.goodBlurb;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.greatBlurb;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.improvementTips;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }
}
