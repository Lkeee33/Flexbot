package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline1;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsHistoryReport.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RewardsHistoryReport;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsHistoryReport$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/RewardsHistoryReport$Builder;)V", "blocksCompletedForWindow", "", "getBlocksCompletedForWindow", "()J", "deliveriesCompletedForWindow", "getDeliveriesCompletedForWindow", "totalBlockPointsEarnedInWindow", "getTotalBlockPointsEarnedInWindow", "totalDeliveryPointsEarnedInWindow", "getTotalDeliveryPointsEarnedInWindow", "pointSubtotalInWindow", "getPointSubtotalInWindow", "multiplierPointsEarnedInWindow", "getMultiplierPointsEarnedInWindow", "dailyRewardsRows", "", "Lcom/amazon/rabbit/instruction/client/kotlin/DailyRewardsRow;", "getDailyRewardsRows", "()Ljava/util/List;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsHistoryReport {
    private final long blocksCompletedForWindow;
    private final List<DailyRewardsRow> dailyRewardsRows;
    private final long deliveriesCompletedForWindow;
    private final long multiplierPointsEarnedInWindow;
    private final long pointSubtotalInWindow;
    private final long totalBlockPointsEarnedInWindow;
    private final long totalDeliveryPointsEarnedInWindow;

    /* JADX INFO: compiled from: RewardsHistoryReport.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010!\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\"J\u0015\u0010#\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\"J\u0015\u0010$\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\"J\u0015\u0010%\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\"J\u0015\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\"J\u0015\u0010'\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\"J\u0016\u0010(\u001a\u00020\u00002\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bJ\u0006\u0010)\u001a\u00020*R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\tR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/RewardsHistoryReport$Builder;", "", "<init>", "()V", "internalblocksCompletedForWindow", "", "getInternalblocksCompletedForWindow$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Long;", "setInternalblocksCompletedForWindow$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "internaldeliveriesCompletedForWindow", "getInternaldeliveriesCompletedForWindow$RabbitInstructionServiceClient_Kotlin_release", "setInternaldeliveriesCompletedForWindow$RabbitInstructionServiceClient_Kotlin_release", "internaltotalBlockPointsEarnedInWindow", "getInternaltotalBlockPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release", "setInternaltotalBlockPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release", "internaltotalDeliveryPointsEarnedInWindow", "getInternaltotalDeliveryPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release", "setInternaltotalDeliveryPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release", "internalpointSubtotalInWindow", "getInternalpointSubtotalInWindow$RabbitInstructionServiceClient_Kotlin_release", "setInternalpointSubtotalInWindow$RabbitInstructionServiceClient_Kotlin_release", "internalmultiplierPointsEarnedInWindow", "getInternalmultiplierPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release", "setInternalmultiplierPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release", "internaldailyRewardsRows", "", "Lcom/amazon/rabbit/instruction/client/kotlin/DailyRewardsRow;", "getInternaldailyRewardsRows$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternaldailyRewardsRows$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "blocksCompletedForWindow", "(Ljava/lang/Long;)Lcom/amazon/rabbit/instruction/client/kotlin/RewardsHistoryReport$Builder;", "deliveriesCompletedForWindow", "totalBlockPointsEarnedInWindow", "totalDeliveryPointsEarnedInWindow", "pointSubtotalInWindow", "multiplierPointsEarnedInWindow", "dailyRewardsRows", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/RewardsHistoryReport;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Long internalblocksCompletedForWindow;
        private List<DailyRewardsRow> internaldailyRewardsRows;
        private Long internaldeliveriesCompletedForWindow;
        private Long internalmultiplierPointsEarnedInWindow;
        private Long internalpointSubtotalInWindow;
        private Long internaltotalBlockPointsEarnedInWindow;
        private Long internaltotalDeliveryPointsEarnedInWindow;

        public final Builder blocksCompletedForWindow(Long blocksCompletedForWindow) {
            this.internalblocksCompletedForWindow = blocksCompletedForWindow;
            return this;
        }

        public final RewardsHistoryReport build() {
            return new RewardsHistoryReport(this, null);
        }

        public final Builder dailyRewardsRows(List<DailyRewardsRow> dailyRewardsRows) {
            this.internaldailyRewardsRows = dailyRewardsRows;
            return this;
        }

        public final Builder deliveriesCompletedForWindow(Long deliveriesCompletedForWindow) {
            this.internaldeliveriesCompletedForWindow = deliveriesCompletedForWindow;
            return this;
        }

        /* JADX INFO: renamed from: getInternalblocksCompletedForWindow$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalblocksCompletedForWindow() {
            return this.internalblocksCompletedForWindow;
        }

        public final List<DailyRewardsRow> getInternaldailyRewardsRows$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internaldailyRewardsRows;
        }

        /* JADX INFO: renamed from: getInternaldeliveriesCompletedForWindow$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternaldeliveriesCompletedForWindow() {
            return this.internaldeliveriesCompletedForWindow;
        }

        /* JADX INFO: renamed from: getInternalmultiplierPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalmultiplierPointsEarnedInWindow() {
            return this.internalmultiplierPointsEarnedInWindow;
        }

        /* JADX INFO: renamed from: getInternalpointSubtotalInWindow$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternalpointSubtotalInWindow() {
            return this.internalpointSubtotalInWindow;
        }

        /* JADX INFO: renamed from: getInternaltotalBlockPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternaltotalBlockPointsEarnedInWindow() {
            return this.internaltotalBlockPointsEarnedInWindow;
        }

        /* JADX INFO: renamed from: getInternaltotalDeliveryPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Long getInternaltotalDeliveryPointsEarnedInWindow() {
            return this.internaltotalDeliveryPointsEarnedInWindow;
        }

        public final Builder multiplierPointsEarnedInWindow(Long multiplierPointsEarnedInWindow) {
            this.internalmultiplierPointsEarnedInWindow = multiplierPointsEarnedInWindow;
            return this;
        }

        public final Builder pointSubtotalInWindow(Long pointSubtotalInWindow) {
            this.internalpointSubtotalInWindow = pointSubtotalInWindow;
            return this;
        }

        public final void setInternalblocksCompletedForWindow$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalblocksCompletedForWindow = l2;
        }

        public final void setInternaldailyRewardsRows$RabbitInstructionServiceClient_Kotlin_release(List<DailyRewardsRow> list) {
            this.internaldailyRewardsRows = list;
        }

        public final void setInternaldeliveriesCompletedForWindow$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internaldeliveriesCompletedForWindow = l2;
        }

        public final void setInternalmultiplierPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalmultiplierPointsEarnedInWindow = l2;
        }

        public final void setInternalpointSubtotalInWindow$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internalpointSubtotalInWindow = l2;
        }

        public final void setInternaltotalBlockPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internaltotalBlockPointsEarnedInWindow = l2;
        }

        public final void setInternaltotalDeliveryPointsEarnedInWindow$RabbitInstructionServiceClient_Kotlin_release(Long l2) {
            this.internaltotalDeliveryPointsEarnedInWindow = l2;
        }

        public final Builder totalBlockPointsEarnedInWindow(Long totalBlockPointsEarnedInWindow) {
            this.internaltotalBlockPointsEarnedInWindow = totalBlockPointsEarnedInWindow;
            return this;
        }

        public final Builder totalDeliveryPointsEarnedInWindow(Long totalDeliveryPointsEarnedInWindow) {
            this.internaltotalDeliveryPointsEarnedInWindow = totalDeliveryPointsEarnedInWindow;
            return this;
        }
    }

    private RewardsHistoryReport(Builder builder) {
        Long internalblocksCompletedForWindow = builder.getInternalblocksCompletedForWindow();
        Intrinsics.checkNotNull(internalblocksCompletedForWindow);
        this.blocksCompletedForWindow = internalblocksCompletedForWindow.longValue();
        Long internaldeliveriesCompletedForWindow = builder.getInternaldeliveriesCompletedForWindow();
        Intrinsics.checkNotNull(internaldeliveriesCompletedForWindow);
        this.deliveriesCompletedForWindow = internaldeliveriesCompletedForWindow.longValue();
        Long internaltotalBlockPointsEarnedInWindow = builder.getInternaltotalBlockPointsEarnedInWindow();
        Intrinsics.checkNotNull(internaltotalBlockPointsEarnedInWindow);
        this.totalBlockPointsEarnedInWindow = internaltotalBlockPointsEarnedInWindow.longValue();
        Long internaltotalDeliveryPointsEarnedInWindow = builder.getInternaltotalDeliveryPointsEarnedInWindow();
        Intrinsics.checkNotNull(internaltotalDeliveryPointsEarnedInWindow);
        this.totalDeliveryPointsEarnedInWindow = internaltotalDeliveryPointsEarnedInWindow.longValue();
        Long internalpointSubtotalInWindow = builder.getInternalpointSubtotalInWindow();
        Intrinsics.checkNotNull(internalpointSubtotalInWindow);
        this.pointSubtotalInWindow = internalpointSubtotalInWindow.longValue();
        Long internalmultiplierPointsEarnedInWindow = builder.getInternalmultiplierPointsEarnedInWindow();
        Intrinsics.checkNotNull(internalmultiplierPointsEarnedInWindow);
        this.multiplierPointsEarnedInWindow = internalmultiplierPointsEarnedInWindow.longValue();
        List<DailyRewardsRow> internaldailyRewardsRows$RabbitInstructionServiceClient_Kotlin_release = builder.getInternaldailyRewardsRows$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internaldailyRewardsRows$RabbitInstructionServiceClient_Kotlin_release);
        this.dailyRewardsRows = internaldailyRewardsRows$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ RewardsHistoryReport(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, RewardsHistoryReport.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.RewardsHistoryReport");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((RewardsHistoryReport) other).hashCode()));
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

    public final long getTotalDeliveryPointsEarnedInWindow() {
        return this.totalDeliveryPointsEarnedInWindow;
    }

    public int hashCode() {
        return this.dailyRewardsRows.toString().hashCode() + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(Long.hashCode(this.blocksCompletedForWindow) * 31, 31, this.deliveriesCompletedForWindow), 31, this.totalBlockPointsEarnedInWindow), 31, this.totalDeliveryPointsEarnedInWindow), 31, this.pointSubtotalInWindow), 31, this.multiplierPointsEarnedInWindow);
    }
}
