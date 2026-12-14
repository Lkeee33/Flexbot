package com.amazon.rabbit.activityhub.rewards.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.lapin.utils.DateUtils;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DailyRewardsRow.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001-B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010!\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0015\u0010#\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0011\u0010'\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010\tR\u0011\u0010)\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/DailyRewardsRow;", "", "builder", "Lcom/amazon/rabbit/activityhub/rewards/model/DailyRewardsRow$Builder;", "<init>", "(Lcom/amazon/rabbit/activityhub/rewards/model/DailyRewardsRow$Builder;)V", "rowTimestamp", "", "getRowTimestamp", "()J", "rowTimestampISO", "", "blocksCompleted", "getBlocksCompleted", "totalBlockPointsEarned", "getTotalBlockPointsEarned", "deliveriesCompleted", "getDeliveriesCompleted", "totalDeliveryPointsEarned", "getTotalDeliveryPointsEarned", "basePointsEarned", "getBasePointsEarned", "multiplierPointsEarned", "getMultiplierPointsEarned", "rewardsTierChanged", "", "getRewardsTierChanged", "()Z", "rewardsTierEarned", "getRewardsTierEarned", "()Ljava/lang/String;", "newEarningWindow", "getNewEarningWindow", "driverStandingForDate", "getDriverStandingForDate", "promotionalBonusPoints", "getPromotionalBonusPoints", "()Ljava/lang/Long;", "Ljava/lang/Long;", "totalPointsEarned", "getTotalPointsEarned", "rowDateTime", "Ljava/time/ZonedDateTime;", "getRowDateTime", "()Ljava/time/ZonedDateTime;", "Builder", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DailyRewardsRow {
    public static final int $stable = 0;
    private final long basePointsEarned;
    private final long blocksCompleted;
    private final long deliveriesCompleted;
    private final String driverStandingForDate;
    private final long multiplierPointsEarned;
    private final boolean newEarningWindow;
    private final Long promotionalBonusPoints;
    private final boolean rewardsTierChanged;
    private final String rewardsTierEarned;
    private final long rowTimestamp;
    private final String rowTimestampISO;
    private final long totalBlockPointsEarned;
    private final long totalDeliveryPointsEarned;

    /* JADX INFO: compiled from: DailyRewardsRow.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0005J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0005J\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#J\u0010\u0010(\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u000bJ\u000e\u00107\u001a\u00020\u00002\u0006\u0010+\u001a\u00020#J\u000e\u0010.\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u000bJ\u0015\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00108J\u0006\u00109\u001a\u00020:R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020#X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000fR\u001a\u0010+\u001a\u00020#X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\u001a\u0010.\u001a\u00020\u000bX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\r\"\u0004\b0\u0010\u000fR\u001e\u00101\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006;"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/DailyRewardsRow$Builder;", "", "<init>", "()V", "rowTimestamp", "", "getRowTimestamp$FlexDriverPerformanceActivityHub_Kotlin_release", "()J", "setRowTimestamp$FlexDriverPerformanceActivityHub_Kotlin_release", "(J)V", "rowTimestampISO", "", "getRowTimestampISO$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/lang/String;", "setRowTimestampISO$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/lang/String;)V", "blocksCompleted", "getBlocksCompleted$FlexDriverPerformanceActivityHub_Kotlin_release", "setBlocksCompleted$FlexDriverPerformanceActivityHub_Kotlin_release", "totalBlockPointsEarned", "getTotalBlockPointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release", "setTotalBlockPointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release", "deliveriesCompleted", "getDeliveriesCompleted$FlexDriverPerformanceActivityHub_Kotlin_release", "setDeliveriesCompleted$FlexDriverPerformanceActivityHub_Kotlin_release", "totalDeliveryPointsEarned", "getTotalDeliveryPointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release", "setTotalDeliveryPointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release", "basePointsEarned", "getBasePointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release", "setBasePointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release", "multiplierPointsEarned", "getMultiplierPointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release", "setMultiplierPointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release", "rewardsTierChanged", "", "getRewardsTierChanged$FlexDriverPerformanceActivityHub_Kotlin_release", "()Z", "setRewardsTierChanged$FlexDriverPerformanceActivityHub_Kotlin_release", "(Z)V", "rewardsTierEarned", "getRewardsTierEarned$FlexDriverPerformanceActivityHub_Kotlin_release", "setRewardsTierEarned$FlexDriverPerformanceActivityHub_Kotlin_release", "isNewEarningWindow", "isNewEarningWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "setNewEarningWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "driverStandingForDate", "getDriverStandingForDate$FlexDriverPerformanceActivityHub_Kotlin_release", "setDriverStandingForDate$FlexDriverPerformanceActivityHub_Kotlin_release", "promotionalBonusPoints", "getPromotionalBonusPoints$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/lang/Long;", "setPromotionalBonusPoints$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "newEarningWindow", "(Ljava/lang/Long;)Lcom/amazon/rabbit/activityhub/rewards/model/DailyRewardsRow$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/activityhub/rewards/model/DailyRewardsRow;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private long basePointsEarned;
        private long blocksCompleted;
        private long deliveriesCompleted;
        public String driverStandingForDate;
        private boolean isNewEarningWindow;
        private long multiplierPointsEarned;
        private Long promotionalBonusPoints;
        private boolean rewardsTierChanged;
        private String rewardsTierEarned;
        private long rowTimestamp;
        public String rowTimestampISO;
        private long totalBlockPointsEarned;
        private long totalDeliveryPointsEarned;

        public final Builder basePointsEarned(long basePointsEarned) {
            this.basePointsEarned = basePointsEarned;
            return this;
        }

        public final Builder blocksCompleted(long blocksCompleted) {
            this.blocksCompleted = blocksCompleted;
            return this;
        }

        public final DailyRewardsRow build() {
            return new DailyRewardsRow(this, null);
        }

        public final Builder deliveriesCompleted(long deliveriesCompleted) {
            this.deliveriesCompleted = deliveriesCompleted;
            return this;
        }

        public final Builder driverStandingForDate(String driverStandingForDate) {
            Intrinsics.checkNotNullParameter(driverStandingForDate, "driverStandingForDate");
            setDriverStandingForDate$FlexDriverPerformanceActivityHub_Kotlin_release(driverStandingForDate);
            return this;
        }

        /* JADX INFO: renamed from: getBasePointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getBasePointsEarned() {
            return this.basePointsEarned;
        }

        /* JADX INFO: renamed from: getBlocksCompleted$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getBlocksCompleted() {
            return this.blocksCompleted;
        }

        /* JADX INFO: renamed from: getDeliveriesCompleted$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getDeliveriesCompleted() {
            return this.deliveriesCompleted;
        }

        public final String getDriverStandingForDate$FlexDriverPerformanceActivityHub_Kotlin_release() {
            String str = this.driverStandingForDate;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("driverStandingForDate");
            return null;
        }

        /* JADX INFO: renamed from: getMultiplierPointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getMultiplierPointsEarned() {
            return this.multiplierPointsEarned;
        }

        /* JADX INFO: renamed from: getPromotionalBonusPoints$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final Long getPromotionalBonusPoints() {
            return this.promotionalBonusPoints;
        }

        /* JADX INFO: renamed from: getRewardsTierChanged$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final boolean getRewardsTierChanged() {
            return this.rewardsTierChanged;
        }

        /* JADX INFO: renamed from: getRewardsTierEarned$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final String getRewardsTierEarned() {
            return this.rewardsTierEarned;
        }

        /* JADX INFO: renamed from: getRowTimestamp$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getRowTimestamp() {
            return this.rowTimestamp;
        }

        public final String getRowTimestampISO$FlexDriverPerformanceActivityHub_Kotlin_release() {
            String str = this.rowTimestampISO;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("rowTimestampISO");
            return null;
        }

        /* JADX INFO: renamed from: getTotalBlockPointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getTotalBlockPointsEarned() {
            return this.totalBlockPointsEarned;
        }

        /* JADX INFO: renamed from: getTotalDeliveryPointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getTotalDeliveryPointsEarned() {
            return this.totalDeliveryPointsEarned;
        }

        /* JADX INFO: renamed from: isNewEarningWindow$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final boolean getIsNewEarningWindow() {
            return this.isNewEarningWindow;
        }

        public final Builder multiplierPointsEarned(long multiplierPointsEarned) {
            this.multiplierPointsEarned = multiplierPointsEarned;
            return this;
        }

        public final Builder newEarningWindow(boolean isNewEarningWindow) {
            this.isNewEarningWindow = isNewEarningWindow;
            return this;
        }

        public final Builder promotionalBonusPoints(Long promotionalBonusPoints) {
            this.promotionalBonusPoints = promotionalBonusPoints;
            return this;
        }

        public final Builder rewardsTierChanged(boolean rewardsTierChanged) {
            this.rewardsTierChanged = rewardsTierChanged;
            return this;
        }

        public final Builder rewardsTierEarned(String rewardsTierEarned) {
            this.rewardsTierEarned = rewardsTierEarned;
            return this;
        }

        public final Builder rowTimestamp(long rowTimestamp) {
            this.rowTimestamp = rowTimestamp;
            return this;
        }

        public final Builder rowTimestampISO(String rowTimestampISO) {
            Intrinsics.checkNotNullParameter(rowTimestampISO, "rowTimestampISO");
            setRowTimestampISO$FlexDriverPerformanceActivityHub_Kotlin_release(rowTimestampISO);
            return this;
        }

        public final void setBasePointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.basePointsEarned = j2;
        }

        public final void setBlocksCompleted$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.blocksCompleted = j2;
        }

        public final void setDeliveriesCompleted$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.deliveriesCompleted = j2;
        }

        public final void setDriverStandingForDate$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.driverStandingForDate = str;
        }

        public final void setMultiplierPointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.multiplierPointsEarned = j2;
        }

        public final void setNewEarningWindow$FlexDriverPerformanceActivityHub_Kotlin_release(boolean z2) {
            this.isNewEarningWindow = z2;
        }

        public final void setPromotionalBonusPoints$FlexDriverPerformanceActivityHub_Kotlin_release(Long l2) {
            this.promotionalBonusPoints = l2;
        }

        public final void setRewardsTierChanged$FlexDriverPerformanceActivityHub_Kotlin_release(boolean z2) {
            this.rewardsTierChanged = z2;
        }

        public final void setRewardsTierEarned$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            this.rewardsTierEarned = str;
        }

        public final void setRowTimestamp$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.rowTimestamp = j2;
        }

        public final void setRowTimestampISO$FlexDriverPerformanceActivityHub_Kotlin_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.rowTimestampISO = str;
        }

        public final void setTotalBlockPointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.totalBlockPointsEarned = j2;
        }

        public final void setTotalDeliveryPointsEarned$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.totalDeliveryPointsEarned = j2;
        }

        public final Builder totalBlockPointsEarned(long totalBlockPointsEarned) {
            this.totalBlockPointsEarned = totalBlockPointsEarned;
            return this;
        }

        public final Builder totalDeliveryPointsEarned(long totalDeliveryPointsEarned) {
            this.totalDeliveryPointsEarned = totalDeliveryPointsEarned;
            return this;
        }
    }

    private DailyRewardsRow(Builder builder) {
        this.rowTimestamp = builder.getRowTimestamp();
        this.rowTimestampISO = builder.getRowTimestampISO$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.blocksCompleted = builder.getBlocksCompleted();
        this.totalBlockPointsEarned = builder.getTotalBlockPointsEarned();
        this.deliveriesCompleted = builder.getDeliveriesCompleted();
        this.totalDeliveryPointsEarned = builder.getTotalDeliveryPointsEarned();
        this.basePointsEarned = builder.getBasePointsEarned();
        this.multiplierPointsEarned = builder.getMultiplierPointsEarned();
        this.rewardsTierChanged = builder.getRewardsTierChanged();
        this.rewardsTierEarned = builder.getRewardsTierEarned();
        this.newEarningWindow = builder.getIsNewEarningWindow();
        this.driverStandingForDate = builder.getDriverStandingForDate$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.promotionalBonusPoints = builder.getPromotionalBonusPoints();
    }

    public /* synthetic */ DailyRewardsRow(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final long getBasePointsEarned() {
        return this.basePointsEarned;
    }

    public final long getBlocksCompleted() {
        return this.blocksCompleted;
    }

    public final long getDeliveriesCompleted() {
        return this.deliveriesCompleted;
    }

    public final String getDriverStandingForDate() {
        return this.driverStandingForDate;
    }

    public final long getMultiplierPointsEarned() {
        return this.multiplierPointsEarned;
    }

    public final boolean getNewEarningWindow() {
        return this.newEarningWindow;
    }

    public final Long getPromotionalBonusPoints() {
        return this.promotionalBonusPoints;
    }

    public final boolean getRewardsTierChanged() {
        return this.rewardsTierChanged;
    }

    public final String getRewardsTierEarned() {
        return this.rewardsTierEarned;
    }

    public final ZonedDateTime getRowDateTime() {
        return DateUtils.INSTANCE.parsedDateWithUTCTimeZoneAsLocalTimeZone(this.rowTimestampISO);
    }

    public final long getRowTimestamp() {
        return this.rowTimestamp;
    }

    public final long getTotalBlockPointsEarned() {
        return this.totalBlockPointsEarned;
    }

    public final long getTotalDeliveryPointsEarned() {
        return this.totalDeliveryPointsEarned;
    }

    public final long getTotalPointsEarned() {
        long j2 = this.basePointsEarned + this.multiplierPointsEarned;
        Long l2 = this.promotionalBonusPoints;
        return j2 + (l2 != null ? l2.longValue() : 0L);
    }
}
