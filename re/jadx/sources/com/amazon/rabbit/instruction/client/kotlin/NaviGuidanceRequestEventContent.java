package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NaviGuidanceRequestEventContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0082\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NaviGuidanceRequestEventContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/NaviGuidanceRequestEventContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/NaviGuidanceRequestEventContent$Builder;)V", "appLanguage", "", "getAppLanguage", "()Ljava/lang/String;", "languageCode", "getLanguageCode", "countryCode", "getCountryCode", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NaviGuidanceRequestEventContent extends EventContent {
    private final String appLanguage;
    private final String countryCode;
    private final String languageCode;

    /* JADX INFO: compiled from: NaviGuidanceRequestEventContent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0013\u001a\u00020\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/NaviGuidanceRequestEventContent$Builder;", "", "<init>", "()V", "internalappLanguage", "", "getInternalappLanguage$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalappLanguage$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internallanguageCode", "getInternallanguageCode$RabbitInstructionServiceClient_Kotlin_release", "setInternallanguageCode$RabbitInstructionServiceClient_Kotlin_release", "internalcountryCode", "getInternalcountryCode$RabbitInstructionServiceClient_Kotlin_release", "setInternalcountryCode$RabbitInstructionServiceClient_Kotlin_release", "appLanguage", "languageCode", "countryCode", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/NaviGuidanceRequestEventContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalappLanguage;
        private String internalcountryCode;
        private String internallanguageCode;

        public final Builder appLanguage(String appLanguage) {
            this.internalappLanguage = appLanguage;
            return this;
        }

        public final NaviGuidanceRequestEventContent build() {
            return new NaviGuidanceRequestEventContent(this, null);
        }

        public final Builder countryCode(String countryCode) {
            this.internalcountryCode = countryCode;
            return this;
        }

        /* JADX INFO: renamed from: getInternalappLanguage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalappLanguage() {
            return this.internalappLanguage;
        }

        /* JADX INFO: renamed from: getInternalcountryCode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcountryCode() {
            return this.internalcountryCode;
        }

        /* JADX INFO: renamed from: getInternallanguageCode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternallanguageCode() {
            return this.internallanguageCode;
        }

        public final Builder languageCode(String languageCode) {
            this.internallanguageCode = languageCode;
            return this;
        }

        public final void setInternalappLanguage$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalappLanguage = str;
        }

        public final void setInternalcountryCode$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcountryCode = str;
        }

        public final void setInternallanguageCode$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internallanguageCode = str;
        }
    }

    private NaviGuidanceRequestEventContent(Builder builder) {
        this.appLanguage = builder.getInternalappLanguage();
        this.languageCode = builder.getInternallanguageCode();
        this.countryCode = builder.getInternalcountryCode();
    }

    public /* synthetic */ NaviGuidanceRequestEventContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, NaviGuidanceRequestEventContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.NaviGuidanceRequestEventContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((NaviGuidanceRequestEventContent) other).hashCode()));
    }

    public final String getAppLanguage() {
        return this.appLanguage;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getLanguageCode() {
        return this.languageCode;
    }

    public int hashCode() {
        String str = this.appLanguage;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.languageCode;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.countryCode;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
