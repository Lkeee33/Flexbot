package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReliabilityStrings.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001d\u001a\u00020\u001eH\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\t¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ReliabilityStrings;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/ReliabilityStrings$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ReliabilityStrings$Builder;)V", "reliabilityCategoryTitle", "", "getReliabilityCategoryTitle", "()Ljava/lang/String;", "lateForfeit", "getLateForfeit", "lateForfeitPlural", "getLateForfeitPlural", "missedBlock", "getMissedBlock", "missedBlockPlural", "getMissedBlockPlural", "atRiskBlurb", "getAtRiskBlurb", "goodBlurb", "getGoodBlurb", "greatBlurb", "getGreatBlurb", "improvementTips", "getImprovementTips", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReliabilityStrings {
    private final String atRiskBlurb;
    private final String goodBlurb;
    private final String greatBlurb;
    private final String improvementTips;
    private final String lateForfeit;
    private final String lateForfeitPlural;
    private final String missedBlock;
    private final String missedBlockPlural;
    private final String reliabilityCategoryTitle;

    /* JADX INFO: compiled from: ReliabilityStrings.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b&\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\"\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0005J\u0010\u0010#\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0005J\u0010\u0010$\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u0005J\u0010\u0010%\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0005J\u0010\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0005J\u0010\u0010'\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0005J\u0010\u0010(\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u0005J\u0010\u0010)\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0005J\u0010\u0010*\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\u0005J\u0006\u0010+\u001a\u00020,R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\t¨\u0006-"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ReliabilityStrings$Builder;", "", "<init>", "()V", "internalreliabilityCategoryTitle", "", "getInternalreliabilityCategoryTitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalreliabilityCategoryTitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internallateForfeit", "getInternallateForfeit$RabbitInstructionServiceClient_Kotlin_release", "setInternallateForfeit$RabbitInstructionServiceClient_Kotlin_release", "internallateForfeitPlural", "getInternallateForfeitPlural$RabbitInstructionServiceClient_Kotlin_release", "setInternallateForfeitPlural$RabbitInstructionServiceClient_Kotlin_release", "internalmissedBlock", "getInternalmissedBlock$RabbitInstructionServiceClient_Kotlin_release", "setInternalmissedBlock$RabbitInstructionServiceClient_Kotlin_release", "internalmissedBlockPlural", "getInternalmissedBlockPlural$RabbitInstructionServiceClient_Kotlin_release", "setInternalmissedBlockPlural$RabbitInstructionServiceClient_Kotlin_release", "internalatRiskBlurb", "getInternalatRiskBlurb$RabbitInstructionServiceClient_Kotlin_release", "setInternalatRiskBlurb$RabbitInstructionServiceClient_Kotlin_release", "internalgoodBlurb", "getInternalgoodBlurb$RabbitInstructionServiceClient_Kotlin_release", "setInternalgoodBlurb$RabbitInstructionServiceClient_Kotlin_release", "internalgreatBlurb", "getInternalgreatBlurb$RabbitInstructionServiceClient_Kotlin_release", "setInternalgreatBlurb$RabbitInstructionServiceClient_Kotlin_release", "internalimprovementTips", "getInternalimprovementTips$RabbitInstructionServiceClient_Kotlin_release", "setInternalimprovementTips$RabbitInstructionServiceClient_Kotlin_release", "reliabilityCategoryTitle", "lateForfeit", "lateForfeitPlural", "missedBlock", "missedBlockPlural", "atRiskBlurb", "goodBlurb", "greatBlurb", "improvementTips", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/ReliabilityStrings;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalatRiskBlurb;
        private String internalgoodBlurb;
        private String internalgreatBlurb;
        private String internalimprovementTips;
        private String internallateForfeit;
        private String internallateForfeitPlural;
        private String internalmissedBlock;
        private String internalmissedBlockPlural;
        private String internalreliabilityCategoryTitle;

        public final Builder atRiskBlurb(String atRiskBlurb) {
            this.internalatRiskBlurb = atRiskBlurb;
            return this;
        }

        public final ReliabilityStrings build() {
            return new ReliabilityStrings(this, null);
        }

        /* JADX INFO: renamed from: getInternalatRiskBlurb$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalatRiskBlurb() {
            return this.internalatRiskBlurb;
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

        /* JADX INFO: renamed from: getInternallateForfeit$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternallateForfeit() {
            return this.internallateForfeit;
        }

        /* JADX INFO: renamed from: getInternallateForfeitPlural$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternallateForfeitPlural() {
            return this.internallateForfeitPlural;
        }

        /* JADX INFO: renamed from: getInternalmissedBlock$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalmissedBlock() {
            return this.internalmissedBlock;
        }

        /* JADX INFO: renamed from: getInternalmissedBlockPlural$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalmissedBlockPlural() {
            return this.internalmissedBlockPlural;
        }

        /* JADX INFO: renamed from: getInternalreliabilityCategoryTitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalreliabilityCategoryTitle() {
            return this.internalreliabilityCategoryTitle;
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

        public final Builder lateForfeit(String lateForfeit) {
            this.internallateForfeit = lateForfeit;
            return this;
        }

        public final Builder lateForfeitPlural(String lateForfeitPlural) {
            this.internallateForfeitPlural = lateForfeitPlural;
            return this;
        }

        public final Builder missedBlock(String missedBlock) {
            this.internalmissedBlock = missedBlock;
            return this;
        }

        public final Builder missedBlockPlural(String missedBlockPlural) {
            this.internalmissedBlockPlural = missedBlockPlural;
            return this;
        }

        public final Builder reliabilityCategoryTitle(String reliabilityCategoryTitle) {
            this.internalreliabilityCategoryTitle = reliabilityCategoryTitle;
            return this;
        }

        public final void setInternalatRiskBlurb$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalatRiskBlurb = str;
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

        public final void setInternallateForfeit$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internallateForfeit = str;
        }

        public final void setInternallateForfeitPlural$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internallateForfeitPlural = str;
        }

        public final void setInternalmissedBlock$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalmissedBlock = str;
        }

        public final void setInternalmissedBlockPlural$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalmissedBlockPlural = str;
        }

        public final void setInternalreliabilityCategoryTitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalreliabilityCategoryTitle = str;
        }
    }

    private ReliabilityStrings(Builder builder) {
        this.reliabilityCategoryTitle = builder.getInternalreliabilityCategoryTitle();
        this.lateForfeit = builder.getInternallateForfeit();
        this.lateForfeitPlural = builder.getInternallateForfeitPlural();
        this.missedBlock = builder.getInternalmissedBlock();
        this.missedBlockPlural = builder.getInternalmissedBlockPlural();
        this.atRiskBlurb = builder.getInternalatRiskBlurb();
        this.goodBlurb = builder.getInternalgoodBlurb();
        this.greatBlurb = builder.getInternalgreatBlurb();
        this.improvementTips = builder.getInternalimprovementTips();
    }

    public /* synthetic */ ReliabilityStrings(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, ReliabilityStrings.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.ReliabilityStrings");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((ReliabilityStrings) other).hashCode()));
    }

    public final String getAtRiskBlurb() {
        return this.atRiskBlurb;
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

    public final String getLateForfeit() {
        return this.lateForfeit;
    }

    public final String getLateForfeitPlural() {
        return this.lateForfeitPlural;
    }

    public final String getMissedBlock() {
        return this.missedBlock;
    }

    public final String getMissedBlockPlural() {
        return this.missedBlockPlural;
    }

    public final String getReliabilityCategoryTitle() {
        return this.reliabilityCategoryTitle;
    }

    public int hashCode() {
        String str = this.reliabilityCategoryTitle;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.lateForfeit;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.lateForfeitPlural;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.missedBlock;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.missedBlockPlural;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.atRiskBlurb;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.goodBlurb;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.greatBlurb;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.improvementTips;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }
}
