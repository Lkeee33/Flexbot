package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BenefitProviderProfile.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/BenefitProviderProfile;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/BenefitProviderProfile$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/BenefitProviderProfile$Builder;)V", LicensePlateEnrollmentMetrics.DESCRIPTION_ENROLLED, "", "getEnrolled", "()Z", "externalId", "", "getExternalId", "()Ljava/lang/String;", "enrolmentURI", "getEnrolmentURI", "equals", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BenefitProviderProfile {
    private final boolean enrolled;
    private final String enrolmentURI;
    private final String externalId;

    /* JADX INFO: compiled from: BenefitProviderProfile.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u0018\u001a\u00020\u0019R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/BenefitProviderProfile$Builder;", "", "<init>", "()V", "internalenrolled", "", "getInternalenrolled$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalenrolled$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internalexternalId", "", "getInternalexternalId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalexternalId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalenrolmentURI", "getInternalenrolmentURI$RabbitInstructionServiceClient_Kotlin_release", "setInternalenrolmentURI$RabbitInstructionServiceClient_Kotlin_release", LicensePlateEnrollmentMetrics.DESCRIPTION_ENROLLED, "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/BenefitProviderProfile$Builder;", "externalId", "enrolmentURI", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/BenefitProviderProfile;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Boolean internalenrolled;
        private String internalenrolmentURI;
        private String internalexternalId;

        public final BenefitProviderProfile build() {
            return new BenefitProviderProfile(this, null);
        }

        public final Builder enrolled(Boolean enrolled) {
            this.internalenrolled = enrolled;
            return this;
        }

        public final Builder enrolmentURI(String enrolmentURI) {
            this.internalenrolmentURI = enrolmentURI;
            return this;
        }

        public final Builder externalId(String externalId) {
            this.internalexternalId = externalId;
            return this;
        }

        /* JADX INFO: renamed from: getInternalenrolled$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalenrolled() {
            return this.internalenrolled;
        }

        /* JADX INFO: renamed from: getInternalenrolmentURI$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalenrolmentURI() {
            return this.internalenrolmentURI;
        }

        /* JADX INFO: renamed from: getInternalexternalId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalexternalId() {
            return this.internalexternalId;
        }

        public final void setInternalenrolled$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalenrolled = bool;
        }

        public final void setInternalenrolmentURI$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalenrolmentURI = str;
        }

        public final void setInternalexternalId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalexternalId = str;
        }
    }

    private BenefitProviderProfile(Builder builder) {
        Boolean internalenrolled = builder.getInternalenrolled();
        Intrinsics.checkNotNull(internalenrolled);
        this.enrolled = internalenrolled.booleanValue();
        this.externalId = builder.getInternalexternalId();
        this.enrolmentURI = builder.getInternalenrolmentURI();
    }

    public /* synthetic */ BenefitProviderProfile(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, BenefitProviderProfile.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.BenefitProviderProfile");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((BenefitProviderProfile) other).hashCode()));
    }

    public final boolean getEnrolled() {
        return this.enrolled;
    }

    public final String getEnrolmentURI() {
        return this.enrolmentURI;
    }

    public final String getExternalId() {
        return this.externalId;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enrolled) * 31;
        String str = this.externalId;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.enrolmentURI;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
