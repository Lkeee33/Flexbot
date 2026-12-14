package com.amazon.rabbit.activityhub.rewards.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.promotions.model.Promotion;
import com.amazon.rabbit.lapin.utils.DateUtils;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverRewardsContent.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001'B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\b\u0010\nR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent;", "", "builder", "Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent$Builder;", "<init>", "(Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent$Builder;)V", "lastUpdatedTimestamp", "", "isRewardsBetaEnabled", "", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "rewardsInformation", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsInformation;", "getRewardsInformation", "()Lcom/amazon/rabbit/activityhub/rewards/model/RewardsInformation;", "rewardsMetadata", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsMetadata;", "getRewardsMetadata", "()Lcom/amazon/rabbit/activityhub/rewards/model/RewardsMetadata;", "benefitProviderInformation", "", "Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProviderProfile;", "getBenefitProviderInformation", "()Ljava/util/Map;", "rewardsHistoryReport", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsHistoryReport;", "getRewardsHistoryReport", "()Lcom/amazon/rabbit/activityhub/rewards/model/RewardsHistoryReport;", "promotion", "Lcom/amazon/rabbit/activityhub/promotions/model/Promotion;", "getPromotion", "()Lcom/amazon/rabbit/activityhub/promotions/model/Promotion;", "isEnrolledAnyBenefitProgram", "()Z", "lastUpdatedDateTime", "Ljava/time/ZonedDateTime;", "getLastUpdatedDateTime", "()Ljava/time/ZonedDateTime;", "Builder", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DriverRewardsContent {
    public static final int $stable = 8;
    private final Map<String, BenefitProviderProfile> benefitProviderInformation;
    private final Boolean isRewardsBetaEnabled;
    private final String lastUpdatedTimestamp;
    private final Promotion promotion;
    private final RewardsHistoryReport rewardsHistoryReport;
    private final RewardsInformation rewardsInformation;
    private final RewardsMetadata rewardsMetadata;

    /* JADX INFO: compiled from: DriverRewardsContent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005J\u0006\u00100\u001a\u000201J\u0015\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u00102J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0006J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u000e\u0010$\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+R&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent$Builder;", "", "<init>", "()V", "benefitProviderInformation", "", "", "Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProviderProfile;", "getBenefitProviderInformation$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/util/Map;", "setBenefitProviderInformation$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/util/Map;)V", "isRewardsBetaEnabled", "", "isRewardsBetaEnabled$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/lang/Boolean;", "setRewardsBetaEnabled$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "lastUpdatedTimestamp", "getLastUpdatedTimestamp$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/lang/String;", "setLastUpdatedTimestamp$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/lang/String;)V", "promotion", "Lcom/amazon/rabbit/activityhub/promotions/model/Promotion;", "getPromotion$FlexDriverPerformanceActivityHub_Kotlin_release", "()Lcom/amazon/rabbit/activityhub/promotions/model/Promotion;", "setPromotion$FlexDriverPerformanceActivityHub_Kotlin_release", "(Lcom/amazon/rabbit/activityhub/promotions/model/Promotion;)V", "rewardsHistoryReport", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsHistoryReport;", "getRewardsHistoryReport$FlexDriverPerformanceActivityHub_Kotlin_release", "()Lcom/amazon/rabbit/activityhub/rewards/model/RewardsHistoryReport;", "setRewardsHistoryReport$FlexDriverPerformanceActivityHub_Kotlin_release", "(Lcom/amazon/rabbit/activityhub/rewards/model/RewardsHistoryReport;)V", "rewardsInformation", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsInformation;", "getRewardsInformation$FlexDriverPerformanceActivityHub_Kotlin_release", "()Lcom/amazon/rabbit/activityhub/rewards/model/RewardsInformation;", "setRewardsInformation$FlexDriverPerformanceActivityHub_Kotlin_release", "(Lcom/amazon/rabbit/activityhub/rewards/model/RewardsInformation;)V", "rewardsMetadata", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsMetadata;", "getRewardsMetadata$FlexDriverPerformanceActivityHub_Kotlin_release", "()Lcom/amazon/rabbit/activityhub/rewards/model/RewardsMetadata;", "setRewardsMetadata$FlexDriverPerformanceActivityHub_Kotlin_release", "(Lcom/amazon/rabbit/activityhub/rewards/model/RewardsMetadata;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent;", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/activityhub/rewards/model/DriverRewardsContent$Builder;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        public Map<String, BenefitProviderProfile> benefitProviderInformation;
        private Boolean isRewardsBetaEnabled = Boolean.FALSE;
        private String lastUpdatedTimestamp = "";
        private Promotion promotion;
        private RewardsHistoryReport rewardsHistoryReport;
        public RewardsInformation rewardsInformation;
        public RewardsMetadata rewardsMetadata;

        public final Builder benefitProviderInformation(Map<String, BenefitProviderProfile> benefitProviderInformation) {
            Intrinsics.checkNotNullParameter(benefitProviderInformation, "benefitProviderInformation");
            setBenefitProviderInformation$FlexDriverPerformanceActivityHub_Kotlin_release(benefitProviderInformation);
            return this;
        }

        public final DriverRewardsContent build() {
            return new DriverRewardsContent(this, null);
        }

        public final Map<String, BenefitProviderProfile> getBenefitProviderInformation$FlexDriverPerformanceActivityHub_Kotlin_release() {
            Map<String, BenefitProviderProfile> map = this.benefitProviderInformation;
            if (map != null) {
                return map;
            }
            Intrinsics.throwUninitializedPropertyAccessException("benefitProviderInformation");
            return null;
        }

        /* JADX INFO: renamed from: getLastUpdatedTimestamp$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final String getLastUpdatedTimestamp() {
            return this.lastUpdatedTimestamp;
        }

        /* JADX INFO: renamed from: getPromotion$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final Promotion getPromotion() {
            return this.promotion;
        }

        /* JADX INFO: renamed from: getRewardsHistoryReport$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final RewardsHistoryReport getRewardsHistoryReport() {
            return this.rewardsHistoryReport;
        }

        public final RewardsInformation getRewardsInformation$FlexDriverPerformanceActivityHub_Kotlin_release() {
            RewardsInformation rewardsInformation = this.rewardsInformation;
            if (rewardsInformation != null) {
                return rewardsInformation;
            }
            Intrinsics.throwUninitializedPropertyAccessException("rewardsInformation");
            return null;
        }

        public final RewardsMetadata getRewardsMetadata$FlexDriverPerformanceActivityHub_Kotlin_release() {
            RewardsMetadata rewardsMetadata = this.rewardsMetadata;
            if (rewardsMetadata != null) {
                return rewardsMetadata;
            }
            Intrinsics.throwUninitializedPropertyAccessException("rewardsMetadata");
            return null;
        }

        public final Builder isRewardsBetaEnabled(Boolean isRewardsBetaEnabled) {
            this.isRewardsBetaEnabled = isRewardsBetaEnabled;
            return this;
        }

        /* JADX INFO: renamed from: isRewardsBetaEnabled$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final Boolean getIsRewardsBetaEnabled() {
            return this.isRewardsBetaEnabled;
        }

        public final Builder lastUpdatedTimestamp(String lastUpdatedTimestamp) {
            Intrinsics.checkNotNullParameter(lastUpdatedTimestamp, "lastUpdatedTimestamp");
            this.lastUpdatedTimestamp = lastUpdatedTimestamp;
            return this;
        }

        public final Builder promotion(Promotion promotion) {
            this.promotion = promotion;
            return this;
        }

        public final Builder rewardsHistoryReport(RewardsHistoryReport rewardsHistoryReport) {
            this.rewardsHistoryReport = rewardsHistoryReport;
            return this;
        }

        public final Builder rewardsInformation(RewardsInformation rewardsInformation) {
            Intrinsics.checkNotNullParameter(rewardsInformation, "rewardsInformation");
            setRewardsInformation$FlexDriverPerformanceActivityHub_Kotlin_release(rewardsInformation);
            return this;
        }

        public final Builder rewardsMetadata(RewardsMetadata rewardsMetadata) {
            Intrinsics.checkNotNullParameter(rewardsMetadata, "rewardsMetadata");
            setRewardsMetadata$FlexDriverPerformanceActivityHub_Kotlin_release(rewardsMetadata);
            return this;
        }

        public final void setBenefitProviderInformation$FlexDriverPerformanceActivityHub_Kotlin_release(Map<String, BenefitProviderProfile> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.benefitProviderInformation = map;
        }

        public final void setLastUpdatedTimestamp$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.lastUpdatedTimestamp = str;
        }

        public final void setPromotion$FlexDriverPerformanceActivityHub_Kotlin_release(Promotion promotion) {
            this.promotion = promotion;
        }

        public final void setRewardsBetaEnabled$FlexDriverPerformanceActivityHub_Kotlin_release(Boolean bool) {
            this.isRewardsBetaEnabled = bool;
        }

        public final void setRewardsHistoryReport$FlexDriverPerformanceActivityHub_Kotlin_release(RewardsHistoryReport rewardsHistoryReport) {
            this.rewardsHistoryReport = rewardsHistoryReport;
        }

        public final void setRewardsInformation$FlexDriverPerformanceActivityHub_Kotlin_release(RewardsInformation rewardsInformation) {
            Intrinsics.checkNotNullParameter(rewardsInformation, "<set-?>");
            this.rewardsInformation = rewardsInformation;
        }

        public final void setRewardsMetadata$FlexDriverPerformanceActivityHub_Kotlin_release(RewardsMetadata rewardsMetadata) {
            Intrinsics.checkNotNullParameter(rewardsMetadata, "<set-?>");
            this.rewardsMetadata = rewardsMetadata;
        }
    }

    private DriverRewardsContent(Builder builder) {
        this.lastUpdatedTimestamp = builder.getLastUpdatedTimestamp();
        this.isRewardsBetaEnabled = builder.getIsRewardsBetaEnabled();
        this.rewardsInformation = builder.getRewardsInformation$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.rewardsMetadata = builder.getRewardsMetadata$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.benefitProviderInformation = builder.getBenefitProviderInformation$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.rewardsHistoryReport = builder.getRewardsHistoryReport();
        this.promotion = builder.getPromotion();
    }

    public /* synthetic */ DriverRewardsContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final Map<String, BenefitProviderProfile> getBenefitProviderInformation() {
        return this.benefitProviderInformation;
    }

    public final ZonedDateTime getLastUpdatedDateTime() {
        return DateUtils.INSTANCE.parseDate(this.lastUpdatedTimestamp);
    }

    public final Promotion getPromotion() {
        return this.promotion;
    }

    public final RewardsHistoryReport getRewardsHistoryReport() {
        return this.rewardsHistoryReport;
    }

    public final RewardsInformation getRewardsInformation() {
        return this.rewardsInformation;
    }

    public final RewardsMetadata getRewardsMetadata() {
        return this.rewardsMetadata;
    }

    public final boolean isEnrolledAnyBenefitProgram() {
        Collection<BenefitProviderProfile> collectionValues = this.benefitProviderInformation.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((BenefitProviderProfile) it.next()).getEnrolled()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: isRewardsBetaEnabled, reason: from getter */
    public final Boolean getIsRewardsBetaEnabled() {
        return this.isRewardsBetaEnabled;
    }
}
