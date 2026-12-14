package com.amazon.rabbit.activityhub.rewards.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BenefitProviderProfile.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProviderProfile;", "", "builder", "Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProviderProfile$Builder;", "<init>", "(Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProviderProfile$Builder;)V", LicensePlateEnrollmentMetrics.DESCRIPTION_ENROLLED, "", "getEnrolled", "()Z", "externalId", "", "getExternalId", "()Ljava/lang/String;", "enrolmentURI", "getEnrolmentURI", "Builder", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BenefitProviderProfile {
    public static final int $stable = 0;
    private final boolean enrolled;
    private final String enrolmentURI;
    private final String externalId;

    /* JADX INFO: compiled from: BenefitProviderProfile.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u0013\u001a\u00020\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProviderProfile$Builder;", "", "<init>", "()V", LicensePlateEnrollmentMetrics.DESCRIPTION_ENROLLED, "", "getEnrolled$FlexDriverPerformanceActivityHub_Kotlin_release", "()Z", "setEnrolled$FlexDriverPerformanceActivityHub_Kotlin_release", "(Z)V", "externalId", "", "getExternalId$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/lang/String;", "setExternalId$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/lang/String;)V", "enrolmentURI", "getEnrolmentURI$FlexDriverPerformanceActivityHub_Kotlin_release", "setEnrolmentURI$FlexDriverPerformanceActivityHub_Kotlin_release", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProviderProfile;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private boolean enrolled;
        private String externalId = "";
        private String enrolmentURI = "";

        public final BenefitProviderProfile build() {
            return new BenefitProviderProfile(this, null);
        }

        public final Builder enrolled(boolean enrolled) {
            this.enrolled = enrolled;
            return this;
        }

        public final Builder enrolmentURI(String enrolmentURI) {
            this.enrolmentURI = enrolmentURI;
            return this;
        }

        public final Builder externalId(String externalId) {
            Intrinsics.checkNotNullParameter(externalId, "externalId");
            this.externalId = externalId;
            return this;
        }

        /* JADX INFO: renamed from: getEnrolled$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final boolean getEnrolled() {
            return this.enrolled;
        }

        /* JADX INFO: renamed from: getEnrolmentURI$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final String getEnrolmentURI() {
            return this.enrolmentURI;
        }

        /* JADX INFO: renamed from: getExternalId$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final String getExternalId() {
            return this.externalId;
        }

        public final void setEnrolled$FlexDriverPerformanceActivityHub_Kotlin_release(boolean z2) {
            this.enrolled = z2;
        }

        public final void setEnrolmentURI$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            this.enrolmentURI = str;
        }

        public final void setExternalId$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            this.externalId = str;
        }
    }

    private BenefitProviderProfile(Builder builder) {
        this.enrolled = builder.getEnrolled();
        this.externalId = builder.getExternalId();
        this.enrolmentURI = builder.getEnrolmentURI();
    }

    public /* synthetic */ BenefitProviderProfile(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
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
}
