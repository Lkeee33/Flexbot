package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverStandingContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\"B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001d\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0082\u0004J\n\u0010 \u001a\u00020!H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\f\u0010\u000eR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\tR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\tR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/DriverStandingContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/DriverStandingContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/DriverStandingContent$Builder;)V", "lastUpdatedTimestamp", "", "getLastUpdatedTimestamp", "()Ljava/lang/String;", "joinDate", "getJoinDate", "isExperienced", "", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "isNewDriver", "overallProviderStanding", "Lcom/amazon/rabbit/instruction/client/kotlin/OverallProviderStanding;", "getOverallProviderStanding", "()Lcom/amazon/rabbit/instruction/client/kotlin/OverallProviderStanding;", "distributionURL", "getDistributionURL", "countryCode", "getCountryCode", "standingsV2Content", "Lcom/amazon/rabbit/instruction/client/kotlin/StandingsV2;", "getStandingsV2Content", "()Lcom/amazon/rabbit/instruction/client/kotlin/StandingsV2;", "equals", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DriverStandingContent extends Content {
    private final String countryCode;
    private final String distributionURL;
    private final Boolean isExperienced;
    private final Boolean isNewDriver;
    private final String joinDate;
    private final String lastUpdatedTimestamp;
    private final OverallProviderStanding overallProviderStanding;
    private final StandingsV2 standingsV2Content;

    /* JADX INFO: compiled from: DriverStandingContent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010)\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0005J\u0010\u0010*\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\u0005J\u0015\u0010+\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010,J\u0015\u0010-\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010,J\u0010\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u0018J\u0010\u0010/\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u0010\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0010\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010$J\u0006\u00102\u001a\u000203R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\tR\u001c\u0010 \u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u00064"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/DriverStandingContent$Builder;", "", "<init>", "()V", "internallastUpdatedTimestamp", "", "getInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaljoinDate", "getInternaljoinDate$RabbitInstructionServiceClient_Kotlin_release", "setInternaljoinDate$RabbitInstructionServiceClient_Kotlin_release", "internalisExperienced", "", "getInternalisExperienced$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalisExperienced$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internalisNewDriver", "getInternalisNewDriver$RabbitInstructionServiceClient_Kotlin_release", "setInternalisNewDriver$RabbitInstructionServiceClient_Kotlin_release", "internaloverallProviderStanding", "Lcom/amazon/rabbit/instruction/client/kotlin/OverallProviderStanding;", "getInternaloverallProviderStanding$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/OverallProviderStanding;", "setInternaloverallProviderStanding$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/OverallProviderStanding;)V", "internaldistributionURL", "getInternaldistributionURL$RabbitInstructionServiceClient_Kotlin_release", "setInternaldistributionURL$RabbitInstructionServiceClient_Kotlin_release", "internalcountryCode", "getInternalcountryCode$RabbitInstructionServiceClient_Kotlin_release", "setInternalcountryCode$RabbitInstructionServiceClient_Kotlin_release", "internalstandingsV2Content", "Lcom/amazon/rabbit/instruction/client/kotlin/StandingsV2;", "getInternalstandingsV2Content$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/StandingsV2;", "setInternalstandingsV2Content$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/StandingsV2;)V", "lastUpdatedTimestamp", "joinDate", "isExperienced", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/DriverStandingContent$Builder;", "isNewDriver", "overallProviderStanding", "distributionURL", "countryCode", "standingsV2Content", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/DriverStandingContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalcountryCode;
        private String internaldistributionURL;
        private Boolean internalisExperienced;
        private Boolean internalisNewDriver;
        private String internaljoinDate;
        private String internallastUpdatedTimestamp;
        private OverallProviderStanding internaloverallProviderStanding;
        private StandingsV2 internalstandingsV2Content;

        public final DriverStandingContent build() {
            return new DriverStandingContent(this, null);
        }

        public final Builder countryCode(String countryCode) {
            this.internalcountryCode = countryCode;
            return this;
        }

        public final Builder distributionURL(String distributionURL) {
            this.internaldistributionURL = distributionURL;
            return this;
        }

        /* JADX INFO: renamed from: getInternalcountryCode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcountryCode() {
            return this.internalcountryCode;
        }

        /* JADX INFO: renamed from: getInternaldistributionURL$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldistributionURL() {
            return this.internaldistributionURL;
        }

        /* JADX INFO: renamed from: getInternalisExperienced$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisExperienced() {
            return this.internalisExperienced;
        }

        /* JADX INFO: renamed from: getInternalisNewDriver$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisNewDriver() {
            return this.internalisNewDriver;
        }

        /* JADX INFO: renamed from: getInternaljoinDate$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaljoinDate() {
            return this.internaljoinDate;
        }

        /* JADX INFO: renamed from: getInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternallastUpdatedTimestamp() {
            return this.internallastUpdatedTimestamp;
        }

        /* JADX INFO: renamed from: getInternaloverallProviderStanding$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final OverallProviderStanding getInternaloverallProviderStanding() {
            return this.internaloverallProviderStanding;
        }

        /* JADX INFO: renamed from: getInternalstandingsV2Content$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final StandingsV2 getInternalstandingsV2Content() {
            return this.internalstandingsV2Content;
        }

        public final Builder isExperienced(Boolean isExperienced) {
            this.internalisExperienced = isExperienced;
            return this;
        }

        public final Builder isNewDriver(Boolean isNewDriver) {
            this.internalisNewDriver = isNewDriver;
            return this;
        }

        public final Builder joinDate(String joinDate) {
            this.internaljoinDate = joinDate;
            return this;
        }

        public final Builder lastUpdatedTimestamp(String lastUpdatedTimestamp) {
            this.internallastUpdatedTimestamp = lastUpdatedTimestamp;
            return this;
        }

        public final Builder overallProviderStanding(OverallProviderStanding overallProviderStanding) {
            this.internaloverallProviderStanding = overallProviderStanding;
            return this;
        }

        public final void setInternalcountryCode$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcountryCode = str;
        }

        public final void setInternaldistributionURL$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldistributionURL = str;
        }

        public final void setInternalisExperienced$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisExperienced = bool;
        }

        public final void setInternalisNewDriver$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisNewDriver = bool;
        }

        public final void setInternaljoinDate$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaljoinDate = str;
        }

        public final void setInternallastUpdatedTimestamp$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internallastUpdatedTimestamp = str;
        }

        public final void setInternaloverallProviderStanding$RabbitInstructionServiceClient_Kotlin_release(OverallProviderStanding overallProviderStanding) {
            this.internaloverallProviderStanding = overallProviderStanding;
        }

        public final void setInternalstandingsV2Content$RabbitInstructionServiceClient_Kotlin_release(StandingsV2 standingsV2) {
            this.internalstandingsV2Content = standingsV2;
        }

        public final Builder standingsV2Content(StandingsV2 standingsV2Content) {
            this.internalstandingsV2Content = standingsV2Content;
            return this;
        }
    }

    private DriverStandingContent(Builder builder) {
        String internallastUpdatedTimestamp = builder.getInternallastUpdatedTimestamp();
        Intrinsics.checkNotNull(internallastUpdatedTimestamp);
        this.lastUpdatedTimestamp = internallastUpdatedTimestamp;
        this.joinDate = builder.getInternaljoinDate();
        this.isExperienced = builder.getInternalisExperienced();
        this.isNewDriver = builder.getInternalisNewDriver();
        this.overallProviderStanding = builder.getInternaloverallProviderStanding();
        this.distributionURL = builder.getInternaldistributionURL();
        this.countryCode = builder.getInternalcountryCode();
        this.standingsV2Content = builder.getInternalstandingsV2Content();
    }

    public /* synthetic */ DriverStandingContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, DriverStandingContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.DriverStandingContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((DriverStandingContent) other).hashCode()));
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDistributionURL() {
        return this.distributionURL;
    }

    public final String getJoinDate() {
        return this.joinDate;
    }

    public final String getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public final OverallProviderStanding getOverallProviderStanding() {
        return this.overallProviderStanding;
    }

    public final StandingsV2 getStandingsV2Content() {
        return this.standingsV2Content;
    }

    public int hashCode() {
        int iHashCode = this.lastUpdatedTimestamp.hashCode() * 31;
        String str = this.joinDate;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Boolean bool = this.isExperienced;
        int iHashCode3 = (iHashCode2 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        Boolean bool2 = this.isNewDriver;
        int iHashCode4 = (iHashCode3 + (bool2 != null ? Boolean.hashCode(bool2.booleanValue()) : 0)) * 31;
        OverallProviderStanding overallProviderStanding = this.overallProviderStanding;
        String string = overallProviderStanding != null ? overallProviderStanding.toString() : null;
        int iHashCode5 = (iHashCode4 + (string != null ? string.hashCode() : 0)) * 31;
        String str2 = this.distributionURL;
        int iHashCode6 = (iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.countryCode;
        int iHashCode7 = (iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31;
        StandingsV2 standingsV2 = this.standingsV2Content;
        String string2 = standingsV2 != null ? standingsV2.toString() : null;
        return iHashCode7 + (string2 != null ? string2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isExperienced, reason: from getter */
    public final Boolean getIsExperienced() {
        return this.isExperienced;
    }

    /* JADX INFO: renamed from: isNewDriver, reason: from getter */
    public final Boolean getIsNewDriver() {
        return this.isNewDriver;
    }
}
