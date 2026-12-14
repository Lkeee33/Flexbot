package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingStrings.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001#B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010!\u001a\u00020\"H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\t¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/StandingStrings;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/StandingStrings$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/StandingStrings$Builder;)V", "standingCategoryTitle", "", "getStandingCategoryTitle", "()Ljava/lang/String;", "header", "getHeader", "customerFacingAtRiskStanding", "getCustomerFacingAtRiskStanding", "customerFacingGoodStanding", "getCustomerFacingGoodStanding", "customerFacingGreatStanding", "getCustomerFacingGreatStanding", "impactDescriptionAtRisk", "getImpactDescriptionAtRisk", "impactDescriptionGood", "getImpactDescriptionGood", "impactDescriptionGreat", "getImpactDescriptionGreat", "faqLink", "getFaqLink", "strongestAreaHeader", "getStrongestAreaHeader", "weakestAreaHeader", "getWeakestAreaHeader", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StandingStrings {
    private final String customerFacingAtRiskStanding;
    private final String customerFacingGoodStanding;
    private final String customerFacingGreatStanding;
    private final String faqLink;
    private final String header;
    private final String impactDescriptionAtRisk;
    private final String impactDescriptionGood;
    private final String impactDescriptionGreat;
    private final String standingCategoryTitle;
    private final String strongestAreaHeader;
    private final String weakestAreaHeader;

    /* JADX INFO: compiled from: StandingStrings.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b.\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010(\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u0005J\u0010\u0010)\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0005J\u0010\u0010*\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\u0005J\u0010\u0010+\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u0005J\u0010\u0010,\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0005J\u0010\u0010-\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\u0005J\u0010\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u0005J\u0010\u0010/\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u0010\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0010\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0005J\u0010\u00102\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u00010\u0005J\u0006\u00103\u001a\u000204R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\t¨\u00065"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/StandingStrings$Builder;", "", "<init>", "()V", "internalstandingCategoryTitle", "", "getInternalstandingCategoryTitle$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalstandingCategoryTitle$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalheader", "getInternalheader$RabbitInstructionServiceClient_Kotlin_release", "setInternalheader$RabbitInstructionServiceClient_Kotlin_release", "internalcustomerFacingAtRiskStanding", "getInternalcustomerFacingAtRiskStanding$RabbitInstructionServiceClient_Kotlin_release", "setInternalcustomerFacingAtRiskStanding$RabbitInstructionServiceClient_Kotlin_release", "internalcustomerFacingGoodStanding", "getInternalcustomerFacingGoodStanding$RabbitInstructionServiceClient_Kotlin_release", "setInternalcustomerFacingGoodStanding$RabbitInstructionServiceClient_Kotlin_release", "internalcustomerFacingGreatStanding", "getInternalcustomerFacingGreatStanding$RabbitInstructionServiceClient_Kotlin_release", "setInternalcustomerFacingGreatStanding$RabbitInstructionServiceClient_Kotlin_release", "internalimpactDescriptionAtRisk", "getInternalimpactDescriptionAtRisk$RabbitInstructionServiceClient_Kotlin_release", "setInternalimpactDescriptionAtRisk$RabbitInstructionServiceClient_Kotlin_release", "internalimpactDescriptionGood", "getInternalimpactDescriptionGood$RabbitInstructionServiceClient_Kotlin_release", "setInternalimpactDescriptionGood$RabbitInstructionServiceClient_Kotlin_release", "internalimpactDescriptionGreat", "getInternalimpactDescriptionGreat$RabbitInstructionServiceClient_Kotlin_release", "setInternalimpactDescriptionGreat$RabbitInstructionServiceClient_Kotlin_release", "internalfaqLink", "getInternalfaqLink$RabbitInstructionServiceClient_Kotlin_release", "setInternalfaqLink$RabbitInstructionServiceClient_Kotlin_release", "internalstrongestAreaHeader", "getInternalstrongestAreaHeader$RabbitInstructionServiceClient_Kotlin_release", "setInternalstrongestAreaHeader$RabbitInstructionServiceClient_Kotlin_release", "internalweakestAreaHeader", "getInternalweakestAreaHeader$RabbitInstructionServiceClient_Kotlin_release", "setInternalweakestAreaHeader$RabbitInstructionServiceClient_Kotlin_release", "standingCategoryTitle", "header", "customerFacingAtRiskStanding", "customerFacingGoodStanding", "customerFacingGreatStanding", "impactDescriptionAtRisk", "impactDescriptionGood", "impactDescriptionGreat", "faqLink", "strongestAreaHeader", "weakestAreaHeader", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/StandingStrings;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalcustomerFacingAtRiskStanding;
        private String internalcustomerFacingGoodStanding;
        private String internalcustomerFacingGreatStanding;
        private String internalfaqLink;
        private String internalheader;
        private String internalimpactDescriptionAtRisk;
        private String internalimpactDescriptionGood;
        private String internalimpactDescriptionGreat;
        private String internalstandingCategoryTitle;
        private String internalstrongestAreaHeader;
        private String internalweakestAreaHeader;

        public final StandingStrings build() {
            return new StandingStrings(this, null);
        }

        public final Builder customerFacingAtRiskStanding(String customerFacingAtRiskStanding) {
            this.internalcustomerFacingAtRiskStanding = customerFacingAtRiskStanding;
            return this;
        }

        public final Builder customerFacingGoodStanding(String customerFacingGoodStanding) {
            this.internalcustomerFacingGoodStanding = customerFacingGoodStanding;
            return this;
        }

        public final Builder customerFacingGreatStanding(String customerFacingGreatStanding) {
            this.internalcustomerFacingGreatStanding = customerFacingGreatStanding;
            return this;
        }

        public final Builder faqLink(String faqLink) {
            this.internalfaqLink = faqLink;
            return this;
        }

        /* JADX INFO: renamed from: getInternalcustomerFacingAtRiskStanding$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcustomerFacingAtRiskStanding() {
            return this.internalcustomerFacingAtRiskStanding;
        }

        /* JADX INFO: renamed from: getInternalcustomerFacingGoodStanding$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcustomerFacingGoodStanding() {
            return this.internalcustomerFacingGoodStanding;
        }

        /* JADX INFO: renamed from: getInternalcustomerFacingGreatStanding$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcustomerFacingGreatStanding() {
            return this.internalcustomerFacingGreatStanding;
        }

        /* JADX INFO: renamed from: getInternalfaqLink$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalfaqLink() {
            return this.internalfaqLink;
        }

        /* JADX INFO: renamed from: getInternalheader$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalheader() {
            return this.internalheader;
        }

        /* JADX INFO: renamed from: getInternalimpactDescriptionAtRisk$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalimpactDescriptionAtRisk() {
            return this.internalimpactDescriptionAtRisk;
        }

        /* JADX INFO: renamed from: getInternalimpactDescriptionGood$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalimpactDescriptionGood() {
            return this.internalimpactDescriptionGood;
        }

        /* JADX INFO: renamed from: getInternalimpactDescriptionGreat$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalimpactDescriptionGreat() {
            return this.internalimpactDescriptionGreat;
        }

        /* JADX INFO: renamed from: getInternalstandingCategoryTitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstandingCategoryTitle() {
            return this.internalstandingCategoryTitle;
        }

        /* JADX INFO: renamed from: getInternalstrongestAreaHeader$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstrongestAreaHeader() {
            return this.internalstrongestAreaHeader;
        }

        /* JADX INFO: renamed from: getInternalweakestAreaHeader$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalweakestAreaHeader() {
            return this.internalweakestAreaHeader;
        }

        public final Builder header(String header) {
            this.internalheader = header;
            return this;
        }

        public final Builder impactDescriptionAtRisk(String impactDescriptionAtRisk) {
            this.internalimpactDescriptionAtRisk = impactDescriptionAtRisk;
            return this;
        }

        public final Builder impactDescriptionGood(String impactDescriptionGood) {
            this.internalimpactDescriptionGood = impactDescriptionGood;
            return this;
        }

        public final Builder impactDescriptionGreat(String impactDescriptionGreat) {
            this.internalimpactDescriptionGreat = impactDescriptionGreat;
            return this;
        }

        public final void setInternalcustomerFacingAtRiskStanding$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcustomerFacingAtRiskStanding = str;
        }

        public final void setInternalcustomerFacingGoodStanding$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcustomerFacingGoodStanding = str;
        }

        public final void setInternalcustomerFacingGreatStanding$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcustomerFacingGreatStanding = str;
        }

        public final void setInternalfaqLink$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalfaqLink = str;
        }

        public final void setInternalheader$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalheader = str;
        }

        public final void setInternalimpactDescriptionAtRisk$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalimpactDescriptionAtRisk = str;
        }

        public final void setInternalimpactDescriptionGood$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalimpactDescriptionGood = str;
        }

        public final void setInternalimpactDescriptionGreat$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalimpactDescriptionGreat = str;
        }

        public final void setInternalstandingCategoryTitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstandingCategoryTitle = str;
        }

        public final void setInternalstrongestAreaHeader$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstrongestAreaHeader = str;
        }

        public final void setInternalweakestAreaHeader$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalweakestAreaHeader = str;
        }

        public final Builder standingCategoryTitle(String standingCategoryTitle) {
            this.internalstandingCategoryTitle = standingCategoryTitle;
            return this;
        }

        public final Builder strongestAreaHeader(String strongestAreaHeader) {
            this.internalstrongestAreaHeader = strongestAreaHeader;
            return this;
        }

        public final Builder weakestAreaHeader(String weakestAreaHeader) {
            this.internalweakestAreaHeader = weakestAreaHeader;
            return this;
        }
    }

    private StandingStrings(Builder builder) {
        this.standingCategoryTitle = builder.getInternalstandingCategoryTitle();
        this.header = builder.getInternalheader();
        this.customerFacingAtRiskStanding = builder.getInternalcustomerFacingAtRiskStanding();
        this.customerFacingGoodStanding = builder.getInternalcustomerFacingGoodStanding();
        this.customerFacingGreatStanding = builder.getInternalcustomerFacingGreatStanding();
        this.impactDescriptionAtRisk = builder.getInternalimpactDescriptionAtRisk();
        this.impactDescriptionGood = builder.getInternalimpactDescriptionGood();
        this.impactDescriptionGreat = builder.getInternalimpactDescriptionGreat();
        this.faqLink = builder.getInternalfaqLink();
        this.strongestAreaHeader = builder.getInternalstrongestAreaHeader();
        this.weakestAreaHeader = builder.getInternalweakestAreaHeader();
    }

    public /* synthetic */ StandingStrings(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, StandingStrings.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.StandingStrings");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((StandingStrings) other).hashCode()));
    }

    public final String getCustomerFacingAtRiskStanding() {
        return this.customerFacingAtRiskStanding;
    }

    public final String getCustomerFacingGoodStanding() {
        return this.customerFacingGoodStanding;
    }

    public final String getCustomerFacingGreatStanding() {
        return this.customerFacingGreatStanding;
    }

    public final String getFaqLink() {
        return this.faqLink;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getImpactDescriptionAtRisk() {
        return this.impactDescriptionAtRisk;
    }

    public final String getImpactDescriptionGood() {
        return this.impactDescriptionGood;
    }

    public final String getImpactDescriptionGreat() {
        return this.impactDescriptionGreat;
    }

    public final String getStandingCategoryTitle() {
        return this.standingCategoryTitle;
    }

    public final String getStrongestAreaHeader() {
        return this.strongestAreaHeader;
    }

    public final String getWeakestAreaHeader() {
        return this.weakestAreaHeader;
    }

    public int hashCode() {
        String str = this.standingCategoryTitle;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.header;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.customerFacingAtRiskStanding;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.customerFacingGoodStanding;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.customerFacingGreatStanding;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.impactDescriptionAtRisk;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.impactDescriptionGood;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.impactDescriptionGreat;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.faqLink;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.strongestAreaHeader;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.weakestAreaHeader;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }
}
