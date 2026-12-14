package com.amazon.rabbit.activityhub.rewards.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.lapin.utils.DateUtils;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsInformation.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001#B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\rR\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0011\u0010!\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001e¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardsInformation;", "", "builder", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsInformation$Builder;", "<init>", "(Lcom/amazon/rabbit/activityhub/rewards/model/RewardsInformation$Builder;)V", "currentWindowRewardTier", "", "getCurrentWindowRewardTier", "()Ljava/lang/String;", "currentWindowRewardTierValue", "", "getCurrentWindowRewardTierValue", "()J", "previousWindowRewardTier", "getPreviousWindowRewardTier", "previousWindowRewardTierValue", "getPreviousWindowRewardTierValue", "actualRewardTier", "getActualRewardTier", "actualRewardTierValue", "getActualRewardTierValue", "currentEarningWindowStartTime", "currentEarningWindowEndTime", "rewardTierExpiryTime", "totalPointsEarnedInWindow", "getTotalPointsEarnedInWindow", "currentEarningWindowStartDateTime", "Ljava/time/ZonedDateTime;", "getCurrentEarningWindowStartDateTime", "()Ljava/time/ZonedDateTime;", "currentEarningWindowEndDateTime", "getCurrentEarningWindowEndDateTime", "rewardTierExpiryDateTime", "getRewardTierExpiryDateTime", "Builder", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsInformation {
    public static final int $stable = 0;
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
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010(\u001a\u00020)J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u000bJ\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0005J\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u0005X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\u001c\u001a\u00020\u0005X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000f¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardsInformation$Builder;", "", "<init>", "()V", "currentWindowRewardTier", "", "getCurrentWindowRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/lang/String;", "setCurrentWindowRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/lang/String;)V", "currentWindowRewardTierValue", "", "getCurrentWindowRewardTierValue$FlexDriverPerformanceActivityHub_Kotlin_release", "()J", "setCurrentWindowRewardTierValue$FlexDriverPerformanceActivityHub_Kotlin_release", "(J)V", "previousWindowRewardTier", "getPreviousWindowRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release", "setPreviousWindowRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release", "previousWindowRewardTierValue", "getPreviousWindowRewardTierValue$FlexDriverPerformanceActivityHub_Kotlin_release", "setPreviousWindowRewardTierValue$FlexDriverPerformanceActivityHub_Kotlin_release", "actualRewardTier", "getActualRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release", "setActualRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release", "actualRewardTierValue", "getActualRewardTierValue$FlexDriverPerformanceActivityHub_Kotlin_release", "setActualRewardTierValue$FlexDriverPerformanceActivityHub_Kotlin_release", "currentEarningWindowStartTime", "getCurrentEarningWindowStartTime$FlexDriverPerformanceActivityHub_Kotlin_release", "setCurrentEarningWindowStartTime$FlexDriverPerformanceActivityHub_Kotlin_release", "currentEarningWindowEndTime", "getCurrentEarningWindowEndTime$FlexDriverPerformanceActivityHub_Kotlin_release", "setCurrentEarningWindowEndTime$FlexDriverPerformanceActivityHub_Kotlin_release", "rewardTierExpiryTime", "getRewardTierExpiryTime$FlexDriverPerformanceActivityHub_Kotlin_release", "setRewardTierExpiryTime$FlexDriverPerformanceActivityHub_Kotlin_release", "totalPointsEarnedInWindow", "getTotalPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "setTotalPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsInformation;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        public String actualRewardTier;
        private long actualRewardTierValue;
        public String currentEarningWindowEndTime;
        public String currentEarningWindowStartTime;
        public String currentWindowRewardTier;
        private long currentWindowRewardTierValue;
        private String previousWindowRewardTier = "";
        private long previousWindowRewardTierValue;
        public String rewardTierExpiryTime;
        private long totalPointsEarnedInWindow;

        public final Builder actualRewardTier(String actualRewardTier) {
            Intrinsics.checkNotNullParameter(actualRewardTier, "actualRewardTier");
            setActualRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release(actualRewardTier);
            return this;
        }

        public final Builder actualRewardTierValue(long actualRewardTierValue) {
            this.actualRewardTierValue = actualRewardTierValue;
            return this;
        }

        public final RewardsInformation build() {
            return new RewardsInformation(this, null);
        }

        public final Builder currentEarningWindowEndTime(String currentEarningWindowEndTime) {
            Intrinsics.checkNotNullParameter(currentEarningWindowEndTime, "currentEarningWindowEndTime");
            setCurrentEarningWindowEndTime$FlexDriverPerformanceActivityHub_Kotlin_release(currentEarningWindowEndTime);
            return this;
        }

        public final Builder currentEarningWindowStartTime(String currentEarningWindowStartTime) {
            Intrinsics.checkNotNullParameter(currentEarningWindowStartTime, "currentEarningWindowStartTime");
            setCurrentEarningWindowStartTime$FlexDriverPerformanceActivityHub_Kotlin_release(currentEarningWindowStartTime);
            return this;
        }

        public final Builder currentWindowRewardTier(String currentWindowRewardTier) {
            Intrinsics.checkNotNullParameter(currentWindowRewardTier, "currentWindowRewardTier");
            setCurrentWindowRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release(currentWindowRewardTier);
            return this;
        }

        public final Builder currentWindowRewardTierValue(long currentWindowRewardTierValue) {
            this.currentWindowRewardTierValue = currentWindowRewardTierValue;
            return this;
        }

        public final String getActualRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release() {
            String str = this.actualRewardTier;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("actualRewardTier");
            return null;
        }

        /* JADX INFO: renamed from: getActualRewardTierValue$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getActualRewardTierValue() {
            return this.actualRewardTierValue;
        }

        public final String getCurrentEarningWindowEndTime$FlexDriverPerformanceActivityHub_Kotlin_release() {
            String str = this.currentEarningWindowEndTime;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("currentEarningWindowEndTime");
            return null;
        }

        public final String getCurrentEarningWindowStartTime$FlexDriverPerformanceActivityHub_Kotlin_release() {
            String str = this.currentEarningWindowStartTime;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("currentEarningWindowStartTime");
            return null;
        }

        public final String getCurrentWindowRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release() {
            String str = this.currentWindowRewardTier;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("currentWindowRewardTier");
            return null;
        }

        /* JADX INFO: renamed from: getCurrentWindowRewardTierValue$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getCurrentWindowRewardTierValue() {
            return this.currentWindowRewardTierValue;
        }

        /* JADX INFO: renamed from: getPreviousWindowRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final String getPreviousWindowRewardTier() {
            return this.previousWindowRewardTier;
        }

        /* JADX INFO: renamed from: getPreviousWindowRewardTierValue$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getPreviousWindowRewardTierValue() {
            return this.previousWindowRewardTierValue;
        }

        public final String getRewardTierExpiryTime$FlexDriverPerformanceActivityHub_Kotlin_release() {
            String str = this.rewardTierExpiryTime;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("rewardTierExpiryTime");
            return null;
        }

        /* JADX INFO: renamed from: getTotalPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getTotalPointsEarnedInWindow() {
            return this.totalPointsEarnedInWindow;
        }

        public final Builder previousWindowRewardTier(String previousWindowRewardTier) {
            Intrinsics.checkNotNullParameter(previousWindowRewardTier, "previousWindowRewardTier");
            this.previousWindowRewardTier = previousWindowRewardTier;
            return this;
        }

        public final Builder previousWindowRewardTierValue(long previousWindowRewardTierValue) {
            this.previousWindowRewardTierValue = previousWindowRewardTierValue;
            return this;
        }

        public final Builder rewardTierExpiryTime(String rewardTierExpiryTime) {
            Intrinsics.checkNotNullParameter(rewardTierExpiryTime, "rewardTierExpiryTime");
            setRewardTierExpiryTime$FlexDriverPerformanceActivityHub_Kotlin_release(rewardTierExpiryTime);
            return this;
        }

        public final void setActualRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.actualRewardTier = str;
        }

        public final void setActualRewardTierValue$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.actualRewardTierValue = j2;
        }

        public final void setCurrentEarningWindowEndTime$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.currentEarningWindowEndTime = str;
        }

        public final void setCurrentEarningWindowStartTime$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.currentEarningWindowStartTime = str;
        }

        public final void setCurrentWindowRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.currentWindowRewardTier = str;
        }

        public final void setCurrentWindowRewardTierValue$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.currentWindowRewardTierValue = j2;
        }

        public final void setPreviousWindowRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.previousWindowRewardTier = str;
        }

        public final void setPreviousWindowRewardTierValue$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.previousWindowRewardTierValue = j2;
        }

        public final void setRewardTierExpiryTime$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.rewardTierExpiryTime = str;
        }

        public final void setTotalPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.totalPointsEarnedInWindow = j2;
        }

        public final Builder totalPointsEarnedInWindow(long totalPointsEarnedInWindow) {
            this.totalPointsEarnedInWindow = totalPointsEarnedInWindow;
            return this;
        }
    }

    private RewardsInformation(Builder builder) {
        this.currentWindowRewardTier = builder.getCurrentWindowRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.currentWindowRewardTierValue = builder.getCurrentWindowRewardTierValue();
        this.previousWindowRewardTier = builder.getPreviousWindowRewardTier();
        this.previousWindowRewardTierValue = builder.getPreviousWindowRewardTierValue();
        this.actualRewardTier = builder.getActualRewardTier$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.actualRewardTierValue = builder.getActualRewardTierValue();
        this.currentEarningWindowStartTime = builder.getCurrentEarningWindowStartTime$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.currentEarningWindowEndTime = builder.getCurrentEarningWindowEndTime$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.rewardTierExpiryTime = builder.getRewardTierExpiryTime$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.totalPointsEarnedInWindow = builder.getTotalPointsEarnedInWindow();
    }

    public /* synthetic */ RewardsInformation(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final String getActualRewardTier() {
        return this.actualRewardTier;
    }

    public final long getActualRewardTierValue() {
        return this.actualRewardTierValue;
    }

    public final ZonedDateTime getCurrentEarningWindowEndDateTime() {
        return DateUtils.INSTANCE.parsedDateWithUTCTimeZoneAsLocalTimeZone(this.currentEarningWindowEndTime);
    }

    public final ZonedDateTime getCurrentEarningWindowStartDateTime() {
        return DateUtils.INSTANCE.parsedDateWithUTCTimeZoneAsLocalTimeZone(this.currentEarningWindowStartTime);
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

    public final ZonedDateTime getRewardTierExpiryDateTime() {
        return DateUtils.INSTANCE.parsedDateWithUTCTimeZoneAsLocalTimeZone(this.rewardTierExpiryTime);
    }

    public final long getTotalPointsEarnedInWindow() {
        return this.totalPointsEarnedInWindow;
    }
}
