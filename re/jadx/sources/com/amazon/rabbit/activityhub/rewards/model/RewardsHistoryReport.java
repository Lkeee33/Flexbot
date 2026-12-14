package com.amazon.rabbit.activityhub.rewards.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsHistoryReport.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\tR\u0011\u0010\u001b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\tR\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardsHistoryReport;", "", "builder", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsHistoryReport$Builder;", "<init>", "(Lcom/amazon/rabbit/activityhub/rewards/model/RewardsHistoryReport$Builder;)V", "blocksCompletedForWindow", "", "getBlocksCompletedForWindow", "()J", "deliveriesCompletedForWindow", "getDeliveriesCompletedForWindow", "totalBlockPointsEarnedInWindow", "getTotalBlockPointsEarnedInWindow", "totalDeliveryPointsEarnedInWindow", "getTotalDeliveryPointsEarnedInWindow", "pointSubtotalInWindow", "getPointSubtotalInWindow", "multiplierPointsEarnedInWindow", "getMultiplierPointsEarnedInWindow", "dailyRewardsRows", "", "Lcom/amazon/rabbit/activityhub/rewards/model/DailyRewardsRow;", "getDailyRewardsRows", "()Ljava/util/List;", "totalBlockPointsEarnedInWindowWithMultiplier", "getTotalBlockPointsEarnedInWindowWithMultiplier", "totalDeliveryPointsEarnedInWindowWithMultiplier", "getTotalDeliveryPointsEarnedInWindowWithMultiplier", "totalPromotionalBonusPoints", "getTotalPromotionalBonusPoints", "()Ljava/lang/Long;", "Ljava/lang/Long;", "Builder", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsHistoryReport {
    public static final int $stable = 8;
    private final long blocksCompletedForWindow;
    private final List<DailyRewardsRow> dailyRewardsRows;
    private final long deliveriesCompletedForWindow;
    private final long multiplierPointsEarnedInWindow;
    private final long pointSubtotalInWindow;
    private final long totalBlockPointsEarnedInWindow;
    private final long totalBlockPointsEarnedInWindowWithMultiplier;
    private final long totalDeliveryPointsEarnedInWindow;
    private final long totalDeliveryPointsEarnedInWindowWithMultiplier;
    private final Long totalPromotionalBonusPoints;

    /* JADX INFO: compiled from: RewardsHistoryReport.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005J\u0014\u0010\u0019\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aJ\u000e\u0010 \u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0005J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0005J\u0015\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010-J\u0006\u0010.\u001a\u00020/R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR\u001a\u0010#\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR\u001e\u0010&\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00060"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardsHistoryReport$Builder;", "", "<init>", "()V", "blocksCompletedForWindow", "", "getBlocksCompletedForWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "()J", "setBlocksCompletedForWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "(J)V", "deliveriesCompletedForWindow", "getDeliveriesCompletedForWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "setDeliveriesCompletedForWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "totalBlocksPointsEarnedInWindow", "getTotalBlocksPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "setTotalBlocksPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "totalDeliveryPointsEarnedInWindow", "getTotalDeliveryPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "setTotalDeliveryPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "pointSubtotalInWindow", "getPointSubtotalInWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "setPointSubtotalInWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "multiplierPointsEarnedInWindow", "getMultiplierPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "setMultiplierPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release", "dailyRewardsRows", "", "Lcom/amazon/rabbit/activityhub/rewards/model/DailyRewardsRow;", "getDailyRewardsRows$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/util/List;", "setDailyRewardsRows$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/util/List;)V", "totalBlockPointsEarnedInWindowWithMultiplier", "getTotalBlockPointsEarnedInWindowWithMultiplier$FlexDriverPerformanceActivityHub_Kotlin_release", "setTotalBlockPointsEarnedInWindowWithMultiplier$FlexDriverPerformanceActivityHub_Kotlin_release", "totalDeliveryPointsEarnedInWindowWithMultiplier", "getTotalDeliveryPointsEarnedInWindowWithMultiplier$FlexDriverPerformanceActivityHub_Kotlin_release", "setTotalDeliveryPointsEarnedInWindowWithMultiplier$FlexDriverPerformanceActivityHub_Kotlin_release", "totalPromotionalBonusPoints", "getTotalPromotionalBonusPoints$FlexDriverPerformanceActivityHub_Kotlin_release", "()Ljava/lang/Long;", "setTotalPromotionalBonusPoints$FlexDriverPerformanceActivityHub_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "totalBlockPointsEarnedInWindow", "(Ljava/lang/Long;)Lcom/amazon/rabbit/activityhub/rewards/model/RewardsHistoryReport$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsHistoryReport;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private long blocksCompletedForWindow;
        public List<DailyRewardsRow> dailyRewardsRows;
        private long deliveriesCompletedForWindow;
        private long multiplierPointsEarnedInWindow;
        private long pointSubtotalInWindow;
        private long totalBlockPointsEarnedInWindowWithMultiplier;
        private long totalBlocksPointsEarnedInWindow;
        private long totalDeliveryPointsEarnedInWindow;
        private long totalDeliveryPointsEarnedInWindowWithMultiplier;
        private Long totalPromotionalBonusPoints;

        public final Builder blocksCompletedForWindow(long blocksCompletedForWindow) {
            this.blocksCompletedForWindow = blocksCompletedForWindow;
            return this;
        }

        public final RewardsHistoryReport build() {
            return new RewardsHistoryReport(this, null);
        }

        public final Builder dailyRewardsRows(List<DailyRewardsRow> dailyRewardsRows) {
            Intrinsics.checkNotNullParameter(dailyRewardsRows, "dailyRewardsRows");
            setDailyRewardsRows$FlexDriverPerformanceActivityHub_Kotlin_release(dailyRewardsRows);
            return this;
        }

        public final Builder deliveriesCompletedForWindow(long deliveriesCompletedForWindow) {
            this.deliveriesCompletedForWindow = deliveriesCompletedForWindow;
            return this;
        }

        /* JADX INFO: renamed from: getBlocksCompletedForWindow$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getBlocksCompletedForWindow() {
            return this.blocksCompletedForWindow;
        }

        public final List<DailyRewardsRow> getDailyRewardsRows$FlexDriverPerformanceActivityHub_Kotlin_release() {
            List<DailyRewardsRow> list = this.dailyRewardsRows;
            if (list != null) {
                return list;
            }
            Intrinsics.throwUninitializedPropertyAccessException("dailyRewardsRows");
            return null;
        }

        /* JADX INFO: renamed from: getDeliveriesCompletedForWindow$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getDeliveriesCompletedForWindow() {
            return this.deliveriesCompletedForWindow;
        }

        /* JADX INFO: renamed from: getMultiplierPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getMultiplierPointsEarnedInWindow() {
            return this.multiplierPointsEarnedInWindow;
        }

        /* JADX INFO: renamed from: getPointSubtotalInWindow$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getPointSubtotalInWindow() {
            return this.pointSubtotalInWindow;
        }

        /* JADX INFO: renamed from: getTotalBlockPointsEarnedInWindowWithMultiplier$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getTotalBlockPointsEarnedInWindowWithMultiplier() {
            return this.totalBlockPointsEarnedInWindowWithMultiplier;
        }

        /* JADX INFO: renamed from: getTotalBlocksPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getTotalBlocksPointsEarnedInWindow() {
            return this.totalBlocksPointsEarnedInWindow;
        }

        /* JADX INFO: renamed from: getTotalDeliveryPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getTotalDeliveryPointsEarnedInWindow() {
            return this.totalDeliveryPointsEarnedInWindow;
        }

        /* JADX INFO: renamed from: getTotalDeliveryPointsEarnedInWindowWithMultiplier$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final long getTotalDeliveryPointsEarnedInWindowWithMultiplier() {
            return this.totalDeliveryPointsEarnedInWindowWithMultiplier;
        }

        /* JADX INFO: renamed from: getTotalPromotionalBonusPoints$FlexDriverPerformanceActivityHub_Kotlin_release, reason: from getter */
        public final Long getTotalPromotionalBonusPoints() {
            return this.totalPromotionalBonusPoints;
        }

        public final Builder multiplierPointsEarnedInWindow(long multiplierPointsEarnedInWindow) {
            this.multiplierPointsEarnedInWindow = multiplierPointsEarnedInWindow;
            return this;
        }

        public final Builder pointSubtotalInWindow(long pointSubtotalInWindow) {
            this.pointSubtotalInWindow = pointSubtotalInWindow;
            return this;
        }

        public final void setBlocksCompletedForWindow$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.blocksCompletedForWindow = j2;
        }

        public final void setDailyRewardsRows$FlexDriverPerformanceActivityHub_Kotlin_release(List<DailyRewardsRow> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.dailyRewardsRows = list;
        }

        public final void setDeliveriesCompletedForWindow$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.deliveriesCompletedForWindow = j2;
        }

        public final void setMultiplierPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.multiplierPointsEarnedInWindow = j2;
        }

        public final void setPointSubtotalInWindow$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.pointSubtotalInWindow = j2;
        }

        public final void setTotalBlockPointsEarnedInWindowWithMultiplier$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.totalBlockPointsEarnedInWindowWithMultiplier = j2;
        }

        public final void setTotalBlocksPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.totalBlocksPointsEarnedInWindow = j2;
        }

        public final void setTotalDeliveryPointsEarnedInWindow$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.totalDeliveryPointsEarnedInWindow = j2;
        }

        public final void setTotalDeliveryPointsEarnedInWindowWithMultiplier$FlexDriverPerformanceActivityHub_Kotlin_release(long j2) {
            this.totalDeliveryPointsEarnedInWindowWithMultiplier = j2;
        }

        public final void setTotalPromotionalBonusPoints$FlexDriverPerformanceActivityHub_Kotlin_release(Long l2) {
            this.totalPromotionalBonusPoints = l2;
        }

        public final Builder totalBlockPointsEarnedInWindow(long totalBlockPointsEarnedInWindow) {
            this.totalBlocksPointsEarnedInWindow = totalBlockPointsEarnedInWindow;
            return this;
        }

        public final Builder totalBlockPointsEarnedInWindowWithMultiplier(long totalBlockPointsEarnedInWindowWithMultiplier) {
            this.totalBlockPointsEarnedInWindowWithMultiplier = totalBlockPointsEarnedInWindowWithMultiplier;
            return this;
        }

        public final Builder totalDeliveryPointsEarnedInWindow(long totalDeliveryPointsEarnedInWindow) {
            this.totalDeliveryPointsEarnedInWindow = totalDeliveryPointsEarnedInWindow;
            return this;
        }

        public final Builder totalDeliveryPointsEarnedInWindowWithMultiplier(long totalDeliveryPointsEarnedInWindowWithMultiplier) {
            this.totalDeliveryPointsEarnedInWindowWithMultiplier = totalDeliveryPointsEarnedInWindowWithMultiplier;
            return this;
        }

        public final Builder totalPromotionalBonusPoints(Long totalPromotionalBonusPoints) {
            this.totalPromotionalBonusPoints = totalPromotionalBonusPoints;
            return this;
        }
    }

    private RewardsHistoryReport(Builder builder) {
        this.blocksCompletedForWindow = builder.getBlocksCompletedForWindow();
        this.deliveriesCompletedForWindow = builder.getDeliveriesCompletedForWindow();
        this.totalBlockPointsEarnedInWindow = builder.getTotalBlocksPointsEarnedInWindow();
        this.totalDeliveryPointsEarnedInWindow = builder.getTotalDeliveryPointsEarnedInWindow();
        this.pointSubtotalInWindow = builder.getPointSubtotalInWindow();
        this.multiplierPointsEarnedInWindow = builder.getMultiplierPointsEarnedInWindow();
        this.dailyRewardsRows = builder.getDailyRewardsRows$FlexDriverPerformanceActivityHub_Kotlin_release();
        this.totalBlockPointsEarnedInWindowWithMultiplier = builder.getTotalBlockPointsEarnedInWindowWithMultiplier();
        this.totalDeliveryPointsEarnedInWindowWithMultiplier = builder.getTotalDeliveryPointsEarnedInWindowWithMultiplier();
        this.totalPromotionalBonusPoints = builder.getTotalPromotionalBonusPoints();
    }

    public /* synthetic */ RewardsHistoryReport(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final long getBlocksCompletedForWindow() {
        return this.blocksCompletedForWindow;
    }

    public final List<DailyRewardsRow> getDailyRewardsRows() {
        return this.dailyRewardsRows;
    }

    public final long getDeliveriesCompletedForWindow() {
        return this.deliveriesCompletedForWindow;
    }

    public final long getMultiplierPointsEarnedInWindow() {
        return this.multiplierPointsEarnedInWindow;
    }

    public final long getPointSubtotalInWindow() {
        return this.pointSubtotalInWindow;
    }

    public final long getTotalBlockPointsEarnedInWindow() {
        return this.totalBlockPointsEarnedInWindow;
    }

    public final long getTotalBlockPointsEarnedInWindowWithMultiplier() {
        return this.totalBlockPointsEarnedInWindowWithMultiplier;
    }

    public final long getTotalDeliveryPointsEarnedInWindow() {
        return this.totalDeliveryPointsEarnedInWindow;
    }

    public final long getTotalDeliveryPointsEarnedInWindowWithMultiplier() {
        return this.totalDeliveryPointsEarnedInWindowWithMultiplier;
    }

    public final Long getTotalPromotionalBonusPoints() {
        return this.totalPromotionalBonusPoints;
    }
}
